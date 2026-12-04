package tech.anvilcoder.petclinic.adapter.web;

import java.util.List;

import tech.anvilcoder.petclinic.domain.clinic.Vet;

/**
 * Antwortobjekt für einen Tierarzt in der Liste aus UC-002.
 *
 * <p>Gemäß Hauptszenario enthält es Vor- und Nachname sowie die Namen der Fachrichtungen;
 * eine technische Kennung wird dort nicht genannt und deshalb nicht ausgeliefert.
 *
 * @param firstName   Vorname
 * @param lastName    Nachname
 * @param specialties Namen der Fachrichtungen; leer, wenn keine vorhanden sind
 */
public record VetResponse(String firstName, String lastName, List<String> specialties) {

    /**
     * Überträgt einen Tierarzt aus der Domäne in die Antwortdarstellung.
     *
     * @param vet Tierarzt aus der Domäne
     * @return Antwortobjekt mit den Fachrichtungen in der Reihenfolge der Domäne
     */
    public static VetResponse from(Vet vet) {
        return new VetResponse(vet.firstName(), vet.lastName(), vet.specialties());
    }
}