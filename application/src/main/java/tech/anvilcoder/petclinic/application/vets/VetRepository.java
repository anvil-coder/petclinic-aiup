package tech.anvilcoder.petclinic.application.vets;

/** Liefert gespeicherte Tierärzte samt Fachgebieten seitenweise. */
public interface VetRepository {

    /** Liefert eine Seite (nullbasiert) der Tierärzte, sortiert nach Nachname und Vorname. */
    VetPage findPage(int page, int size);
}