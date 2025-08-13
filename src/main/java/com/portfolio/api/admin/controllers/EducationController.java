package com.portfolio.api.admin.controllers;

import com.portfolio.api.admin.DTOs.EducationRequestDTO;
import com.portfolio.api.admin.DTOs.EducationResponseDTO;
import com.portfolio.api.admin.services.interfaces.EducationService;
import com.portfolio.api.shared.exceptions.ResourceNotFoundException;
import com.portfolio.api.shared.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/education")
@CrossOrigin(origins = "*")
public class EducationController {
    
    private final EducationService educationService;
    
    @Autowired
    public EducationController(EducationService educationService) {
        this.educationService = educationService;
    }
    
    /**
     * Obtiene toda la información educativa del usuario
     * @param userId ID del usuario
     * @return ResponseEntity con la lista de información educativa
     */
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<List<EducationResponseDTO>>> getAllEducation(@PathVariable int userId) {
        try {
            List<EducationResponseDTO> education = educationService.getAllEducation(userId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Información educativa obtenida exitosamente",
                    education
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
                            "Error al obtener la información educativa: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Obtiene una entrada educativa específica por ID
     * @param userId ID del usuario
     * @param educationId ID de la entrada educativa
     * @return ResponseEntity con la información educativa
     */
    @GetMapping("/{userId}/{educationId}")
    public ResponseEntity<ApiResponse<EducationResponseDTO>> getEducationById(
            @PathVariable int userId,
            @PathVariable int educationId) {
        try {
            EducationResponseDTO education = educationService.getEducationById(userId, educationId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Información educativa obtenida exitosamente",
                    education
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
                            "Error al obtener la información educativa: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Crea una nueva entrada educativa para el usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos de la educación
     * @return ResponseEntity con la educación creada
     */
    @PostMapping("/{userId}")
    public ResponseEntity<ApiResponse<EducationResponseDTO>> createEducation(
            @PathVariable int userId,
            @RequestBody EducationRequestDTO requestDTO) {
        try {
            EducationResponseDTO education = educationService.createEducation(userId, requestDTO);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(
                            true,
                            "Información educativa creada exitosamente",
                            education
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
                            "Error al crear la información educativa: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Actualiza una entrada educativa existente
     * @param userId ID del usuario
     * @param educationId ID de la entrada educativa
     * @param requestDTO DTO con los datos a actualizar
     * @return ResponseEntity con la educación actualizada
     */
    @PutMapping("/{userId}/{educationId}")
    public ResponseEntity<ApiResponse<EducationResponseDTO>> updateEducation(
            @PathVariable int userId,
            @PathVariable int educationId,
            @RequestBody EducationRequestDTO requestDTO) {
        try {
            EducationResponseDTO education = educationService.updateEducation(userId, educationId, requestDTO);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Información educativa actualizada exitosamente",
                    education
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
                            "Error al actualizar la información educativa: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Elimina una entrada educativa
     * @param userId ID del usuario
     * @param educationId ID de la entrada educativa
     * @return ResponseEntity con mensaje de confirmación
     */
    @DeleteMapping("/{userId}/{educationId}")
    public ResponseEntity<ApiResponse<String>> deleteEducation(
            @PathVariable int userId,
            @PathVariable int educationId) {
        try {
            educationService.deleteEducation(userId, educationId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Información educativa eliminada exitosamente",
                    "Educación con ID " + educationId + " ha sido eliminada"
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
                            "Error al eliminar la información educativa: " + e.getMessage(),
                            null
                    ));
        }
    }
}
