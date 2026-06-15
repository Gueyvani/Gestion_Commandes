package com.polytech.commandes.repository;

import com.polytech.commandes.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository de gestion des clients.
 */
public interface ClientRepository extends JpaRepository<Client, Long> {

    /**
     * Recherche un client par email.
     */
    Optional<Client> findByEmail(String email);

    /**
     * Vérifie si un email existe déjà.
     */
    boolean existsByEmail(String email);
}