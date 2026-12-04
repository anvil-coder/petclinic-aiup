package tech.anvilcoder.petclinic.application.vets;

import org.springframework.stereotype.Service;

/** UC-002 View Veterinarians: liefert die Tierärzte samt Fachgebieten für die Übersicht. */
@Service
public class VetService {

    private final VetRepository repository;

    public VetService(VetRepository repository) {
        this.repository = repository;
    }

    /** Hauptszenario: die angeforderte Seite der gespeicherten Tierärzte. */
    public VetPage listVets(int page, int size) {
        return repository.findPage(page, size);
    }
}