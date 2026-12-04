package tech.anvilcoder.petclinic.domain.vet;

import java.util.List;

/**
 * Eine Tierärztin bzw. ein Tierarzt der Klinik (UC-002) mit den Namen der Fachgebiete. Die Reihenfolge der
 * Fachgebiete legt der Aufrufer fest; der Record kopiert die Liste nur defensiv.
 */
public record Vet(Long id, String firstName, String lastName, List<String> specialties) {

    public Vet {
        specialties = List.copyOf(specialties);
    }
}