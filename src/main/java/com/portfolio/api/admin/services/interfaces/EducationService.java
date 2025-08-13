package com.portfolio.api.admin.services.interfaces;

import com.portfolio.api.admin.DTOs.EducationRequestDTO;
import com.portfolio.api.admin.DTOs.EducationResponseDTO;

import java.util.List;

public interface EducationService {
    
    /**
     * Obtiene toda la información educativa del usuario
     * @param userId ID del usuario
     * @return Lista de EducationResponseDTO con la información educativa
     */
    List<EducationResponseDTO> getAllEducation(int userId);
    
    /**
     * Obtiene una entrada educativa específica por ID
     * @param userId ID del usuario
     * @param educationId ID de la entrada educativa
     * @return EducationResponseDTO con la información educativa
     */
    EducationResponseDTO getEducationById(int userId, int educationId);
    
    /**
     * Crea una nueva entrada educativa para el usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos de la educación
     * @return EducationResponseDTO con la educación creada
     */
    EducationResponseDTO createEducation(int userId, EducationRequestDTO requestDTO);
    
    /**
     * Actualiza una entrada educativa existente
     * @param userId ID del usuario
     * @param educationId ID de la entrada educativa
     * @param requestDTO DTO con los datos a actualizar
     * @return EducationResponseDTO con la educación actualizada
     */
    EducationResponseDTO updateEducation(int userId, int educationId, EducationRequestDTO requestDTO);
    
    /**
     * Elimina una entrada educativa
     * @param userId ID del usuario
     * @param educationId ID de la entrada educativa
     */
    void deleteEducation(int userId, int educationId);
}
