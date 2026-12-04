package tech.anvilcoder.petclinic.domain.clinic;

import java.util.List;

/**
 * Eine Tierärztin bzw. ein Tierarzt der Klinik. Die Fachgebiete sind als Namen abgebildet; die Zuordnung
 * (VET_SPECIALTY) ist Sache des Adapters.
 */
public record Vet(Long id, String firstName, String lastName, List<String> specialties) {

    public Vet {
        specialties = specialties == null ? List.of() : List.copyOf(specialties);
    }
}