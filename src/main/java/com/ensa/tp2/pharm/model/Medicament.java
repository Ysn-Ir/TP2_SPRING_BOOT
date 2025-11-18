package com.ensa.tp2.pharm.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "produit")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Medicament {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @Column(length = 2000)
    private String description;

    private Double prix;

    @Column(name = "code_barre")
    private String codeBarre;

    @Column(name = "date_expiration")
    private LocalDate dateExpiration;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categorie_id")
    @JsonIgnoreProperties({"produits", "hibernateLazyInitializer", "handler"})
    private Categorie categorie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fournisseur_id")
    @JsonIgnoreProperties({"produits", "hibernateLazyInitializer", "handler"})
    private Fournisseur fournisseur;

  @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "detail_id")
    @JsonIgnoreProperties({"produits", "hibernateLazyInitializer", "handler"})
    private DetailProduit detailProduit;

    @ManyToMany
    @JoinTable(
      name = "produit_tag",
      joinColumns = @JoinColumn(name = "produit_id"),
      inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    @JsonIgnoreProperties("produits")
    private Set<Tag> tags = new HashSet<>();

}

