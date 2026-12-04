package tech.anvilcoder.petclinic.adapter.persistence;

import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import tech.anvilcoder.petclinic.application.vets.VetRepository;
import tech.anvilcoder.petclinic.domain.clinic.Vet;

/** Persistenz-Adapter für den Port {@link VetRepository}; mappt VetEntity auf das Domänenmodell Vet. */
@Repository
public class VetRepositoryAdapter implements VetRepository {

    private final VetJpaRepository jpaRepository;

    public VetRepositoryAdapter(VetJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vet> findAll() {
        return jpaRepository.findAll().stream().map(VetRepositoryAdapter::toDomain).toList();
    }

    private static Vet toDomain(VetEntity entity) {
        Long id = entity.getId() == null ? null : entity.getId().longValue();
        // Reihenfolge der Quelle bleibt erhalten, keine Sortierung
        List<String> specialties = entity.getSpecialties().stream().map(SpecialtyEntity::getName).toList();
        return new Vet(id, entity.getFirstName(), entity.getLastName(), specialties);
    }
}