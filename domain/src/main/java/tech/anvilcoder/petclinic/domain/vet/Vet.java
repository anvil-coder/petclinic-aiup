package tech.anvilcoder.petclinic.domain.vet;

import java.util.List;

/**
 * A veterinarian as UC-002 shows them: name and specialties. The specialties are kept alphabetically by name
 * (BR-002, GR-003), so the constructor sorts them; null counts as no specialties.
 */
public record Vet(Long id, String firstName, String lastName, List<String> specialties) {

    public Vet {
        specialties = specialties == null
                ? List.of()
                : specialties.stream().sorted().toList();
        specialties = List.copyOf(specialties);
    }
}