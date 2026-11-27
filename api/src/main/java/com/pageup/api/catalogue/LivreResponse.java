package com.pageup.api.catalogue;

import java.math.BigDecimal;

public record LivreResponse(
        Long id,
        String titre,
        String auteur,
        BigDecimal prix,
        boolean disponible) {

    static LivreResponse depuis(Livre livre) {
        return new LivreResponse(
                livre.getId(),
                livre.getTitre(),
                livre.getAuteur() != null ? livre.getAuteur().getNom() : null,
                livre.getPrix(),
                livre.getStock() > 0);
    }
}