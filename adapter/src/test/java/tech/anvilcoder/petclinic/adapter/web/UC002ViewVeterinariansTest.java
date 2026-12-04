package tech.anvilcoder.petclinic.adapter.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

import tech.anvilcoder.petclinic.sensors.UseCase;

/** UC-002 View Veterinarians, proven against docs/use_cases/UC-002-view-veterinarians.md. */
@SpringBootTest
@AutoConfigureMockMvc
class UC002ViewVeterinariansTest {

    private static final int TOTAL_VETS = 25;

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JdbcTemplate jdbc;

    @BeforeEach
    void clearReferenceData() {
        deleteAll();
    }

    @AfterEach
    void removeReferenceData() {
        deleteAll();
    }

    private void deleteAll() {
        jdbc.update("DELETE FROM VET_SPECIALTY");
        jdbc.update("DELETE FROM VET");
        jdbc.update("DELETE FROM SPECIALTY");
    }

    private void insertVet(long id, String firstName, String lastName) {
        jdbc.update("INSERT INTO VET (id, first_name, last_name) VALUES (?, ?, ?)", id, firstName, lastName);
    }

    private void insertSpecialty(long id, String name) {
        jdbc.update("INSERT INTO SPECIALTY (id, name) VALUES (?, ?)", id, name);
    }

    private void assign(long vetId, long specialtyId) {
        jdbc.update("INSERT INTO VET_SPECIALTY (vet_id, specialty_id) VALUES (?, ?)", vetId, specialtyId);
    }

    private void insertManyVets(int count) {
        for (int i = 1; i <= count; i++) {
            insertVet(i, "First%02d".formatted(i), "Last%02d".formatted(i));
        }
    }

    @Test
    @UseCase(id = "UC-002", scenario = "Main Success Scenario", businessRules = {"BR-001"})
    void the_vets_are_served_page_by_page_ordered_by_name_with_their_specialties() throws Exception {
        insertVet(1, "Linda", "Douglas");
        insertVet(2, "James", "Carter");
        insertVet(3, "Helen", "Leary");
        insertSpecialty(1, "surgery");
        insertSpecialty(2, "radiology");
        assign(1, 1);
        assign(1, 2);

        mvc.perform(get("/api/vets").param("page", "0").param("size", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].firstName").value("James"))
                .andExpect(jsonPath("$[0].lastName").value("Carter"))
                .andExpect(jsonPath("$[0].specialties.length()").value(0))
                .andExpect(jsonPath("$[1].lastName").value("Douglas"))
                .andExpect(jsonPath("$[1].specialties[0]").value("radiology"))
                .andExpect(jsonPath("$[1].specialties[1]").value("surgery"));

        mvc.perform(get("/api/vets").param("page", "1").param("size", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].lastName").value("Leary"));
    }

    @Test
    @UseCase(id = "UC-002", scenario = "Main Success Scenario", businessRules = {"BR-001"})
    void without_paging_parameters_the_first_twenty_vets_are_delivered() throws Exception {
        insertManyVets(TOTAL_VETS);

        mvc.perform(get("/api/vets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(20))
                .andExpect(jsonPath("$[0].lastName").value("Last01"));

        mvc.perform(get("/api/vets").param("page", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(TOTAL_VETS - 20))
                .andExpect(jsonPath("$[0].lastName").value("Last21"));
    }

    @Test
    @UseCase(id = "UC-002", scenario = "Main Success Scenario", businessRules = {"BR-001"})
    void the_backend_refuses_page_sizes_that_would_deliver_the_whole_list() throws Exception {
        insertManyVets(TOTAL_VETS);

        mvc.perform(get("/api/vets").param("size", "101"))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/api/vets").param("size", "0"))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/api/vets").param("page", "-1"))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/api/vets").param("size", "100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(TOTAL_VETS));
    }

    @Test
    @UseCase(id = "UC-002", scenario = "A1: No Veterinarians Registered", businessRules = {"BR-001"})
    void an_empty_clinic_yields_an_empty_page() throws Exception {
        mvc.perform(get("/api/vets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }
}