package com.pageup.api.catalogue;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivreRepository extends JpaRepository<Livre, Long> {
    
    @EntityGraph(attributePaths = "auteur")
    List<Livre> findByTitreContainingIgnoreCase(String titre, Sort sort);

    @EntityGraph(attributePaths = "auteur")
    List<Livre> findAllBy(Sort sort);
}
