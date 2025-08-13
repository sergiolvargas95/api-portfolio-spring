package com.portfolio.api.admin.controllers;

import com.portfolio.api.admin.DTOs.ProjectRequestDTO;
import com.portfolio.api.admin.DTOs.ProjectResponseDTO;
import com.portfolio.api.admin.services.interfaces.ProjectService;
import com.portfolio.api.shared.exceptions.ResourceNotFoundException;
import com.portfolio.api.shared.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/projects")
@CrossOrigin(origins = "*")
public class ProjectController {
    
    private final ProjectService projectService;
    
    @Autowired
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }
    
    /**
     * Obtiene todos los proyectos del usuario
     * @param userId ID del usuario
     * @return ResponseEntity con la lista de proyectos
     */
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<List<ProjectResponseDTO>>> getAllProjects(@PathVariable int userId) {
        try {
            List<ProjectResponseDTO> projects = projectService.getAllProjects(userId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Proyectos obtenidos exitosamente",
                    projects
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
                            "Error al obtener los proyectos: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Obtiene un proyecto específico por ID
     * @param userId ID del usuario
     * @param projectId ID del proyecto
     * @return ResponseEntity con el proyecto
     */
    @GetMapping("/{userId}/{projectId}")
    public ResponseEntity<ApiResponse<ProjectResponseDTO>> getProjectById(
            @PathVariable int userId,
            @PathVariable int projectId) {
        try {
            ProjectResponseDTO project = projectService.getProjectById(userId, projectId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Proyecto obtenido exitosamente",
                    project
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
                            "Error al obtener el proyecto: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Crea un nuevo proyecto para el usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos del proyecto
     * @return ResponseEntity con el proyecto creado
     */
    @PostMapping("/{userId}")
    public ResponseEntity<ApiResponse<ProjectResponseDTO>> createProject(
            @PathVariable int userId,
            @RequestBody ProjectRequestDTO requestDTO) {
        try {
            ProjectResponseDTO project = projectService.createProject(userId, requestDTO);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(
                            true,
                            "Proyecto creado exitosamente",
                            project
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
                            "Error al crear el proyecto: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Actualiza un proyecto existente
     * @param userId ID del usuario
     * @param projectId ID del proyecto
     * @param requestDTO DTO con los datos a actualizar
     * @return ResponseEntity con el proyecto actualizado
     */
    @PutMapping("/{userId}/{projectId}")
    public ResponseEntity<ApiResponse<ProjectResponseDTO>> updateProject(
            @PathVariable int userId,
            @PathVariable int projectId,
            @RequestBody ProjectRequestDTO requestDTO) {
        try {
            ProjectResponseDTO project = projectService.updateProject(userId, projectId, requestDTO);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Proyecto actualizado exitosamente",
                    project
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
                            "Error al actualizar el proyecto: " + e.getMessage(),
                            null
                    ));
        }
    }
    
    /**
     * Elimina un proyecto
     * @param userId ID del usuario
     * @param projectId ID del proyecto
     * @return ResponseEntity con mensaje de confirmación
     */
    @DeleteMapping("/{userId}/{projectId}")
    public ResponseEntity<ApiResponse<String>> deleteProject(
            @PathVariable int userId,
            @PathVariable int projectId) {
        try {
            projectService.deleteProject(userId, projectId);
            return ResponseEntity.ok(new ApiResponse<>(
                    true,
                    "Proyecto eliminado exitosamente",
                    "Proyecto con ID " + projectId + " ha sido eliminado"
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
                            "Error al eliminar el proyecto: " + e.getMessage(),
                            null
                    ));
        }
    }
}
