package tech.anvilcoder.petclinic.adapter.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

/** Spring-Data-Repository für Tierärzte (Tabelle vet). */
public interface VetJpaRepository extends JpaRepository<VetEntity, Integer> {
}