package com.portfolio.api.admin.services.interfaces;

import com.portfolio.api.admin.DTOs.PersonalInfoRequestDTO;
import com.portfolio.api.admin.DTOs.PersonalInfoResponseDTO;

public interface PersonalInfoService {
    
    /**
     * Obtiene la información personal del usuario
     * @param userId ID del usuario
     * @return PersonalInfoResponseDTO con la información personal
     */
    PersonalInfoResponseDTO getPersonalInfo(int userId);
    
    /**
     * Actualiza la información personal del usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos a actualizar
     * @return PersonalInfoResponseDTO con la información actualizada
     */
    PersonalInfoResponseDTO updatePersonalInfo(int userId, PersonalInfoRequestDTO requestDTO);
    
    /**
     * Crea la información personal para un usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos a crear
     * @return PersonalInfoResponseDTO con la información creada
     */
    PersonalInfoResponseDTO createPersonalInfo(int userId, PersonalInfoRequestDTO requestDTO);
}
