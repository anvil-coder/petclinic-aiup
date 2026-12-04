package tech.anvilcoder.petclinic.adapter.persistence;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring-Data-Repository für {@link VetEntity} (UC-002).
 */
public interface VetJpaRepository extends JpaRepository<VetEntity, Long> {

    /**
     * Liefert einen Ausschnitt der Tierärzte, sortiert nach Nachname, dann Vorname (UC-002, Schritt 2). Die Id
     * als letzter Schlüssel macht die Reihenfolge auch bei gleichen Namen deterministisch (GR-003). Der Ausschnitt
     * wird über {@link Pageable} begrenzt, die Liste also nie als Ganzes gelesen (BR-001 / GR-002).
     */
    List<VetEntity> findAllByOrderByLastNameAscFirstNameAscIdAsc(Pageable pageable);
}
