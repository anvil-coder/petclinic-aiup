package tech.anvilcoder.petclinic.adapter.persistence;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

/**
 * JPA-Entität für die Tabelle VET (Tierärztin bzw. Tierarzt der Klinik) samt Join-Tabelle VET_SPECIALTY.
 */
@Entity
@Table(name = "VET")
public class VetEntity {

    /** Eindeutiger Schlüssel, vom Server per Sequenz vergeben. */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    /** Vorname (Pflichtfeld, max. 30 Zeichen). */
    @Column(name = "first_name", nullable = false, length = 30)
    private String firstName;

    /** Nachname (Pflichtfeld, max. 30 Zeichen). */
    @Column(name = "last_name", nullable = false, length = 30)
    private String lastName;

    /**
     * Fachgebiete; sie werden erst beim Zugriff geladen (BR-001, Lazy Loading) und nach Name geordnet,
     * damit die Reihenfolge deterministisch ist (BR-002).
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "VET_SPECIALTY",
            joinColumns = @JoinColumn(name = "vet_id"),
            inverseJoinColumns = @JoinColumn(name = "specialty_id"))
    @OrderBy("name ASC")
    private List<SpecialtyEntity> specialties = new ArrayList<>();

    /** Default-Konstruktor, von JPA benötigt. */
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

    public List<SpecialtyEntity> getSpecialties() {
        return specialties;
    }
}
