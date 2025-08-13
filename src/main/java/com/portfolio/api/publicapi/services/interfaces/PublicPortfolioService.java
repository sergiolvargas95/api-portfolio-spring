package com.portfolio.api.publicapi.services.interfaces;

import com.portfolio.api.publicapi.DTOs.*;

import java.util.List;

public interface PublicPortfolioService {
    
    /**
     * Obtiene la información personal pública del portafolio
     * @return PersonalInfoResponseDTO con la información personal
     */
    PersonalInfoResponseDTO getPersonalInfo();
    
    /**
     * Obtiene la información de contacto pública del portafolio
     * @return ContactInfoResponseDTO con la información de contacto
     */
    ContactInfoResponseDTO getContactInfo();
    
    /**
     * Obtiene todos los proyectos públicos del portafolio
     * @return Lista de ProjectResponseDTO con los proyectos
     */
    List<ProjectResponseDTO> getAllProjects();
    
    /**
     * Obtiene todas las tecnologías públicas del portafolio
     * @return Lista de TechnologyResponseDTO con las tecnologías
     */
    List<TechnologyResponseDTO> getAllTechnologies();
    
    /**
     * Obtiene toda la información educativa pública del portafolio
     * @return Lista de EducationResponseDTO con la información educativa
     */
    List<EducationResponseDTO> getAllEducation();
    
    /**
     * Obtiene todas las redes sociales públicas del portafolio
     * @return Lista de SocialNetworkResponseDTO con las redes sociales
     */
    List<SocialNetworkResponseDTO> getAllSocialNetworks();
}
