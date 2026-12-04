package tech.anvilcoder.petclinic.adapter.persistence;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import tech.anvilcoder.petclinic.application.vet.VetQueryPort;
import tech.anvilcoder.petclinic.domain.vet.Vet;

/**
 * Persistenz-Adapter für {@link VetQueryPort} (UC-002): liest über {@link VetJpaRepository} und mappt die
 * Entitäten auf den framework-freien Record {@link Vet}.
 *
 * <p>Die lazy geladenen Fachgebiete werden beim Mappen berührt, daher muss der Aufruf innerhalb der
 * Transaktion des Aufrufers (VetService, readOnly) laufen. {@code @Transactional} schließt sich dieser
 * Transaktion an und eröffnet nur dann selbst eine, wenn keine läuft.
 */
@Component
public class VetPersistenceAdapter implements VetQueryPort {

    private final VetJpaRepository vetJpaRepository;

    public VetPersistenceAdapter(VetJpaRepository vetJpaRepository) {
        this.vetJpaRepository = vetJpaRepository;
    }

    /**
     * Der Versatz stammt vom VetService und ist immer ein Vielfaches der Seitengröße; daraus ergibt sich die
     * Seitennummer für das Repository.
     *
     * @throws IllegalArgumentException wenn der Versatz kein Vielfaches der Größe ist
     */
    @Override
    @Transactional(readOnly = true)
    public List<Vet> findPage(int offset, int limit) {
        if (limit < 1 || offset < 0 || offset % limit != 0) {
            throw new IllegalArgumentException("Versatz und Größe ergeben keine gültige Seite.");
        }
        return vetJpaRepository
                .findAllByOrderByLastNameAscFirstNameAscIdAsc(PageRequest.of(offset / limit, limit))
                .stream()
                .map(VetPersistenceAdapter::toDomain)
                .toList();
    }

    /** Mappt eine Entität samt Fachgebietsnamen (bereits nach Name geordnet, BR-002) auf den Record. */
    private static Vet toDomain(VetEntity entity) {
        List<String> specialties = entity.getSpecialties().stream()
                .map(SpecialtyEntity::getName)
                .toList();
        return new Vet(entity.getId(), entity.getFirstName(), entity.getLastName(), specialties);
    }
}