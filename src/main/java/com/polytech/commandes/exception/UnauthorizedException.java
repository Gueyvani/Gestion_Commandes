package com.polytech.commandes.exception;

/**
 * Exception levée lorsqu'un utilisateur
 * n'est pas autorisé.
 */
public class UnauthorizedException extends RuntimeException {

    public UnauthorizedException(String message) {
        super(message);
    }
}