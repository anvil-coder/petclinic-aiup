package tech.anvilcoder.petclinic.adapter.web;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import tech.anvilcoder.petclinic.application.vet.VetService;
import tech.anvilcoder.petclinic.domain.vet.Vet;

/**
 * UC-002 Tierärzte anzeigen: liefert die Tierärzte mit ihren Fachgebieten. Der Zugriff ist anonym (BR-003).
 * Die Liste wird immer seitenweise geliefert (BR-001); die Seitengrenzen prüft der Dienst, der Controller
 * reicht sie nur durch und kann sie daher nicht umgehen.
 */
@RestController
public class VetController {

    private final VetService vets;

    public VetController(VetService vets) {
        this.vets = vets;
    }

    @GetMapping("/api/vets")
    public List<VetResponse> vets(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        try {
            return vets.listVets(page, size).stream().map(VetResponse::from).toList();
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    /** JSON-Darstellung eines Tierarztes. */
    public record VetResponse(Long id, String firstName, String lastName, List<String> specialties) {

        static VetResponse from(Vet vet) {
            return new VetResponse(vet.id(), vet.firstName(), vet.lastName(), vet.specialties());
        }
    }
}
