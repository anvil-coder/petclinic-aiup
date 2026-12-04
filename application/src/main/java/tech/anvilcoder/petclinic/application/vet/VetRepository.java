package tech.anvilcoder.petclinic.application.vet;

import java.util.List;

import tech.anvilcoder.petclinic.domain.vet.Vet;

/**
 * Ausgangsport zum Lesen der Tierärzte.
 */
public interface VetRepository {

    /**
     * Liefert alle registrierten Tierärzte deterministisch sortiert nach Nachname,
     * bei gleichem Nachnamen nach Vorname (GR-003).
     *
     * @return die sortierte Liste; leer, wenn keine Tierärzte registriert sind, niemals {@code null}
     */
    List<Vet> findAllOrdered();
}