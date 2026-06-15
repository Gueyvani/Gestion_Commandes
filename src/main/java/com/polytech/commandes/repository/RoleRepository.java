package com.polytech.commandes.repository;

import com.polytech.commandes.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository de gestion des rôles.
 */
public interface RoleRepository
        extends JpaRepository<Role, Long> {

    /**
     * Recherche un rôle par son nom.
     */
    Optional<Role> findByName(String name);

    boolean existsByName(String name);
}