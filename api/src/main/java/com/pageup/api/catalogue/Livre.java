package com.pageup.api.catalogue;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "livre")
public class Livre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(length = 13, unique = true)
    private String isbn;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal prix;

    @Column(nullable = false)
    private int stock;

    @Column(name = "annee_parution")
    private Integer anneeParution;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auteur_id")
    private Auteur auteur;

    protected Livre() { }

    public Livre(String titre, BigDecimal prix, int stock, Auteur auteur) {
        this.titre = titre;
        this.prix = prix;
        this.stock = stock;
        this.auteur = auteur;
    }

    public Long getId() { return id; }
    public String getTitre() { return titre; }
    public String getIsbn() { return isbn; }
    public BigDecimal getPrix() { return prix; }
    public int getStock() { return stock; }
    public Integer getAnneeParution() { return anneeParution; }
    public Auteur getAuteur() { return auteur; }
}
