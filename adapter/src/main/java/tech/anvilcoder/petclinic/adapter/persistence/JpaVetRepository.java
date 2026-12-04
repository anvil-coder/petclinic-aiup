package tech.anvilcoder.petclinic.adapter.persistence;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Spring-Data-Repository für Tierärzte (VetEntity).
 */
public interface JpaVetRepository extends JpaRepository<VetEntity, Long> {

    /**
     * Liefert alle Tierärzte samt Spezialitäten, sortiert nach Nachname und dann Vorname (aufsteigend).
     * Die Spezialitäten werden per Fetch-Join in derselben Abfrage geladen (vermeidet N+1).
     */
    @Query("select distinct v from VetEntity v left join fetch v.specialties order by v.lastName asc, v.firstName asc")
    List<VetEntity> findAllWithSpecialties();
}