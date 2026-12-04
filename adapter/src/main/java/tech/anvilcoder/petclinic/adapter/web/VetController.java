package tech.anvilcoder.petclinic.adapter.web;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.anvilcoder.petclinic.application.vet.VetService;
import tech.anvilcoder.petclinic.domain.vet.Vet;

/**
 * UC-002 View Veterinarians: liefert die Tierärzte mit ihren Spezialitäten als JSON. Sind keine Tierärzte
 * registriert (A1), antwortet der Endpunkt mit 200 und einer leeren Liste.
 */
@RestController
@RequestMapping("/api/vets")
public class VetController {

    private final VetService vetService;

    public VetController(VetService vetService) {
        this.vetService = vetService;
    }

    @GetMapping
    public List<VetResponse> listVets() {
        return vetService.listVets().stream().map(VetResponse::from).toList();
    }

    /** Die JSON-Darstellung eines Tierarztes; die Spezialitäten sind bereits alphabetisch sortiert (GR-003). */
    public record VetResponse(Long id, String firstName, String lastName, List<String> specialties) {

        static VetResponse from(Vet vet) {
            return new VetResponse(vet.id(), vet.firstName(), vet.lastName(), vet.specialties());
        }
    }
}