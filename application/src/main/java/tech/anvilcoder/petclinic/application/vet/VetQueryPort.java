package tech.anvilcoder.petclinic.application.vet;

import java.util.List;

import tech.anvilcoder.petclinic.domain.vet.Vet;

/**
 * Ausgehender Port zum Lesen der Tierärzte (UC-002).
 *
 * <p>BR-001 / GR-002 (Lazy Loading): Die Liste wird nie als Ganzes geliefert, sondern seitenweise, damit die
 * Zahl der pro Abruf gelesenen Zeilen nicht mit der Größe der Tabelle wächst.
 */
public interface VetQueryPort {

    /**
     * Liefert einen Ausschnitt der Tierärzte samt Fachgebieten in einer festen, wiederholbaren Reihenfolge.
     *
     * @param offset Anzahl der zu überspringenden Tierärzte, nicht negativ
     * @param limit  maximale Anzahl der gelieferten Tierärzte, größer als 0
     * @return die Tierärzte des Ausschnitts; leer, wenn keine (weiteren) vorhanden sind
     */
    List<Vet> findPage(int offset, int limit);
}
