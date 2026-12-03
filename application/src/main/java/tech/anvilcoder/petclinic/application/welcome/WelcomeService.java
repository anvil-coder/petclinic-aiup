package tech.anvilcoder.petclinic.application.welcome;

import tech.anvilcoder.petclinic.domain.clinic.ClinicProfile;
import org.springframework.stereotype.Service;

/** UC-001 View Welcome Page: answers the clinic profile the welcome resource shows. */
@Service
public class WelcomeService {

    public ClinicProfile profile() {
        return ClinicProfile.petClinic();
    }
}
