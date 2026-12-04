package tech.anvilcoder.petclinic.adapter.web;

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

    @BeforeEach
    void testdaten_anlegen() {
        transaction.executeWithoutResult(status -> {
            vets.deleteAll();
            entityManager.createQuery("delete from SpecialtyEntity").executeUpdate();
        });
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
    void the_vets_endpoint_delivers_every_stored_vet_ordered_by_name() throws Exception {
        mvc.perform(get("/api/vets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.content[0].firstName").value("Linda"))
                .andExpect(jsonPath("$.content[0].lastName").value("Douglas"))
                .andExpect(jsonPath("$.content[1].firstName").value("Helen"))
                .andExpect(jsonPath("$.content[1].lastName").value("Leary"))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.size").value(20))
                .andExpect(jsonPath("$.totalElements").value(2))
                .andExpect(jsonPath("$.hasNext").value(false));
    }

    @Test
    @UseCase(id = "UC-002", scenario = "Main Success Scenario")
    void every_vet_carries_its_specialties_alphabetically() throws Exception {
        mvc.perform(get("/api/vets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].specialties", contains("dentistry", "surgery")))
                .andExpect(jsonPath("$.content[1].specialties", empty()));
    }
}