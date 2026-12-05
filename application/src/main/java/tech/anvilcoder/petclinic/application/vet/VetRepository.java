package tech.anvilcoder.petclinic.application.vet;

import java.util.List;

import tech.anvilcoder.petclinic.domain.clinic.Vet;

/**
 * Ausgangsport für die Tierarztliste.
 */
public interface VetRepository {

    /**
     * Liefert alle Tierärzte der Klinik.
     *
     * @return Liste aller Tierärzte, nie {@code null}
     */
    List<Vet> findAll();
}