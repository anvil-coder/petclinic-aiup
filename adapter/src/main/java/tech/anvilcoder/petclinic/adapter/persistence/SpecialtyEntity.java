package tech.anvilcoder.petclinic.adapter.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * JPA-Entität für die Tabelle SPECIALTY (tierärztliche Fachrichtung, z. B. Radiologie oder Chirurgie).
 */
@Entity
@Table(name = "SPECIALTY")
public class SpecialtyEntity {

    /** Eindeutiger Schlüssel, vom Server per Sequenz vergeben. */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    /** Anzeigename der Fachrichtung (Pflichtfeld, eindeutig, max. 80 Zeichen). */
    @Column(name = "name", nullable = false, unique = true, length = 80)
    private String name;

    /** Default-Konstruktor, von JPA benötigt. */
    protected SpecialtyEntity() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}