package tech.anvilcoder.petclinic.adapter.persistence;

import java.util.List;

import org.springframework.stereotype.Repository;
import tech.anvilcoder.petclinic.application.vet.VetRepository;
import tech.anvilcoder.petclinic.domain.clinic.Vet;

/**
 * JPA-Adapter für den Port {@link VetRepository}: liest Tierärzte samt Fachrichtungen aus der Datenbank.
 */
@Repository
public class JpaVetRepository implements VetRepository {

    private final VetJpaRepository jpaRepository;

    public JpaVetRepository(VetJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<Vet> findAll() {
        return jpaRepository.findAllWithSpecialties().stream()
                .map(JpaVetRepository::toDomain)
                .toList();
    }

    /** Bildet die Entität auf das Domänen-Record ab; ohne Fachrichtung entsteht eine leere Liste. */
    private static Vet toDomain(VetEntity entity) {
        List<String> specialtyNames = entity.getSpecialties().stream()
                .map(SpecialtyEntity::getName)
                .toList();
        return new Vet(entity.getId(), entity.getFirstName(), entity.getLastName(), specialtyNames);
    }
}