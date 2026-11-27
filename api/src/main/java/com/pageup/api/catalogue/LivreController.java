package com.pageup.api.catalogue;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    private final CatalogueService catalogue;

    public LivreController(CatalogueService catalogue) {
        this.catalogue = catalogue;
    }

    @GetMapping
    public List<LivreResponse> lister(@RequestParam(required = false) String q) {
        return catalogue.lister(q);
    }
}