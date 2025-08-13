package com.portfolio.api.admin.controllers;

import com.portfolio.api.admin.DTOs.ContactInfoRequestDTO;
import com.portfolio.api.admin.DTOs.ContactInfoResponseDTO;
import com.portfolio.api.admin.services.interfaces.ContactInfoService;
import com.portfolio.api.shared.exceptions.ResourceNotFoundException;
import com.portfolio.api.shared.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/contact-info")
@CrossOrigin(origins = "*")
public class ContactInfoController {
    
    private final ContactInfoService contactInfoService;
    
    @Autowired
    public ContactInfoController(ContactInfoService contactInfoService) {
        this.contactInfoService = contactInfoService;
    }
    
    /**
     * Obtiene la información de contacto del usuario
     * @param userId ID del usuario
     * @return ResponseEntity con la información de contacto
     */
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<ContactInfoResponseDTO>> getContactInfo(@PathVariable int userId) {
        try {
            ContactInfoResponseDTO contactInfo = contactInfoService.getContactInfo(userId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Información de contacto obtenida exitosamente",
                    contactInfo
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
                            "Error al obtener la información de contacto: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Crea la información de contacto para un usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos a crear
     * @return ResponseEntity con la información de contacto creada
     */
    @PostMapping("/{userId}")
    public ResponseEntity<ApiResponse<ContactInfoResponseDTO>> createContactInfo(
            @PathVariable int userId,
            @RequestBody ContactInfoRequestDTO requestDTO) {
        try {
            ContactInfoResponseDTO contactInfo = contactInfoService.createContactInfo(userId, requestDTO);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(
                            true,
                            "Información de contacto creada exitosamente",
                            contactInfo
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
                            "Error al crear la información de contacto: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Actualiza la información de contacto del usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos a actualizar
     * @return ResponseEntity con la información de contacto actualizada
     */
    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<ContactInfoResponseDTO>> updateContactInfo(
            @PathVariable int userId,
            @RequestBody ContactInfoRequestDTO requestDTO) {
        try {
            ContactInfoResponseDTO contactInfo = contactInfoService.updateContactInfo(userId, requestDTO);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Información de contacto actualizada exitosamente",
                    contactInfo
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
                            "Error al actualizar la información de contacto: " + e.getMessage(),
                            null
                    ));
        }
    }
}
