package com.portfolio.api.admin.controllers;

import com.portfolio.api.admin.DTOs.SocialNetworkRequestDTO;
import com.portfolio.api.admin.DTOs.SocialNetworkResponseDTO;
import com.portfolio.api.admin.services.interfaces.SocialNetworkService;
import com.portfolio.api.shared.exceptions.ResourceNotFoundException;
import com.portfolio.api.shared.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/social-networks")
@CrossOrigin(origins = "*")
public class SocialNetworkController {
    
    private final SocialNetworkService socialNetworkService;
    
    @Autowired
    public SocialNetworkController(SocialNetworkService socialNetworkService) {
        this.socialNetworkService = socialNetworkService;
    }
    
    /**
     * Obtiene todas las redes sociales del usuario
     * @param userId ID del usuario
     * @return ResponseEntity con la lista de redes sociales
     */
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<List<SocialNetworkResponseDTO>>> getAllSocialNetworks(@PathVariable int userId) {
        try {
            List<SocialNetworkResponseDTO> socialNetworks = socialNetworkService.getAllSocialNetworks(userId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Redes sociales obtenidas exitosamente",
                    socialNetworks
            ));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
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
    
    /**
     * Obtiene una red social específica por ID
     * @param userId ID del usuario
     * @param socialNetworkId ID de la red social
     * @return ResponseEntity con la red social
     */
    @GetMapping("/{userId}/{socialNetworkId}")
    public ResponseEntity<ApiResponse<SocialNetworkResponseDTO>> getSocialNetworkById(
            @PathVariable int userId,
            @PathVariable int socialNetworkId) {
        try {
            SocialNetworkResponseDTO socialNetwork = socialNetworkService.getSocialNetworkById(userId, socialNetworkId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Red social obtenida exitosamente",
                    socialNetwork
            ));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error al obtener la red social: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Crea una nueva red social para el usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos de la red social
     * @return ResponseEntity con la red social creada
     */
    @PostMapping("/{userId}")
    public ResponseEntity<ApiResponse<SocialNetworkResponseDTO>> createSocialNetwork(
            @PathVariable int userId,
            @RequestBody SocialNetworkRequestDTO requestDTO) {
        try {
            SocialNetworkResponseDTO socialNetwork = socialNetworkService.createSocialNetwork(userId, requestDTO);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(
                            true,
                            "Red social creada exitosamente",
                            socialNetwork
                    ));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error al crear la red social: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Actualiza una red social existente
     * @param userId ID del usuario
     * @param socialNetworkId ID de la red social
     * @param requestDTO DTO con los datos a actualizar
     * @return ResponseEntity con la red social actualizada
     */
    @PutMapping("/{userId}/{socialNetworkId}")
    public ResponseEntity<ApiResponse<SocialNetworkResponseDTO>> updateSocialNetwork(
            @PathVariable int userId,
            @PathVariable int socialNetworkId,
            @RequestBody SocialNetworkRequestDTO requestDTO) {
        try {
            SocialNetworkResponseDTO socialNetwork = socialNetworkService.updateSocialNetwork(userId, socialNetworkId, requestDTO);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Red social actualizada exitosamente",
                    socialNetwork
            ));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error al actualizar la red social: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Elimina una red social
     * @param userId ID del usuario
     * @param socialNetworkId ID de la red social
     * @return ResponseEntity con mensaje de confirmación
     */
    @DeleteMapping("/{userId}/{socialNetworkId}")
    public ResponseEntity<ApiResponse<String>> deleteSocialNetwork(
            @PathVariable int userId,
            @PathVariable int socialNetworkId) {
        try {
            socialNetworkService.deleteSocialNetwork(userId, socialNetworkId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Red social eliminada exitosamente",
                    "Red social con ID " + socialNetworkId + " ha sido eliminada"
            ));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error al eliminar la red social: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Busca redes sociales por nombre
     * @param userId ID del usuario
     * @param name Nombre a buscar
     * @return ResponseEntity con la lista de redes sociales encontradas
     */
    @GetMapping("/{userId}/search")
    public ResponseEntity<ApiResponse<List<SocialNetworkResponseDTO>>> searchSocialNetworksByName(
            @PathVariable int userId,
            @RequestParam String name) {
        try {
            List<SocialNetworkResponseDTO> socialNetworks = socialNetworkService.searchSocialNetworksByName(userId, name);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Búsqueda completada exitosamente",
                    socialNetworks
            ));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(
                            false,
                            "Error al buscar redes sociales: " + e.getMessage(),
                            null
                    ));
        }
    }
}
