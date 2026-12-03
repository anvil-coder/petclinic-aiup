package tech.anvilcoder.petclinic.adapter.web;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import tech.anvilcoder.petclinic.sensors.UseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

/** UC-001 View Welcome Page, proven against docs/use_cases/UC-001-view-welcome-page.md. */
@SpringBootTest
@AutoConfigureMockMvc
class UC001ViewWelcomePageTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @UseCase(id = "UC-001")
    void the_root_resource_names_the_clinic_and_links_its_areas() throws Exception {
        mvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.clinic").value("PetClinic"))
                .andExpect(jsonPath("$.links.owners").value("/api/owners"))
                .andExpect(jsonPath("$.links.veterinarians").value("/api/vets"))
                .andExpect(jsonPath("$.links.keys()").value(containsInAnyOrder("owners", "veterinarians")));
    }

    @Test
    @UseCase(id = "UC-001", businessRules = {"BR-001"})
    void the_welcome_resource_needs_no_credentials() throws Exception {
        mvc.perform(get("/").header("Authorization", ""))
                .andExpect(status().isOk());
    }
}
