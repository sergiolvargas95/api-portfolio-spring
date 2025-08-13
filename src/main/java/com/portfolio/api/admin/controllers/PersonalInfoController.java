package com.portfolio.api.admin.controllers;

import com.portfolio.api.admin.DTOs.PersonalInfoRequestDTO;
import com.portfolio.api.admin.DTOs.PersonalInfoResponseDTO;
import com.portfolio.api.admin.services.interfaces.PersonalInfoService;
import com.portfolio.api.shared.exceptions.ResourceNotFoundException;
import com.portfolio.api.shared.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/personal-info")
@CrossOrigin(origins = "*")
public class PersonalInfoController {
    
    private final PersonalInfoService personalInfoService;
    
    @Autowired
    public PersonalInfoController(PersonalInfoService personalInfoService) {
        this.personalInfoService = personalInfoService;
    }
    
    /**
     * Obtiene la información personal del usuario
     * @param userId ID del usuario
     * @return ResponseEntity con la información personal
     */
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<PersonalInfoResponseDTO>> getPersonalInfo(@PathVariable int userId) {
        try {
            PersonalInfoResponseDTO personalInfo = personalInfoService.getPersonalInfo(userId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Información personal obtenida exitosamente",
                    personalInfo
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
                            "Error al obtener la información personal: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Crea la información personal para un usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos a crear
     * @return ResponseEntity con la información personal creada
     */
    @PostMapping("/{userId}")
    public ResponseEntity<ApiResponse<PersonalInfoResponseDTO>> createPersonalInfo(
            @PathVariable int userId,
            @RequestBody PersonalInfoRequestDTO requestDTO) {
        try {
            PersonalInfoResponseDTO personalInfo = personalInfoService.createPersonalInfo(userId, requestDTO);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(
                            true,
                            "Información personal creada exitosamente",
                            personalInfo
                    ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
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
                            "Error al crear la información personal: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Actualiza la información personal del usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos a actualizar
     * @return ResponseEntity con la información personal actualizada
     */
    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<PersonalInfoResponseDTO>> updatePersonalInfo(
            @PathVariable int userId,
            @RequestBody PersonalInfoRequestDTO requestDTO) {
        try {
            PersonalInfoResponseDTO personalInfo = personalInfoService.updatePersonalInfo(userId, requestDTO);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Información personal actualizada exitosamente",
                    personalInfo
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
                            "Error al actualizar la información personal: " + e.getMessage(),
                            null
                    ));
        }
    }
}
