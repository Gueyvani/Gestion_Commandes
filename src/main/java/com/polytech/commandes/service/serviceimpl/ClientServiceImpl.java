package com.polytech.commandes.service.serviceimpl;

import com.polytech.commandes.dto.request.ClientRequestDto;
import com.polytech.commandes.dto.response.ClientResponseDto;
import com.polytech.commandes.entity.Client;
import com.polytech.commandes.exception.BusinessException;
import com.polytech.commandes.exception.ResourceNotFoundException;
import com.polytech.commandes.repository.ClientRepository;
import com.polytech.commandes.service.ClientService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;

    @Override
    public ClientResponseDto create(ClientRequestDto dto) {

        if (clientRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException(
                    "Un client avec cet email existe déjà"
            );
        }

        Client client = Client.builder()
                .nom(dto.getNom())
                .email(dto.getEmail())
                .build();

        return mapToDto(clientRepository.save(client));
    }

    @Override
    public ClientResponseDto update(Long id,
                                    ClientRequestDto dto) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Client introuvable avec l'id : " + id
                        ));

        client.setNom(dto.getNom());
        client.setEmail(dto.getEmail());

        return mapToDto(clientRepository.save(client));
    }

    @Override
    public ClientResponseDto getById(Long id) {

        return mapToDto(
                clientRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Client introuvable avec l'id : " + id
                                ))
        );
    }

    @Override
    public List<ClientResponseDto> getAll() {

        return clientRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public void delete(Long id) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Client introuvable avec l'id : " + id
                        ));

        clientRepository.delete(client);
    }

    private ClientResponseDto mapToDto(Client client) {

        return ClientResponseDto.builder()
                .id(client.getId())
                .nom(client.getNom())
                .email(client.getEmail())
                .utilisateurId(
                        client.getUtilisateur() != null
                                ? client.getUtilisateur().getId()
                                : null
                )
                .username(
                        client.getUtilisateur() != null
                                ? client.getUtilisateur().getUsername()
                                : null
                )
                .build();
    }
}