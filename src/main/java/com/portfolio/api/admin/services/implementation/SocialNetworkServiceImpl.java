package com.portfolio.api.admin.services.implementation;

import com.portfolio.api.admin.DTOs.SocialNetworkRequestDTO;
import com.portfolio.api.admin.DTOs.SocialNetworkResponseDTO;
import com.portfolio.api.admin.models.SocialNetwork;
import com.portfolio.api.admin.repositories.SocialNetworkRepository;
import com.portfolio.api.admin.services.interfaces.SocialNetworkService;
import com.portfolio.api.auth.models.User;
import com.portfolio.api.auth.repositories.UserRepository;
import com.portfolio.api.shared.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SocialNetworkServiceImpl implements SocialNetworkService {
    
    private final SocialNetworkRepository socialNetworkRepository;
    private final UserRepository userRepository;
    
    @Autowired
    public SocialNetworkServiceImpl(SocialNetworkRepository socialNetworkRepository, UserRepository userRepository) {
        this.socialNetworkRepository = socialNetworkRepository;
        this.userRepository = userRepository;
    }
    
    @Override
    public List<SocialNetworkResponseDTO> getAllSocialNetworks(int userId) {
        User user = getUserById(userId);
        List<SocialNetwork> socialNetworks = socialNetworkRepository.findByUserId(user.getId());
        
        return socialNetworks.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public SocialNetworkResponseDTO getSocialNetworkById(int userId, int socialNetworkId) {
        User user = getUserById(userId);
        SocialNetwork socialNetwork = socialNetworkRepository.findById(socialNetworkId)
                .orElseThrow(() -> new ResourceNotFoundException("Red social no encontrada con ID: " + socialNetworkId));
        
        // Verificar que la red social pertenece al usuario
        if (socialNetwork.getUser().getId() != user.getId()) {
            throw new ResourceNotFoundException("Red social no encontrada con ID: " + socialNetworkId);
        }
        
        return convertToResponseDTO(socialNetwork);
    }
    
    @Override
    public SocialNetworkResponseDTO createSocialNetwork(int userId, SocialNetworkRequestDTO requestDTO) {
        User user = getUserById(userId);
        
        SocialNetwork socialNetwork = new SocialNetwork();
        updateSocialNetworkFromDTO(socialNetwork, requestDTO);
        socialNetwork.setUser(user);
        
        SocialNetwork savedSocialNetwork = socialNetworkRepository.save(socialNetwork);
        
        return convertToResponseDTO(savedSocialNetwork);
    }
    
    @Override
    public SocialNetworkResponseDTO updateSocialNetwork(int userId, int socialNetworkId, SocialNetworkRequestDTO requestDTO) {
        User user = getUserById(userId);
        SocialNetwork socialNetwork = socialNetworkRepository.findById(socialNetworkId)
                .orElseThrow(() -> new ResourceNotFoundException("Red social no encontrada con ID: " + socialNetworkId));
        
        // Verificar que la red social pertenece al usuario
        if (socialNetwork.getUser().getId() != user.getId()) {
            throw new ResourceNotFoundException("Red social no encontrada con ID: " + socialNetworkId);
        }
        
        updateSocialNetworkFromDTO(socialNetwork, requestDTO);
        SocialNetwork savedSocialNetwork = socialNetworkRepository.save(socialNetwork);
        
        return convertToResponseDTO(savedSocialNetwork);
    }
    
    @Override
    public void deleteSocialNetwork(int userId, int socialNetworkId) {
        User user = getUserById(userId);
        SocialNetwork socialNetwork = socialNetworkRepository.findById(socialNetworkId)
                .orElseThrow(() -> new ResourceNotFoundException("Red social no encontrada con ID: " + socialNetworkId));
        
        // Verificar que la red social pertenece al usuario
        if (socialNetwork.getUser().getId() != user.getId()) {
            throw new ResourceNotFoundException("Red social no encontrada con ID: " + socialNetworkId);
        }
        
        socialNetworkRepository.delete(socialNetwork);
    }
    
    @Override
    public List<SocialNetworkResponseDTO> searchSocialNetworksByName(int userId, String name) {
        User user = getUserById(userId);
        List<SocialNetwork> socialNetworks = socialNetworkRepository.findByNameContainingIgnoreCase(name);
        
        // Filtrar solo las redes sociales del usuario
        return socialNetworks.stream()
                .filter(social -> social.getUser().getId() == user.getId())
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }
    
    // Métodos privados de conversión y utilidad
    private SocialNetworkResponseDTO convertToResponseDTO(SocialNetwork socialNetwork) {
        return new SocialNetworkResponseDTO(
                socialNetwork.getName(),
                socialNetwork.getUrl(),
                socialNetwork.getIcon()
        );
    }
    
    private void updateSocialNetworkFromDTO(SocialNetwork socialNetwork, SocialNetworkRequestDTO requestDTO) {
        socialNetwork.setName(requestDTO.getName());
        socialNetwork.setUrl(requestDTO.getUrl());
        socialNetwork.setIcon(requestDTO.getIcon());
    }
    
    private User getUserById(int userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + userId));
    }
}
