package tech.anvilcoder.petclinic.adapter.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * JPA-Entität für die Tabelle SPECIALTY: eine Fachrichtung, die Tierärzten zugeordnet werden kann.
 */
@Entity
@Table(name = "SPECIALTY")
public class SpecialtyEntity {

    /** Technischer Primärschlüssel, von der Datenbank (Sequenz) generiert. */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    /** Anzeigename der Fachrichtung (Pflichtfeld, eindeutig, max. 80 Zeichen). */
    @Column(name = "name", nullable = false, unique = true, length = 80)
    private String name;

    /** Parameterloser Konstruktor, wird von JPA benötigt. */
    protected SpecialtyEntity() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}