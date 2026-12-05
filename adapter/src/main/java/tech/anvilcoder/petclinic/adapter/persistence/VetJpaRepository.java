package tech.anvilcoder.petclinic.adapter.persistence;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Spring-Data-Repository für Tierärzte (Tabelle VET).
 */
public interface VetJpaRepository extends JpaRepository<VetEntity, Long> {

    /**
     * Lädt alle Tierärzte samt Fachgebieten. Der Left Join stellt sicher, dass auch Tierärzte
     * ohne Fachgebiet enthalten sind; {@code distinct} lädt jeden Tierarzt genau einmal.
     * Keine Sortierung.
     */
    @Query("select distinct v from VetEntity v left join fetch v.specialties")
    List<VetEntity> findAllWithSpecialties();
}