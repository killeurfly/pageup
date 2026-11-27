package com.pageup.api.catalogue;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CatalogueService {

    private static final Sort PAR_TITRE = Sort.by("titre");

    private final LivreRepository livres;

    public CatalogueService(LivreRepository livres) {
        this.livres = livres;
    }

    public List<LivreResponse> lister(String recherche) {
        List<Livre> resultat = (recherche == null || recherche.isBlank())
                ? livres.findAllBy(PAR_TITRE)
                : livres.findByTitreContainingIgnoreCase(recherche.trim(), PAR_TITRE);
        return resultat.stream().map(LivreResponse::depuis).toList();
    }
}