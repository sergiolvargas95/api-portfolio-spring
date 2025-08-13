package com.portfolio.api.publicapi.controllers;

import com.portfolio.api.publicapi.DTOs.*;
import com.portfolio.api.publicapi.services.interfaces.PublicPortfolioService;
import com.portfolio.api.shared.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public/portfolio")
@CrossOrigin(origins = "*")
public class PublicPortfolioController {
    
    private final PublicPortfolioService publicPortfolioService;
    
    @Autowired
    public PublicPortfolioController(PublicPortfolioService publicPortfolioService) {
        this.publicPortfolioService = publicPortfolioService;
    }
    
    /**
     * Obtiene la información personal pública del portafolio
     * @return ResponseEntity con la información personal
     */
    @GetMapping("/personal-info")
    public ResponseEntity<ApiResponse<PersonalInfoResponseDTO>> getPersonalInfo() {
        try {
            PersonalInfoResponseDTO personalInfo = publicPortfolioService.getPersonalInfo();
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Información personal obtenida exitosamente",
                    personalInfo
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error al obtener la información personal: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Obtiene la información de contacto pública del portafolio
     * @return ResponseEntity con la información de contacto
     */
    @GetMapping("/contact-info")
    public ResponseEntity<ApiResponse<ContactInfoResponseDTO>> getContactInfo() {
        try {
            ContactInfoResponseDTO contactInfo = publicPortfolioService.getContactInfo();
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Información de contacto obtenida exitosamente",
                    contactInfo
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error al obtener la información de contacto: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Obtiene todos los proyectos públicos del portafolio
     * @return ResponseEntity con la lista de proyectos
     */
    @GetMapping("/projects")
    public ResponseEntity<ApiResponse<List<ProjectResponseDTO>>> getAllProjects() {
        try {
            List<ProjectResponseDTO> projects = publicPortfolioService.getAllProjects();
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Proyectos obtenidos exitosamente",
                    projects
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error al obtener los proyectos: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Obtiene todas las tecnologías públicas del portafolio
     * @return ResponseEntity con la lista de tecnologías
     */
    @GetMapping("/technologies")
    public ResponseEntity<ApiResponse<List<TechnologyResponseDTO>>> getAllTechnologies() {
        try {
            List<TechnologyResponseDTO> technologies = publicPortfolioService.getAllTechnologies();
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Tecnologías obtenidas exitosamente",
                    technologies
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error al obtener las tecnologías: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Obtiene toda la información educativa pública del portafolio
     * @return ResponseEntity con la lista de información educativa
     */
    @GetMapping("/education")
    public ResponseEntity<ApiResponse<List<EducationResponseDTO>>> getAllEducation() {
        try {
            List<EducationResponseDTO> education = publicPortfolioService.getAllEducation();
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Información educativa obtenida exitosamente",
                    education
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error al obtener la información educativa: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Obtiene todas las redes sociales públicas del portafolio
     * @return ResponseEntity con la lista de redes sociales
     */
    @GetMapping("/social-networks")
    public ResponseEntity<ApiResponse<List<SocialNetworkResponseDTO>>> getAllSocialNetworks() {
        try {
            List<SocialNetworkResponseDTO> socialNetworks = publicPortfolioService.getAllSocialNetworks();
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Redes sociales obtenidas exitosamente",
                    socialNetworks
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error al obtener las redes sociales: " + e.getMessage(),
                            null
                    ));
        }
    }
}
