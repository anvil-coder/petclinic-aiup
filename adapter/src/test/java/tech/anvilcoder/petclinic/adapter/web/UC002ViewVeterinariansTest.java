package tech.anvilcoder.petclinic.adapter.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import tech.anvilcoder.petclinic.adapter.persistence.SpecialtyEntity;
import tech.anvilcoder.petclinic.adapter.persistence.VetEntity;
import tech.anvilcoder.petclinic.adapter.persistence.VetJpaRepository;
import tech.anvilcoder.petclinic.sensors.UseCase;

/** UC-002 View Veterinarians, proven against docs/use_cases/UC-002-view-veterinarians.md. */
@SpringBootTest
@AutoConfigureMockMvc
class UC002ViewVeterinariansTest {

    private static final String HAUPTSZENARIO = "Main Success Scenario";

    @Autowired
    private MockMvc mvc;

    @Autowired
    private VetJpaRepository vetRepository;

    @Autowired
    private PlatformTransactionManager transactionManager;

    @PersistenceContext
    private EntityManager entityManager;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private TransactionTemplate transaktion() {
        return new TransactionTemplate(transactionManager);
    }

    @BeforeEach
    void datenbestandLeeren() {
        transaktion().executeWithoutResult(status -> {
            vetRepository.deleteAll();
            vetRepository.flush();
            entityManager.createQuery("delete from SpecialtyEntity").executeUpdate();
        });
    }

    private SpecialtyEntity neueFachrichtung(String name) throws Exception {
        Constructor<SpecialtyEntity> konstruktor = SpecialtyEntity.class.getDeclaredConstructor();
        konstruktor.setAccessible(true);
        SpecialtyEntity fachrichtung = konstruktor.newInstance();
        Field feld = SpecialtyEntity.class.getDeclaredField("name");
        feld.setAccessible(true);
        feld.set(fachrichtung, name);
        return fachrichtung;
    }

    private void speichereTierarzt(String vorname, String nachname, String... fachrichtungen) {
        transaktion().executeWithoutResult(status -> {
            VetEntity tierarzt = new VetEntity(vorname, nachname);
            for (String name : fachrichtungen) {
                try {
                    SpecialtyEntity fachrichtung = neueFachrichtung(name);
                    entityManager.persist(fachrichtung);
                    tierarzt.addSpecialty(fachrichtung);
                } catch (Exception e) {
                    throw new IllegalStateException("Testdaten konnten nicht angelegt werden: " + name, e);
                }
            }
            vetRepository.save(tierarzt);
        });
    }

    private List<JsonNode> tierarzteAusAntwort() throws Exception {
        var antwort = mvc.perform(get("/api/vets")).andExpect(status().isOk()).andReturn();
        JsonNode wurzel = objectMapper.readTree(antwort.getResponse().getContentAsString());
        JsonNode liste = wurzel.isArray() ? wurzel : wurzel.get("content");
        assertThat(liste).as("expected a JSON array of veterinarians but was %s", wurzel).isNotNull();
        assertThat(liste.isArray()).as("expected veterinarians as JSON array but was %s", liste).isTrue();
        List<JsonNode> ergebnis = new ArrayList<>();
        liste.forEach(ergebnis::add);
        return ergebnis;
    }

    private JsonNode finde(List<JsonNode> tierarzte, String vorname, String nachname) {
        return tierarzte.stream()
                .filter(t -> vorname.equals(t.path("firstName").asText())
                        && nachname.equals(t.path("lastName").asText()))
                .findFirst()
                .orElse(null);
    }

    private Set<String> fachgebiete(JsonNode tierarzt) {
        Set<String> namen = new TreeSet<>();
        tierarzt.path("specialties").forEach(n -> namen.add(n.asText()));
        return namen;
    }

    @Test
    @UseCase(id = "UC-002", scenario = HAUPTSZENARIO, businessRules = {})
    void anonymer_aufruf_antwortet_mit_status_200() throws Exception {
        speichereTierarzt("Helen", "Leary");

        mvc.perform(get("/api/vets"))
                .andExpect(status().isOk());
    }

    @Test
    @UseCase(id = "UC-002", scenario = HAUPTSZENARIO, businessRules = {})
    void jeder_persistierte_tierarzt_erscheint_genau_einmal() throws Exception {
        speichereTierarzt("Helen", "Leary", "radiology");
        speichereTierarzt("James", "Carter");
        speichereTierarzt("Linda", "Douglas", "dentistry", "surgery");

        List<JsonNode> tierarzte = tierarzteAusAntwort();

        assertThat(tierarzte).as("expected 3 veterinarians but was %s", tierarzte.size()).hasSize(3);
        for (String[] name : new String[][] {{"Helen", "Leary"}, {"James", "Carter"}, {"Linda", "Douglas"}}) {
            long anzahl = tierarzte.stream()
                    .filter(t -> name[0].equals(t.path("firstName").asText())
                            && name[1].equals(t.path("lastName").asText()))
                    .count();
            assertThat(anzahl)
                    .as("expected %s %s exactly once but was %s times", name[0], name[1], anzahl)
                    .isEqualTo(1L);
        }
    }

    @Test
    @UseCase(id = "UC-002", scenario = HAUPTSZENARIO, businessRules = {})
    void jeder_tierarzt_enthaelt_die_liste_seiner_fachgebiete() throws Exception {
        speichereTierarzt("Linda", "Douglas", "dentistry", "surgery");
        speichereTierarzt("Helen", "Leary", "radiology");

        List<JsonNode> tierarzte = tierarzteAusAntwort();

        JsonNode linda = finde(tierarzte, "Linda", "Douglas");
        JsonNode helen = finde(tierarzte, "Helen", "Leary");
        assertThat(linda).as("expected veterinarian Linda Douglas in response but was %s", tierarzte).isNotNull();
        assertThat(helen).as("expected veterinarian Helen Leary in response but was %s", tierarzte).isNotNull();
        assertThat(linda.path("specialties").isArray())
                .as("expected specialties as array but was %s", linda.path("specialties")).isTrue();
        assertThat(fachgebiete(linda))
                .as("expected specialties [dentistry, surgery] but was %s", fachgebiete(linda))
                .containsExactly("dentistry", "surgery");
        assertThat(fachgebiete(helen))
                .as("expected specialties [radiology] but was %s", fachgebiete(helen))
                .containsExactly("radiology");
    }

    @Test
    @UseCase(id = "UC-002", scenario = HAUPTSZENARIO, businessRules = {})
    void tierarzt_ohne_fachgebiet_erscheint_mit_leerer_fachgebietsliste() throws Exception {
        speichereTierarzt("James", "Carter");

        List<JsonNode> tierarzte = tierarzteAusAntwort();

        JsonNode james = finde(tierarzte, "James", "Carter");
        assertThat(james).as("expected veterinarian James Carter in response but was %s", tierarzte).isNotNull();
        JsonNode liste = james.path("specialties");
        assertThat(liste.isArray()).as("expected specialties as array but was %s", liste).isTrue();
        assertThat(liste.size()).as("expected 0 specialties but was %s", liste.size()).isZero();
    }

    @Test
    @UseCase(id = "UC-002", scenario = HAUPTSZENARIO, businessRules = {})
    void antwort_enthaelt_vorname_nachname_und_fachgebiete_je_tierarzt() throws Exception {
        speichereTierarzt("Helen", "Leary", "radiology");

        List<JsonNode> tierarzte = tierarzteAusAntwort();

        assertThat(tierarzte).as("expected 1 veterinarian but was %s", tierarzte.size()).hasSize(1);
        JsonNode tierarzt = tierarzte.get(0);
        assertThat(tierarzt.path("firstName").asText())
                .as("expected firstName Helen but was %s", tierarzt.path("firstName")).isEqualTo("Helen");
        assertThat(tierarzt.path("lastName").asText())
                .as("expected lastName Leary but was %s", tierarzt.path("lastName")).isEqualTo("Leary");
        assertThat(tierarzt.has("specialties"))
                .as("expected field specialties to be present but was %s", tierarzt).isTrue();
    }
}