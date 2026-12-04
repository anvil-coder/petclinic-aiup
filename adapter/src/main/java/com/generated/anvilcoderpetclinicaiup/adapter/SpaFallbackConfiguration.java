package com.generated.anvilcoderpetclinicaiup.adapter;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.PathResourceResolver;

import java.io.IOException;

/**
 * The single-page fallback: a path the Angular router owns (outside /api, no dot in its last
 * segment) is answered with index.html, so a reloaded or shared deep link opens the application
 * instead of a 404 - what the angular-app hosting stack's nginx did with try_files. A file is
 * served as it is, a missing file with an extension and an unknown /api path stay 404.
 *
 * <p>It replaces Spring Boot's own handler for /** with the same location (the frontend module's
 * static/) and one resolver more; the welcome page at / and every controller come first, as before.
 */
@Configuration
public class SpaFallbackConfiguration implements WebMvcConfigurer {

    private static final String STATIC_LOCATION = "classpath:/static/";
    private static final String INDEX = "index.html";
    private static final String API = "api";

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**")
                .addResourceLocations(STATIC_LOCATION)
                .resourceChain(true)
                .addResolver(new IndexFallbackResolver());
    }

    /** {@code true} for a path the client-side router owns: not under /api, no dot at the end. */
    static boolean isClientRoute(String resourcePath) {
        String path = resourcePath.startsWith("/") ? resourcePath.substring(1) : resourcePath;
        if (path.equals(API) || path.startsWith(API + "/")) {
            return false;
        }
        String lastSegment = path.substring(path.lastIndexOf('/') + 1);
        return !lastSegment.contains(".");
    }

    /** The file when it exists, else the index for a client-side route, else nothing (404). */
    static final class IndexFallbackResolver extends PathResourceResolver {

        @Override
        protected Resource getResource(String resourcePath, Resource location) throws IOException {
            Resource file = super.getResource(resourcePath, location);
            if (file != null || !isClientRoute(resourcePath)) {
                return file;
            }
            return super.getResource(INDEX, location);
        }
    }
}
