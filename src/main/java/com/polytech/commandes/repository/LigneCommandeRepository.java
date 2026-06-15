package com.polytech.commandes.repository;

import com.polytech.commandes.entity.LigneCommande;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LigneCommandeRepository
        extends JpaRepository<LigneCommande, Long> {

    /**
     * Retourne toutes les lignes
     * appartenant à une commande.
     */
    List<LigneCommande> findByCommandeId(Long commandeId);

    /**
     * Retourne toutes les lignes
     * contenant un produit donné.
     */
    List<LigneCommande> findByProduitId(Long produitId);
}