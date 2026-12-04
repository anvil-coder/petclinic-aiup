package tech.anvilcoder.petclinic.adapter.web;

import java.util.List;
import tech.anvilcoder.petclinic.application.vets.VetPage;

/** Antwortdarstellung einer Seite von Tierärzten für die Web-Schicht. */
public record VetPageResponse(List<VetResponse> content, int page, int size, long totalElements, boolean hasNext) {

    public static VetPageResponse from(VetPage vetPage) {
        List<VetResponse> content = vetPage.content().stream().map(VetResponse::from).toList();
        return new VetPageResponse(content, vetPage.page(), vetPage.size(), vetPage.totalElements(), vetPage.hasNext());
    }
}