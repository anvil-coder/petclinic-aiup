package com.generated.anvilcoderpetclinicaiup;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.startsWith;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.forwardedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Context guard: boots the Spring context once. It fires when a bean is missing, when two classes
 * claim the same job, or when the component scan does not reach all modules — exactly the errors
 * unit and slice tests CANNOT see, because they mock the missing collaborator. Do not delete it: it
 * is the only net for that.
 *
 * <p>It also holds the one jar that serves both halves: the root serves the Angular application's
 * index.html (the frontend module's build, on the classpath under static/), which links the
 * platform's theme (dark-factory #812) and then the project's brand (dark-factory #1078: brand.css,
 * which the platform writes, so no test reads its content; that the jar serves it is held here) and
 * mounts the application with the first paint of its app shell (dark-factory #1078: the skip link,
 * the header with the logo slot, the main area with the loading state of the status block, the
 * footer); a client-side route opened directly is answered with the same index; a file is served as
 * it is; and the API answers under /api, where an unknown path stays 404. A jar without the
 * frontend's build answers the root with 404, and the hosted application is a blank page; a jar
 * without the fallback answers a reloaded route with 404. The welcome page is a forward in MockMvc,
 * so its body is read from {@code /index.html} itself.
 */
@SpringBootTest
@AutoConfigureMockMvc
class ApplicationContextSmokeTest {

    private static final String THEME_LINK = "href=\"/theme.css\"";
    private static final String BRAND_LINK = "href=\"/brand.css\"";
    private static final String APP_ROOT = "<app-root class=\"app-shell\">";
    private static final List<String> SHELL =
            List.of(
                    "href=\"#main\"",
                    "class=\"app-header\"",
                    "class=\"app-logo\"",
                    "id=\"main\"",
                    "class=\"app-status\"",
                    "class=\"app-footer\"");
    private static final String THEME_HEADER =
            "/* GENERATED from tokens.json (dark-factory, tokens/build.mjs)";

    @Autowired private MockMvc mvc;

    @Test
    void the_context_comes_up() {
        // No assertion needed: booting up at all IS the assertion.
    }

    @Test
    void the_root_serves_the_angular_application_that_links_the_theme() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk()).andExpect(forwardedUrl("index.html"));
        mvc.perform(get("/index.html"))
                .andExpect(status().isOk())
                .andExpect(body(THEME_LINK))
                .andExpect(body(APP_ROOT));
    }

    @Test
    void the_index_links_the_brand_after_the_theme_and_the_jar_serves_it() throws Exception {
        String index =
                mvc.perform(get("/index.html")).andReturn().getResponse().getContentAsString();
        assertTrue(index.contains(THEME_LINK), "the index links the theme");
        assertTrue(
                index.indexOf(BRAND_LINK) > index.indexOf(THEME_LINK),
                "the index links the brand after the theme");
        mvc.perform(get("/brand.css")).andExpect(status().isOk());
    }

    @Test
    void the_index_carries_the_first_paint_of_the_app_shell() throws Exception {
        for (String part : SHELL) {
            mvc.perform(get("/index.html")).andExpect(status().isOk()).andExpect(body(part));
        }
    }

    @Test
    void a_client_side_route_opened_directly_is_answered_with_the_application_s_index()
            throws Exception {
        mvc.perform(get("/bookings")).andExpect(status().isOk()).andExpect(body(APP_ROOT));
        mvc.perform(get("/bookings/42")).andExpect(status().isOk()).andExpect(body(APP_ROOT));
    }

    @Test
    void a_file_is_served_as_it_is_and_a_missing_one_stays_404() throws Exception {
        mvc.perform(get("/theme.css"))
                .andExpect(status().isOk())
                .andExpect(content().string(startsWith(THEME_HEADER)));
        mvc.perform(get("/missing.js")).andExpect(status().isNotFound());
    }

    @Test
    void the_api_answers_under_api() throws Exception {
        mvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void an_unknown_api_path_stays_404_and_never_becomes_the_index() throws Exception {
        mvc.perform(get("/api/unknown")).andExpect(status().isNotFound());
        mvc.perform(get("/api")).andExpect(status().isNotFound());
    }

    private static ResultMatcher body(String fragment) {
        return content().string(containsString(fragment));
    }
}
