package tech.anvilcoder.petclinic.domain.clinic;

import java.util.List;

/**
 * What a visitor learns on arrival (UC-001): the clinic's name and the areas the application offers. The domain
 * states the areas as names; which URL each one has is the adapter's business.
 */
public record ClinicProfile(String name, List<String> areas) {

    public static final String OWNERS = "owners";
    public static final String VETERINARIANS = "veterinarians";

    public static ClinicProfile petClinic() {
        return new ClinicProfile("PetClinic", List.of(OWNERS, VETERINARIANS));
    }
}
