package com.portfolio.api.admin.services.interfaces;

import com.portfolio.api.admin.DTOs.SocialNetworkRequestDTO;
import com.portfolio.api.admin.DTOs.SocialNetworkResponseDTO;

import java.util.List;

public interface SocialNetworkService {
    
    /**
     * Obtiene todas las redes sociales del usuario
     * @param userId ID del usuario
     * @return Lista de SocialNetworkResponseDTO con las redes sociales
     */
    List<SocialNetworkResponseDTO> getAllSocialNetworks(int userId);
    
    /**
     * Obtiene una red social específica por ID
     * @param userId ID del usuario
     * @param socialNetworkId ID de la red social
     * @return SocialNetworkResponseDTO con la red social
     */
    SocialNetworkResponseDTO getSocialNetworkById(int userId, int socialNetworkId);
    
    /**
     * Crea una nueva red social para el usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos de la red social
     * @return SocialNetworkResponseDTO con la red social creada
     */
    SocialNetworkResponseDTO createSocialNetwork(int userId, SocialNetworkRequestDTO requestDTO);
    
    /**
     * Actualiza una red social existente
     * @param userId ID del usuario
     * @param socialNetworkId ID de la red social
     * @param requestDTO DTO con los datos a actualizar
     * @return SocialNetworkResponseDTO con la red social actualizada
     */
    SocialNetworkResponseDTO updateSocialNetwork(int userId, int socialNetworkId, SocialNetworkRequestDTO requestDTO);
    
    /**
     * Elimina una red social
     * @param userId ID del usuario
     * @param socialNetworkId ID de la red social
     */
    void deleteSocialNetwork(int userId, int socialNetworkId);
    
    /**
     * Busca redes sociales por nombre
     * @param userId ID del usuario
     * @param name Nombre a buscar
     * @return Lista de SocialNetworkResponseDTO con las redes sociales encontradas
     */
    List<SocialNetworkResponseDTO> searchSocialNetworksByName(int userId, String name);
}
