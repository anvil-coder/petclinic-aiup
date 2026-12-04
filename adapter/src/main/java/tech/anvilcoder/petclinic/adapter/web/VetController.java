package tech.anvilcoder.petclinic.adapter.web;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.anvilcoder.petclinic.application.vets.VetService;

/** UC-002 View Veterinarians: liefert die Tierärzte samt Fachgebieten als JSON-Liste. */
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