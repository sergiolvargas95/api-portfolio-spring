package com.portfolio.api.admin.services.implementation;

import com.portfolio.api.admin.DTOs.ProjectRequestDTO;
import com.portfolio.api.admin.DTOs.ProjectResponseDTO;
import com.portfolio.api.admin.models.Project;
import com.portfolio.api.admin.models.Technology;
import com.portfolio.api.admin.repositories.ProjectRepository;
import com.portfolio.api.admin.repositories.TechnologyRepository;
import com.portfolio.api.admin.services.interfaces.ProjectService;
import com.portfolio.api.auth.models.User;
import com.portfolio.api.auth.repositories.UserRepository;
import com.portfolio.api.shared.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ProjectServiceImpl implements ProjectService {
    
    private final ProjectRepository projectRepository;
    private final TechnologyRepository technologyRepository;
    private final UserRepository userRepository;
    
    @Autowired
    public ProjectServiceImpl(ProjectRepository projectRepository, TechnologyRepository technologyRepository, UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.technologyRepository = technologyRepository;
        this.userRepository = userRepository;
    }
    
    @Override
    public List<ProjectResponseDTO> getAllProjects(int userId) {
        User user = getUserById(userId);
        List<Project> projects = projectRepository.findByUserIdWithTechnologies(user.getId());
        
        return projects.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public ProjectResponseDTO getProjectById(int userId, int projectId) {
        User user = getUserById(userId);
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado con ID: " + projectId));
        
        // Verificar que el proyecto pertenece al usuario
        if (project.getUser().getId() != user.getId()) {
            throw new ResourceNotFoundException("Proyecto no encontrado con ID: " + projectId);
        }
        
        return convertToResponseDTO(project);
    }
    
    @Override
    public ProjectResponseDTO createProject(int userId, ProjectRequestDTO requestDTO) {
        User user = getUserById(userId);
        
        Project project = new Project();
        updateProjectFromDTO(project, requestDTO);
        project.setUser(user);
        
        // Asignar tecnologías si se proporcionan
        if (requestDTO.getTechnologyIds() != null && !requestDTO.getTechnologyIds().isEmpty()) {
            Set<Technology> technologies = getTechnologiesByIds(userId, requestDTO.getTechnologyIds());
            project.setTechnologies(technologies);
        }
        
        Project savedProject = projectRepository.save(project);
        
        return convertToResponseDTO(savedProject);
    }
    
    @Override
    public ProjectResponseDTO updateProject(int userId, int projectId, ProjectRequestDTO requestDTO) {
        User user = getUserById(userId);
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado con ID: " + projectId));
        
        // Verificar que el proyecto pertenece al usuario
        if (project.getUser().getId() != user.getId()) {
            throw new ResourceNotFoundException("Proyecto no encontrado con ID: " + projectId);
        }
        
        updateProjectFromDTO(project, requestDTO);
        
        // Actualizar tecnologías si se proporcionan
        if (requestDTO.getTechnologyIds() != null) {
            Set<Technology> technologies = getTechnologiesByIds(userId, requestDTO.getTechnologyIds());
            project.setTechnologies(technologies);
        }
        
        Project savedProject = projectRepository.save(project);
        
        return convertToResponseDTO(savedProject);
    }
    
    @Override
    public void deleteProject(int userId, int projectId) {
        User user = getUserById(userId);
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado con ID: " + projectId));
        
        // Verificar que el proyecto pertenece al usuario
        if (project.getUser().getId() != user.getId()) {
            throw new ResourceNotFoundException("Proyecto no encontrado con ID: " + projectId);
        }
        
        projectRepository.delete(project);
    }
    
    // Métodos privados de conversión y utilidad
    private ProjectResponseDTO convertToResponseDTO(Project project) {
        List<String> technologyNames = project.getTechnologies().stream()
                .map(Technology::getName)
                .collect(Collectors.toList());
        
        return new ProjectResponseDTO(
                project.getName(),
                project.getDescription(),
                project.getLink(),
                project.getImage(),
                technologyNames
        );
    }
    
    private void updateProjectFromDTO(Project project, ProjectRequestDTO requestDTO) {
        project.setName(requestDTO.getName());
        project.setDescription(requestDTO.getDescription());
        project.setLink(requestDTO.getLink());
        project.setImage(requestDTO.getImage());
    }
    
    private Set<Technology> getTechnologiesByIds(int userId, List<Integer> technologyIds) {
        Set<Technology> technologies = new HashSet<>();
        
        for (Integer techId : technologyIds) {
            Technology technology = technologyRepository.findById(techId)
                    .orElseThrow(() -> new ResourceNotFoundException("Tecnología no encontrada con ID: " + techId));
            
            // Verificar que la tecnología pertenece al usuario
            if (technology.getUser().getId() != userId) {
                throw new ResourceNotFoundException("Tecnología no encontrada con ID: " + techId);
            }
            
            technologies.add(technology);
        }
        
        return technologies;
    }
    
    private User getUserById(int userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + userId));
    }
}
