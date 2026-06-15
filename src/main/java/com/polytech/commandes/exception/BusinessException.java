package com.polytech.commandes.exception;

/**
 * Exception liée aux règles métier.
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }
}