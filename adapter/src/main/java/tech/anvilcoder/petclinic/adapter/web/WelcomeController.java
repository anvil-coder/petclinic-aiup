package tech.anvilcoder.petclinic.adapter.web;

import tech.anvilcoder.petclinic.application.welcome.WelcomeService;
import tech.anvilcoder.petclinic.domain.clinic.ClinicProfile;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * UC-001 View Welcome Page: the API's root resource. It names the clinic and links the areas a client navigates to;
 * the Angular client renders the welcome page from it (ADR-002).
 */
@RestController
public class WelcomeController {

    private static final Map<String, String> AREA_PATHS = Map.of(
            ClinicProfile.OWNERS, "/api/owners",
            ClinicProfile.VETERINARIANS, "/api/vets");

    private final WelcomeService welcome;

    public WelcomeController(WelcomeService welcome) {
        this.welcome = welcome;
    }

    @GetMapping("/")
    public Map<String, Object> welcome() {
        ClinicProfile profile = welcome.profile();
        Map<String, String> links = new LinkedHashMap<>();
        for (String area : profile.areas()) {
            links.put(area, AREA_PATHS.get(area));
        }
        return Map.of("clinic", profile.name(), "links", links);
    }
}
