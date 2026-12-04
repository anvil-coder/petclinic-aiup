package tech.anvilcoder.petclinic.application.vet;

import java.util.List;

import org.springframework.stereotype.Service;
import tech.anvilcoder.petclinic.domain.vet.Vet;

/**
 * UC-002 View Veterinarians: liefert die Tierärzte, sortiert nach Nachname und Vorname (GR-003).
 * Sind keine Tierärzte registriert (A1), ist das Ergebnis eine leere Liste.
 */
@Service
public class VetService {

    private final VetRepository vetRepository;

    public VetService(VetRepository vetRepository) {
        this.vetRepository = vetRepository;
    }

    public List<Vet> listVets() {
        List<Vet> vets = vetRepository.findAllOrdered();
        return vets == null ? List.of() : vets;
    }
}