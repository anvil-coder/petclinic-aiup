package tech.anvilcoder.petclinic.adapter.persistence;

import java.util.List;

import org.springframework.stereotype.Repository;
import tech.anvilcoder.petclinic.application.vet.VetRepository;
import tech.anvilcoder.petclinic.domain.vet.Vet;

/**
 * Persistenz-Adapter für den Port {@link VetRepository}: liest Tierärzte per JPA und mappt sie auf das Domain-Record.
 */
@Repository
public class VetPersistenceAdapter implements VetRepository {

    private final JpaVetRepository jpaVetRepository;

    public VetPersistenceAdapter(JpaVetRepository jpaVetRepository) {
        this.jpaVetRepository = jpaVetRepository;
    }

    /** Liefert alle Tierärzte nach Nachname und Vorname sortiert; bei leerer Tabelle eine leere Liste. */
    @Override
    public List<Vet> findAllOrdered() {
        return jpaVetRepository.findAllWithSpecialties().stream()
                .map(VetPersistenceAdapter::toDomain)
                .toList();
    }

    private static Vet toDomain(VetEntity entity) {
        List<String> specialties = entity.getSpecialties().stream()
                .map(SpecialtyEntity::getName)
                .toList();
        return new Vet(entity.getId(), entity.getFirstName(), entity.getLastName(), specialties);
    }
}