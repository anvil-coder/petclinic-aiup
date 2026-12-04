package tech.anvilcoder.petclinic.domain.clinic;

import java.util.List;

/**
 * Tierarzt der Klinik mit seinen Fachrichtungen (UC-002).
 *
 * @param id          technische Kennung
 * @param firstName   Vorname
 * @param lastName    Nachname
 * @param specialties Namen der Fachrichtungen; nie {@code null}, unveränderlich
 */
public record Vet(Long id, String firstName, String lastName, List<String> specialties) {

    public Vet {
        // Null-sicher: keine Fachrichtungen ergeben eine leere, unveränderliche Liste.
        specialties = specialties == null ? List.of() : List.copyOf(specialties);
    }
}