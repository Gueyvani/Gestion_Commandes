package com.polytech.commandes.repository;

import com.polytech.commandes.entity.Produit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repository permettant la gestion des produits.
 */
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    /**
     * Recherche un produit par son nom.
     */
    Optional<Produit> findByNom(String nom);

    /**
     * Vérifie si un produit existe déjà.
     */
    boolean existsByNom(String nom);

    /**
     * Recherche multi-critères avec pagination.
     */
    @Query("""
            SELECT p
            FROM Produit p
            WHERE
            (:minPrix IS NULL OR p.prix >= :minPrix)
            AND
            (:maxPrix IS NULL OR p.prix <= :maxPrix)
            AND
            (:stockMin IS NULL OR p.stock >= :stockMin)
            """)
    Page<Produit> rechercherProduits(
            @Param("minPrix") BigDecimal minPrix,
            @Param("maxPrix") BigDecimal maxPrix,
            @Param("stockMin") Integer stockMin,
            Pageable pageable
    );

    /**
     * Retourne les produits les plus vendus.
     */
    @Query("""
            SELECT p
            FROM Produit p
            JOIN LigneCommande l ON l.produit.id = p.id
            GROUP BY p
            ORDER BY SUM(l.quantite) DESC
            """)
    List<Produit> topProduits(Pageable pageable);
}