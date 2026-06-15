package com.polytech.commandes.service.serviceimpl;

import com.polytech.commandes.dto.response.TokenResponseDto;
import com.polytech.commandes.entity.Token;
import com.polytech.commandes.exception.ResourceNotFoundException;
import com.polytech.commandes.mapper.TokenMapper;
import com.polytech.commandes.repository.TokenRepository;
import com.polytech.commandes.service.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implémentation du service Token.
 */
@Service
@RequiredArgsConstructor
public class TokenServiceImpl
        implements TokenService {

    private final TokenRepository repository;
    private final TokenMapper mapper;

    @Override
    public TokenResponseDto getById(Long id) {

        Token token = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Token introuvable"));

        return mapper.toDto(token);
    }

    @Override
    public TokenResponseDto getByToken(String tokenValue) {

        Token token = repository.findByToken(tokenValue)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Token introuvable"));

        return mapper.toDto(token);
    }

    @Override
    public List<TokenResponseDto> getAll() {

        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public List<TokenResponseDto> getByUtilisateur(
            Long utilisateurId) {

        return repository.findByUtilisateurId(utilisateurId)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    /**
     * Révoquer un token.
     */
    @Override
    public void revoke(Long id) {

        Token token = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Token introuvable"));

        token.setRevoked(true);

        repository.save(token);
    }

    @Override
    public void delete(Long id) {

        repository.deleteById(id);
    }
}