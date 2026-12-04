package tech.anvilcoder.petclinic.adapter.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tech.anvilcoder.petclinic.application.vets.VetService;

/** UC-002 View Veterinarians: liefert die Tierärzte samt Fachgebieten seitenweise als JSON. */
@RestController
public class VetController {

    private final VetService service;
    private final int maxPageSize;

    public VetController(VetService service, @Value("${petclinic.vets.max-page-size:100}") int maxPageSize) {
        this.service = service;
        this.maxPageSize = maxPageSize;
    }

    @GetMapping("/api/vets")
    public VetPageResponse vets(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "20") int size) {
        if (page < 0 || size < 1 || size > maxPageSize) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "invalid page or size");
        }
        return VetPageResponse.from(service.listVets(page, size));
    }
}