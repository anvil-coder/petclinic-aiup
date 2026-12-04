package tech.anvilcoder.petclinic.application.vet;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tech.anvilcoder.petclinic.domain.vet.Vet;

/**
 * Anwendungsdienst für UC-002 (Tierärzte anzeigen).
 *
 * <p>BR-001 / GR-002 (Lazy Loading): Die Liste wird nie als Ganzes geliefert, sondern seitenweise. Die Regel
 * wird vollständig hier im Backend erzwungen, nicht im Client: Seitengröße und Seitennummer werden geprüft
 * und die Größe nach oben begrenzt, damit sie nicht mit der Datenmenge wächst.
 */
@Service
public class VetService {

    /** Obergrenze der Zeilen pro Abruf; unabhängig von der Gesamtzahl der Tierärzte. */
    static final int MAX_PAGE_SIZE = 100;

    private final VetQueryPort vetQueryPort;

    public VetService(VetQueryPort vetQueryPort) {
        this.vetQueryPort = vetQueryPort;
    }

    /**
     * Liefert eine Seite der Tierärzte samt Fachgebieten.
     *
     * @param page nullbasierte Seitennummer, nicht negativ
     * @param size Anzahl der Tierärzte pro Seite, von 1 bis {@value #MAX_PAGE_SIZE}
     * @throws IllegalArgumentException wenn Seitennummer oder -größe ungültig sind
     */
    @Transactional(readOnly = true)
    public List<Vet> listVets(int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException("Die Seitennummer darf nicht negativ sein.");
        }
        if (size < 1 || size > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException("Die Seitengröße muss zwischen 1 und " + MAX_PAGE_SIZE + " liegen.");
        }
        long offset = (long) page * size;
        if (offset > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Die angeforderte Seite liegt außerhalb des gültigen Bereichs.");
        }
        return vetQueryPort.findPage((int) offset, size);
    }
}
