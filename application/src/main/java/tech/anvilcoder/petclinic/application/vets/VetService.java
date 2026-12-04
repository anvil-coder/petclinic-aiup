package tech.anvilcoder.petclinic.application.vets;

import java.util.List;

import org.springframework.stereotype.Service;
import tech.anvilcoder.petclinic.domain.clinic.Vet;

/** UC-002 View Veterinarians: liefert die Tierärzte samt Fachgebieten für die Übersicht. */
@Service
public class VetService {

    private final VetRepository repository;

    public VetService(VetRepository repository) {
        this.repository = repository;
    }

    /** Hauptszenario: alle gespeicherten Tierärzte. */
    public List<Vet> listVets() {
        return repository.findAll();
    }
}