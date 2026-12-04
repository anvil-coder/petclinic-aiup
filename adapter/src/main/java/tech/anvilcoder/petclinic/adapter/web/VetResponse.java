package tech.anvilcoder.petclinic.adapter.web;

import java.util.List;
import tech.anvilcoder.petclinic.domain.clinic.Vet;

/** Antwortdarstellung eines Tierarztes für die Web-Schicht. */
public record VetResponse(Long id, String firstName, String lastName, List<String> specialties) {

    public static VetResponse from(Vet vet) {
        return new VetResponse(vet.id(), vet.firstName(), vet.lastName(), vet.specialties());
    }
}