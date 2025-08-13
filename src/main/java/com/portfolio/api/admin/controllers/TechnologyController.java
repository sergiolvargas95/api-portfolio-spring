package com.portfolio.api.admin.controllers;

import com.portfolio.api.admin.DTOs.TechnologyRequestDTO;
import com.portfolio.api.admin.DTOs.TechnologyResponseDTO;
import com.portfolio.api.admin.services.interfaces.TechnologyService;
import com.portfolio.api.shared.exceptions.ResourceNotFoundException;
import com.portfolio.api.shared.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/technologies")
@CrossOrigin(origins = "*")
public class TechnologyController {
    
    private final TechnologyService technologyService;
    
    @Autowired
    public TechnologyController(TechnologyService technologyService) {
        this.technologyService = technologyService;
    }
    
    /**
     * Obtiene todas las tecnologías del usuario
     * @param userId ID del usuario
     * @return ResponseEntity con la lista de tecnologías
     */
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<List<TechnologyResponseDTO>>> getAllTechnologies(@PathVariable int userId) {
        try {
            List<TechnologyResponseDTO> technologies = technologyService.getAllTechnologies(userId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Tecnologías obtenidas exitosamente",
                    technologies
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
                            "Error al obtener las tecnologías: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Obtiene una tecnología específica por ID
     * @param userId ID del usuario
     * @param technologyId ID de la tecnología
     * @return ResponseEntity con la tecnología
     */
    @GetMapping("/{userId}/{technologyId}")
    public ResponseEntity<ApiResponse<TechnologyResponseDTO>> getTechnologyById(
            @PathVariable int userId,
            @PathVariable int technologyId) {
        try {
            TechnologyResponseDTO technology = technologyService.getTechnologyById(userId, technologyId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Tecnología obtenida exitosamente",
                    technology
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
                            "Error al obtener la tecnología: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Crea una nueva tecnología para el usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos de la tecnología
     * @return ResponseEntity con la tecnología creada
     */
    @PostMapping("/{userId}")
    public ResponseEntity<ApiResponse<TechnologyResponseDTO>> createTechnology(
            @PathVariable int userId,
            @RequestBody TechnologyRequestDTO requestDTO) {
        try {
            TechnologyResponseDTO technology = technologyService.createTechnology(userId, requestDTO);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(
                            true,
                            "Tecnología creada exitosamente",
                            technology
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
                            "Error al crear la tecnología: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Actualiza una tecnología existente
     * @param userId ID del usuario
     * @param technologyId ID de la tecnología
     * @param requestDTO DTO con los datos a actualizar
     * @return ResponseEntity con la tecnología actualizada
     */
    @PutMapping("/{userId}/{technologyId}")
    public ResponseEntity<ApiResponse<TechnologyResponseDTO>> updateTechnology(
            @PathVariable int userId,
            @PathVariable int technologyId,
            @RequestBody TechnologyRequestDTO requestDTO) {
        try {
            TechnologyResponseDTO technology = technologyService.updateTechnology(userId, technologyId, requestDTO);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Tecnología actualizada exitosamente",
                    technology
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
                            "Error al actualizar la tecnología: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Elimina una tecnología
     * @param userId ID del usuario
     * @param technologyId ID de la tecnología
     * @return ResponseEntity con mensaje de confirmación
     */
    @DeleteMapping("/{userId}/{technologyId}")
    public ResponseEntity<ApiResponse<String>> deleteTechnology(
            @PathVariable int userId,
            @PathVariable int technologyId) {
        try {
            technologyService.deleteTechnology(userId, technologyId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Tecnología eliminada exitosamente",
                    "Tecnología con ID " + technologyId + " ha sido eliminada"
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
                            "Error al eliminar la tecnología: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Busca tecnologías por nombre
     * @param userId ID del usuario
     * @param name Nombre a buscar
     * @return ResponseEntity con la lista de tecnologías encontradas
     */
    @GetMapping("/{userId}/search")
    public ResponseEntity<ApiResponse<List<TechnologyResponseDTO>>> searchTechnologiesByName(
            @PathVariable int userId,
            @RequestParam String name) {
        try {
            List<TechnologyResponseDTO> technologies = technologyService.searchTechnologiesByName(userId, name);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Búsqueda completada exitosamente",
                    technologies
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
                            "Error al buscar tecnologías: " + e.getMessage(),
                            null
                    ));
        }
    }
}
