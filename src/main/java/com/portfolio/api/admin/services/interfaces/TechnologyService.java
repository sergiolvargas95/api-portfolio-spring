package com.portfolio.api.admin.services.interfaces;

import com.portfolio.api.admin.DTOs.TechnologyRequestDTO;
import com.portfolio.api.admin.DTOs.TechnologyResponseDTO;

import java.util.List;

public interface TechnologyService {
    
    /**
     * Obtiene todas las tecnologías del usuario
     * @param userId ID del usuario
     * @return Lista de TechnologyResponseDTO con las tecnologías
     */
    List<TechnologyResponseDTO> getAllTechnologies(int userId);
    
    /**
     * Obtiene una tecnología específica por ID
     * @param userId ID del usuario
     * @param technologyId ID de la tecnología
     * @return TechnologyResponseDTO con la tecnología
     */
    TechnologyResponseDTO getTechnologyById(int userId, int technologyId);
    
    /**
     * Crea una nueva tecnología para el usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos de la tecnología
     * @return TechnologyResponseDTO con la tecnología creada
     */
    TechnologyResponseDTO createTechnology(int userId, TechnologyRequestDTO requestDTO);
    
    /**
     * Actualiza una tecnología existente
     * @param userId ID del usuario
     * @param technologyId ID de la tecnología
     * @param requestDTO DTO con los datos a actualizar
     * @return TechnologyResponseDTO con la tecnología actualizada
     */
    TechnologyResponseDTO updateTechnology(int userId, int technologyId, TechnologyRequestDTO requestDTO);
    
    /**
     * Elimina una tecnología
     * @param userId ID del usuario
     * @param technologyId ID de la tecnología
     */
    void deleteTechnology(int userId, int technologyId);
    
    /**
     * Busca tecnologías por nombre
     * @param userId ID del usuario
     * @param name Nombre a buscar
     * @return Lista de TechnologyResponseDTO con las tecnologías encontradas
     */
    List<TechnologyResponseDTO> searchTechnologiesByName(int userId, String name);
}
