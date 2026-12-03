package tech.anvilcoder.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Context guard: boots the Spring context once. It fires when a bean is missing, when two
 * classes claim the same job, or when the component scan does not reach all modules —
 * exactly the errors unit and slice tests CANNOT see, because they mock the missing
 * collaborator. Do not delete it: it is the only net for that.
 */
@SpringBootTest
class ApplicationContextSmokeTest {

    @Test
    void the_context_comes_up() {
        // No assertion needed: booting up at all IS the assertion.
    }
}
