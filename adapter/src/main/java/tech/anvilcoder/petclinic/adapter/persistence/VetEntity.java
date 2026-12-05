package tech.anvilcoder.petclinic.adapter.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import java.util.HashSet;
import java.util.Set;

/**
 * JPA-Entität für die Tabelle VET: ein Tierarzt der Klinik, der keine, eine oder mehrere Fachrichtungen haben kann.
 */
@Entity
@Table(name = "VET")
public class VetEntity {

    /** Technischer Primärschlüssel, von der Datenbank (Sequenz) generiert. */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    /** Vorname des Tierarztes (Pflichtfeld, max. 30 Zeichen). */
    @Column(name = "first_name", nullable = false, length = 30)
    private String firstName;

    /** Nachname des Tierarztes (Pflichtfeld, max. 30 Zeichen). */
    @Column(name = "last_name", nullable = false, length = 30)
    private String lastName;

    /** Fachrichtungen des Tierarztes über die Verknüpfungstabelle VET_SPECIALTY; leer ist zulässig. */
    @ManyToMany
    @JoinTable(
            name = "VET_SPECIALTY",
            joinColumns = @JoinColumn(name = "vet_id"),
            inverseJoinColumns = @JoinColumn(name = "specialty_id"))
    private Set<SpecialtyEntity> specialties = new HashSet<>();

    /** Parameterloser Konstruktor, wird von JPA benötigt. */
    protected VetEntity() {
    }

    public VetEntity(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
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

    /** Ordnet dem Tierarzt eine weitere Fachrichtung zu. */
    public void addSpecialty(SpecialtyEntity specialty) {
        specialties.add(specialty);
    }
}