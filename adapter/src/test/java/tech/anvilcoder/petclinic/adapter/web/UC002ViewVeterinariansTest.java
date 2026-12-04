package tech.anvilcoder.petclinic.adapter.web;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.empty;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import jakarta.persistence.EntityManager;
import java.util.LinkedHashSet;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.support.TransactionTemplate;
import tech.anvilcoder.petclinic.adapter.persistence.SpecialtyEntity;
import tech.anvilcoder.petclinic.adapter.persistence.VetEntity;
import tech.anvilcoder.petclinic.adapter.persistence.VetJpaRepository;
import tech.anvilcoder.petclinic.sensors.UseCase;

/** UC-002 View Veterinarians, proven against docs/use_cases/UC-002-view-veterinarians.md. */
@SpringBootTest
@AutoConfigureMockMvc
class UC002ViewVeterinariansTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private VetJpaRepository vets;

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private TransactionTemplate transaction;

    private void tabellen_leeren() {
        transaction.executeWithoutResult(status -> {
            entityManager.createNativeQuery("delete from vet_specialty").executeUpdate();
            entityManager.createNativeQuery("delete from vet").executeUpdate();
            entityManager.createNativeQuery("delete from specialty").executeUpdate();
        });
    }

    @BeforeEach
    void testdaten_anlegen() {
        tabellen_leeren();
        transaction.executeWithoutResult(status -> {
            SpecialtyEntity surgery = new SpecialtyEntity("surgery");
            SpecialtyEntity dentistry = new SpecialtyEntity("dentistry");
            entityManager.persist(surgery);
            entityManager.persist(dentistry);

            VetEntity douglas = new VetEntity("Linda", "Douglas");
            Set<SpecialtyEntity> fachgebiete = new LinkedHashSet<>();
            fachgebiete.add(surgery);
            fachgebiete.add(dentistry);
            douglas.setSpecialties(fachgebiete);
            vets.save(douglas);
            vets.save(new VetEntity("Helen", "Leary"));
        });
    }

    @Test
    @UseCase(id = "UC-002", scenario = "Main Success Scenario")
    void the_vets_endpoint_is_available() throws Exception {
        mvc.perform(get("/api/vets"))
                .andExpect(status().isOk());
    }

    @Test
    @UseCase(id = "UC-002", scenario = "Main Success Scenario")
    void the_vets_endpoint_delivers_every_stored_vet() throws Exception {
        mvc.perform(get("/api/vets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.totalElements").value(2))
                .andExpect(jsonPath("$.hasNext").value(false))
                .andExpect(jsonPath("$.content[0].lastName").value("Douglas"))
                .andExpect(jsonPath("$.content[?(@.lastName=='Douglas')].firstName", contains("Linda")))
                .andExpect(jsonPath("$.content[?(@.lastName=='Leary')].firstName", contains("Helen")));
    }

    @Test
    @UseCase(id = "UC-002", scenario = "A1: No Veterinarians Registered")
    void without_vets_the_page_is_empty() throws Exception {
        tabellen_leeren();
        mvc.perform(get("/api/vets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", empty()))
                .andExpect(jsonPath("$.totalElements").value(0))
                .andExpect(jsonPath("$.hasNext").value(false));
    }

    @Test
    @UseCase(id = "UC-002", scenario = "Main Success Scenario", businessRules = {"BR-001"})
    void the_vets_are_served_page_by_page() throws Exception {
        mvc.perform(get("/api/vets").param("page", "0").param("size", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.size").value(1))
                .andExpect(jsonPath("$.totalElements").value(2))
                .andExpect(jsonPath("$.hasNext").value(true));
        mvc.perform(get("/api/vets").param("page", "1").param("size", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].lastName").value("Leary"))
                .andExpect(jsonPath("$.hasNext").value(false));
    }

    @Test
    @UseCase(id = "UC-002", scenario = "Main Success Scenario", businessRules = {"BR-002"})
    void the_specialties_are_ordered_alphabetically() throws Exception {
        mvc.perform(get("/api/vets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].specialties", contains("dentistry", "surgery")));
    }

    @Test
    @UseCase(id = "UC-002", scenario = "Main Success Scenario", businessRules = {"BR-003"})
    void the_vets_endpoint_needs_no_credentials() throws Exception {
        mvc.perform(get("/api/vets").header("Authorization", ""))
                .andExpect(status().isOk());
    }

    @Test
    @UseCase(id = "UC-002", scenario = "Main Success Scenario")
    void every_vet_carries_its_specialties() throws Exception {
        mvc.perform(get("/api/vets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[?(@.lastName=='Douglas')].specialties[*]",
                        containsInAnyOrder("dentistry", "surgery")))
                .andExpect(jsonPath("$.content[?(@.lastName=='Leary')].specialties[*]", empty()));
    }
}