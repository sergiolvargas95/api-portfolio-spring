package com.portfolio.api.admin.services.interfaces;

import com.portfolio.api.admin.DTOs.ProjectRequestDTO;
import com.portfolio.api.admin.DTOs.ProjectResponseDTO;

import java.util.List;

public interface ProjectService {
    
    /**
     * Obtiene todos los proyectos del usuario
     * @param userId ID del usuario
     * @return Lista de ProjectResponseDTO con los proyectos
     */
    List<ProjectResponseDTO> getAllProjects(int userId);
    
    /**
     * Obtiene un proyecto específico por ID
     * @param userId ID del usuario
     * @param projectId ID del proyecto
     * @return ProjectResponseDTO con el proyecto
     */
    ProjectResponseDTO getProjectById(int userId, int projectId);
    
    /**
     * Crea un nuevo proyecto para el usuario
     * @param userId ID del usuario
     * @param requestDTO DTO con los datos del proyecto
     * @return ProjectResponseDTO con el proyecto creado
     */
    ProjectResponseDTO createProject(int userId, ProjectRequestDTO requestDTO);
    
    /**
     * Actualiza un proyecto existente
     * @param userId ID del usuario
     * @param projectId ID del proyecto
     * @param requestDTO DTO con los datos a actualizar
     * @return ProjectResponseDTO con el proyecto actualizado
     */
    ProjectResponseDTO updateProject(int userId, int projectId, ProjectRequestDTO requestDTO);
    
    /**
     * Elimina un proyecto
     * @param userId ID del usuario
     * @param projectId ID del proyecto
     */
    void deleteProject(int userId, int projectId);
}
