package com.portfolio.api.admin.services.interfaces;

import com.portfolio.api.admin.DTOs.ContactInfoRequestDTO;
import com.portfolio.api.admin.DTOs.ContactInfoResponseDTO;

public interface ContactInfoService {
    
    /**
     * Obtiene la información de contacto del usuario
     * @param userId ID del usuario
     * @return ContactInfoResponseDTO con la información de contacto
     */
    ContactInfoResponseDTO getContactInfo(int userId);
    
    /**
     * Actualiza la información de contacto del usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos a actualizar
     * @return ContactInfoResponseDTO con la información actualizada
     */
    ContactInfoResponseDTO updateContactInfo(int userId, ContactInfoRequestDTO requestDTO);
    
    /**
     * Crea la información de contacto para un usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos a crear
     * @return ContactInfoResponseDTO con la información creada
     */
    ContactInfoResponseDTO createContactInfo(int userId, ContactInfoRequestDTO requestDTO);
}
