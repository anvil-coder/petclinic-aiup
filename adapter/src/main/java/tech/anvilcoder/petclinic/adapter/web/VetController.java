package tech.anvilcoder.petclinic.adapter.web;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.anvilcoder.petclinic.application.vet.VetService;

/**
 * UC-002 View Veterinarians: Ressource für die Tierarztliste.
 * Der Zugriff ist öffentlich und erfordert keine Authentifizierung (ADR-005, GR-001).
 */
@RestController
public class VetController {

    private final VetService service;

    public VetController(VetService service) {
        this.service = service;
    }

    @GetMapping("/api/vets")
    public List<VetResponse> vets() {
        return service.listVets().stream().map(VetResponse::from).toList();
    }
}