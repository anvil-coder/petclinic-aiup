package tech.anvilcoder.petclinic.adapter.persistence;

import java.util.LinkedHashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

/**
 * JPA-Entität für die Tabelle VET (Tierarzt) samt Join-Tabelle VET_SPECIALTY.
 */
@Entity
@Table(name = "VET")
public class VetEntity {

    /** Generierter Primärschlüssel. */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    /** Vorname des Tierarztes (Pflichtfeld). */
    @Column(name = "first_name", nullable = false, length = 30)
    private String firstName;

    /** Nachname des Tierarztes (Pflichtfeld). */
    @Column(name = "last_name", nullable = false, length = 30)
    private String lastName;

    /** Fachrichtungen des Tierarztes (n:m über VET_SPECIALTY, lazy geladen). */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "VET_SPECIALTY",
            joinColumns = @JoinColumn(name = "vet_id"),
            inverseJoinColumns = @JoinColumn(name = "specialty_id"))
    private Set<SpecialtyEntity> specialties = new LinkedHashSet<>();

    /** Default-Konstruktor für JPA. */
    protected VetEntity() {
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Set<SpecialtyEntity> getSpecialties() {
        return specialties;
    }
}