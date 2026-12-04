package tech.anvilcoder.petclinic.application.vets;

import java.util.List;

import tech.anvilcoder.petclinic.domain.clinic.Vet;

/** Liefert jeden gespeicherten Tierarzt samt Fachgebieten. */
public interface VetRepository {

    /** Liefert jeden gespeicherten Tierarzt samt Fachgebieten. */
    List<Vet> findAll();
}