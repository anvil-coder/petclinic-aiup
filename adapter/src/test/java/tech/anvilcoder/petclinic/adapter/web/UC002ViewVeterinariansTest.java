package tech.anvilcoder.petclinic.adapter.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tech.anvilcoder.petclinic.sensors.UseCase;

/** UC-002 View Veterinarians, proven against docs/use_cases/UC-002-view-veterinarians.md. */
@SpringBootTest
@AutoConfigureMockMvc
class UC002ViewVeterinariansTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @UseCase(id = "UC-002", scenario = "A1: No Veterinarians Registered")
    void without_registered_veterinarians_the_list_is_empty() throws Exception {
        mvc.perform(get("/api/vets"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());
    }
}
