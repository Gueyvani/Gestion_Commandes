package com.polytech.commandes.repository;

import com.polytech.commandes.entity.Commande;
import com.polytech.commandes.enums.CommandeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository responsable des opérations
 * liées aux commandes.
 */
public interface CommandeRepository
        extends JpaRepository<Commande, Long> {

    /**
     * Retourne toutes les commandes d'un client.
     */
    List<Commande> findByClientId(Long clientId);

    /**
     * Retourne les commandes selon leur statut.
     */
    List<Commande> findByStatus(CommandeStatus status);

    /**
     * Recherche les commandes entre deux dates.
     */
    List<Commande> findByDateCommandeBetween(
            LocalDateTime debut,
            LocalDateTime fin
    );

    /**
     * Recherche personnalisée entre deux dates.
     */
    @Query("""
            SELECT c
            FROM Commande c
            WHERE c.dateCommande
            BETWEEN :debut AND :fin
            """)
    List<Commande> rechercherEntreDates(
            @Param("debut") LocalDateTime debut,
            @Param("fin") LocalDateTime fin
    );

    /**
     * Calcule le chiffre d'affaires global.
     * Seules les commandes validées sont prises en compte.
     */
    @Query("""
    SELECT COALESCE(SUM(l.quantite * l.prixUnitaire), 0)
    FROM LigneCommande l
    JOIN l.commande c
    WHERE c.status = :status
""")
    BigDecimal chiffreAffaires(@Param("status") CommandeStatus status);
}