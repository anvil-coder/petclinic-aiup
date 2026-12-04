package tech.anvilcoder.petclinic.application.vets;

import java.util.List;
import tech.anvilcoder.petclinic.domain.clinic.Vet;

/** Eine Seite der Tierärzte samt Angaben zur Gesamtmenge. */
public record VetPage(List<Vet> content, int page, int size, long totalElements, boolean hasNext) {
}