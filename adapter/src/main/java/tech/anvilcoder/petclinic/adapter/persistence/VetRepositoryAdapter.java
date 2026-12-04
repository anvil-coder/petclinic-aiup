package tech.anvilcoder.petclinic.adapter.persistence;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import tech.anvilcoder.petclinic.application.vets.VetPage;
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
    public VetPage findPage(int page, int size) {
        PageRequest request = PageRequest.of(page, size, Sort.by("lastName", "firstName"));
        Page<VetEntity> result = jpaRepository.findAll(request);
        List<Vet> content = result.getContent().stream().map(VetRepositoryAdapter::toDomain).toList();
        return new VetPage(content, page, size, result.getTotalElements(), result.hasNext());
    }

    private static Vet toDomain(VetEntity entity) {
        Long id = entity.getId() == null ? null : entity.getId().longValue();
        List<String> specialties = entity.getSpecialties().stream().map(SpecialtyEntity::getName).sorted().toList();
        return new Vet(id, entity.getFirstName(), entity.getLastName(), specialties);
    }
}