package tech.anvilcoder.petclinic.application.vet;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.anvilcoder.petclinic.domain.clinic.Vet;

/** UC-002 View Veterinarians: liefert die Tierärzte der Klinik für die Listenansicht. */
@Service
@Transactional(readOnly = true)
public class VetService {

    private final VetRepository repository;

    public VetService(VetRepository repository) {
        this.repository = repository;
    }

    /** Liefert alle Tierärzte unverändert, so wie das Repository sie ausgibt. */
    public List<Vet> listVets() {
        return repository.findAll();
    }
}