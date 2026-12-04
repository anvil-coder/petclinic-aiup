# Copied from dark-factory deploy/k8s/hosting-stacks/java-app.Dockerfile (aligned to anvilhosted 7429068, 2026-10-26) - keep in sync by hand (#742).
# Source: anvilhosted stacks/java-app/Dockerfile @ 7429068 — keep in sync by hand.
# DIVERGES from the source since 2026-10-08 (#491, journey run 94cc854d): the build stage carries Maven itself and
# uses the project's wrapper only where one is committed. The source runs `./mvnw` unconditionally, and a generated
# Spring Boot repository has no wrapper — the agent writes text, the wrapper's jar is binary — so the deployment failed
# in kaniko with "./mvnw: not found" after a green factory run. The sandbox gate had built the same repository with
# the builder image's own `mvn`; the hosting build has to accept what the gate accepted. Proposed upstream.
# DIVERGES further since 2026-10-19 (#491, journey run 7b149467, owner decision "support Maven and Gradle"): the build
# accepts Gradle trees as well. The factory's own scaffold is a Gradle tree (root settings.gradle, one build.gradle per
# module, no wrapper), the sandbox gate built it with the builder image's `gradle`, and the source's Maven-only line
# died in kaniko with "there is no POM in this directory (/src)". One build stage now carries both tools on JDK 25.
# Second divergence (#491, journey 2903, 2026-10-20): the Gradle path is taken only where a build file applies the Spring
# Boot plugin. The factory commits its own Gradle VERIFY harness (settings.gradle + build files with the Boot BOM, no
# plugin, no bootJar) into every generated repository beside the model's pom.xml; the Gradle-first order of 2026-10-19
# took the harness and died on "Task 'bootJar' not found". The gate needs tests to run, this build needs an executable
# jar — so: Boot plugin in a Gradle build file -> gradle bootJar; else pom.xml -> Maven; else a harness alone is refused.
# Third divergence (#804 B2, 2026-11-14; owner decision O8 of 2026-10-25: Node in the image, not through the proxy): the
# build stage carries Node 24 and npm. A Spring Boot + Angular project (starter-spring-angular-app) builds its frontend
# inside the Maven build, where exec-maven-plugin calls the image's own `npm`; without Node that build dies at `npm`. This
# file runs no npm step itself, so a tree without a frontend builds as before; the runtime stage stays a JRE alone.
# Fourth divergence (Java4Shell, CVE-2026-114938, owner decisions 2026-11-18): both stages stand on Amazon Corretto
# 25.0.5.1.2, the fixed build, pinned by digest (Eclipse Temurin had shipped no fix; its 25.0.5 is vulnerable), and every
# JVM the runtime stage starts runs with -XX:-UseBASE64Intrinsics (JAVA_TOOL_OPTIONS), the mitigation of the flaw in the
# Base64 decoder intrinsic. Both images are Amazon Linux 2023: no apt-get, and the runtime has no useradd (see below).
# Java (Spring Boot / Quarkus) — copy this Dockerfile into your project root.
#
# gradle:9-jdk25-corretto, not maven:3.9-eclipse-temurin-21: the scaffold's toolchain asks for Java 25 and kaniko
# provisions no toolchain, so Gradle must run ON a JDK 25; Maven on that JDK builds the model-written Java-21 poms
# (<maven.compiler.release>21) unchanged. The gradle image carries no Maven: the distribution is copied from the official
# Maven image, as Node is below. Not the distribution's dnf package: every maven-amazon-corretto* package of Amazon Linux
# 2023 installs a second, older Corretto beside 25 (17.0.21.0.11 or 21.0.13.0.11, both in the vulnerable range).
FROM gradle:9-jdk25-corretto@sha256:013165c5b36331fc2da525ae4acbbf13aa7bc3cbc21dd63acf146734792d85d1 AS build
COPY --from=maven:3.9.16-amazoncorretto-25-al2023@sha256:1a15a026421093fa86053b17b116ede95acfa28346e5cf3e154943bc01db7119 /usr/share/maven /usr/share/maven
RUN ln -s /usr/share/maven/bin/mvn /usr/local/bin/mvn
# Node 24 from the glibc variant of the line the angular-app stack builds on (node:24-alpine there): the alpine binary
# is linked against musl and does not start on this glibc stage (Amazon Linux 2023). Only the binary and npm are copied, so the stage gains
# no second distribution's packages; npm and npx are the links the node image itself carries. Nothing here starts node
# or npm (not even a --version): a tree without a frontend must not depend on them at all.
COPY --from=node:24-slim /usr/local/bin/node /usr/local/bin/node
COPY --from=node:24-slim /usr/local/lib/node_modules/npm /usr/local/lib/node_modules/npm
RUN ln -s ../lib/node_modules/npm/bin/npm-cli.js /usr/local/bin/npm \
    && ln -s ../lib/node_modules/npm/bin/npx-cli.js /usr/local/bin/npx
WORKDIR /src
COPY . .
# The build tool is decided by the tree, in the ORDER the sandbox gate decides it (AutoDetectBuildCommand.COMMAND in
# domain, the command SandboxBuildVerificationAdapter runs): a usable wrapper (`gradlew` AND its jar — a model often
# writes the script alone), else the image's `gradle` where a settings/build file exists, else Maven where a pom.xml
# exists. The green journeys of 2026-10-09/10 carried BOTH a build.gradle and a model-written pom.xml; a tree with
# both must be built the way the gate built it, or the image ships a jar the gate never saw. Gradle's root is the
# shallowest settings/build file (by path depth, not name length: `./ui/build.gradle` is shorter than
# `./settings.gradle`); Maven's is the root-most pom.xml (journey run 3b47d62e, 2026-10-08: a generated multi-module
# project — kaniko said "no POM in this directory" at a root the gate had built).
# Gradle: `bootJar` alone — it depends on the main classes, not on the tests, so no `-x test` is needed; the gate has
# already run the tests. The executable jar is the largest in any module's build/libs/ EXCEPT the `-plain` jar: Boot
# leaves that thin jar (no Main-Class, no dependencies) beside the repackaged one, and it must never ship.
# Maven: -Dmaven.test.skip=true, not -DskipTests: the deploy packages the application, the sandbox gate has already run
# the tests. -DskipTests still COMPILES the test sources, and journey run 621283cd (2026-10-09) died on a test class
# that did not compile under kaniko's Maven although the gate's `mvn verify` had passed — a packaging image must not
# depend on the test sources at all. The executable jar is the largest jar any module's target/ produced: Spring
# Boot's repackaged jar, never the thin -sources/-javadoc/.original siblings.
# Neither file: fail here with both names in the log, not later with "no main manifest attribute" in a crashing pod.
RUN gradle_root="$(find . \( -name settings.gradle -o -name settings.gradle.kts -o -name build.gradle -o -name build.gradle.kts \) -not -path '*/build/*' | awk -F/ '{ print NF, $0 }' | sort -n | head -n1 | cut -d' ' -f2-)" \
    && pom="$(find . -name pom.xml -not -path '*/target/*' | awk '{ print length, $0 }' | sort -n | head -n1 | cut -d' ' -f2-)" \
    && boot_gradle="" \
    && if [ -n "$gradle_root" ]; then boot_gradle="$(find "$(dirname "$gradle_root")" \( -name build.gradle -o -name build.gradle.kts \) -not -path '*/build/*' -exec grep -lE "org\.springframework\.boot['\"]" {} + 2>/dev/null | head -n1)"; fi \
    && if [ -n "$boot_gradle" ]; then \
         cd "$(dirname "$gradle_root")" \
         && if [ -x ./gradlew ] && [ -f gradle/wrapper/gradle-wrapper.jar ]; then ./gradlew -q bootJar --no-daemon; else gradle -q bootJar --no-daemon; fi \
         && jar="$(ls -S $(find . -path '*/build/libs/*.jar' ! -name '*-plain.jar' ! -name '*-sources.jar' ! -name '*-javadoc.jar') | head -n1)"; \
       elif [ -n "$pom" ]; then \
         cd "$(dirname "$pom")" \
         && if [ -x ./mvnw ]; then ./mvnw -B -q package -Dmaven.test.skip=true; else mvn -B -q package -Dmaven.test.skip=true; fi \
         && jar="$(ls -S $(find . -path '*/target/*.jar' ! -name '*-sources.jar' ! -name '*-javadoc.jar') | head -n1)"; \
       elif [ -n "$gradle_root" ]; then echo "the Gradle tree under $(dirname "$gradle_root") applies no Spring Boot plugin (org.springframework.boot) and there is no pom.xml — nothing here produces an executable jar: the factory's scaffold is a VERIFY harness, the application's own build has to ship the jar" >&2; exit 1; \
       else echo "no pom.xml and no settings.gradle(.kts)/build.gradle(.kts) under /src — not a Maven or Gradle project" >&2; exit 1; fi \
    && cp "$jar" /app.jar

# A JRE 25, not 21: a jar the scaffold's toolchain compiled for 25 dies on a 21 JRE with UnsupportedClassVersionError;
# a Java-21 jar (the model-written poms) runs on 25. Corretto's headless image is the JRE: no GUI libraries.
FROM amazoncorretto:25.0.5-al2023-headless@sha256:d43cc2b87faf3e80d04659d315dd9f1dba2c1176cc9b48d9daed285856ac056c
# Java4Shell mitigation on every JVM this image starts, the application's included (owner decision 2026-11-18).
ENV JAVA_TOOL_OPTIONS=-XX:-UseBASE64Intrinsics
# The image has no useradd (no shadow-utils): the user is written as the image's own system users are, uid 10001.
RUN echo 'app:x:10001:10001:app:/app:/sbin/nologin' >> /etc/passwd && echo 'app:x:10001:' >> /etc/group
WORKDIR /app
COPY --from=build --chown=10001:10001 /app.jar /app/app.jar
EXPOSE 8080
USER 10001
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
