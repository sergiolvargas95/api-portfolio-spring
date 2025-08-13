package com.portfolio.api.admin.services.implementation;

import com.portfolio.api.admin.DTOs.TechnologyRequestDTO;
import com.portfolio.api.admin.DTOs.TechnologyResponseDTO;
import com.portfolio.api.admin.models.Technology;
import com.portfolio.api.admin.repositories.TechnologyRepository;
import com.portfolio.api.admin.services.interfaces.TechnologyService;
import com.portfolio.api.auth.models.User;
import com.portfolio.api.auth.repositories.UserRepository;
import com.portfolio.api.shared.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TechnologyServiceImpl implements TechnologyService {
    
    private final TechnologyRepository technologyRepository;
    private final UserRepository userRepository;
    
    @Autowired
    public TechnologyServiceImpl(TechnologyRepository technologyRepository, UserRepository userRepository) {
        this.technologyRepository = technologyRepository;
        this.userRepository = userRepository;
    }
    
    @Override
    public List<TechnologyResponseDTO> getAllTechnologies(int userId) {
        User user = getUserById(userId);
        List<Technology> technologies = technologyRepository.findByUserId(user.getId());
        
        return technologies.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public TechnologyResponseDTO getTechnologyById(int userId, int technologyId) {
        User user = getUserById(userId);
        Technology technology = technologyRepository.findById(technologyId)
                .orElseThrow(() -> new ResourceNotFoundException("Tecnología no encontrada con ID: " + technologyId));
        
        // Verificar que la tecnología pertenece al usuario
        if (technology.getUser().getId() != user.getId()) {
            throw new ResourceNotFoundException("Tecnología no encontrada con ID: " + technologyId);
        }
        
        return convertToResponseDTO(technology);
    }
    
    @Override
    public TechnologyResponseDTO createTechnology(int userId, TechnologyRequestDTO requestDTO) {
        User user = getUserById(userId);
        
        Technology technology = new Technology();
        updateTechnologyFromDTO(technology, requestDTO);
        technology.setUser(user);
        
        Technology savedTechnology = technologyRepository.save(technology);
        
        return convertToResponseDTO(savedTechnology);
    }
    
    @Override
    public TechnologyResponseDTO updateTechnology(int userId, int technologyId, TechnologyRequestDTO requestDTO) {
        User user = getUserById(userId);
        Technology technology = technologyRepository.findById(technologyId)
                .orElseThrow(() -> new ResourceNotFoundException("Tecnología no encontrada con ID: " + technologyId));
        
        // Verificar que la tecnología pertenece al usuario
        if (technology.getUser().getId() != user.getId()) {
            throw new ResourceNotFoundException("Tecnología no encontrada con ID: " + technologyId);
        }
        
        updateTechnologyFromDTO(technology, requestDTO);
        Technology savedTechnology = technologyRepository.save(technology);
        
        return convertToResponseDTO(savedTechnology);
    }
    
    @Override
    public void deleteTechnology(int userId, int technologyId) {
        User user = getUserById(userId);
        Technology technology = technologyRepository.findById(technologyId)
                .orElseThrow(() -> new ResourceNotFoundException("Tecnología no encontrada con ID: " + technologyId));
        
        // Verificar que la tecnología pertenece al usuario
        if (technology.getUser().getId() != user.getId()) {
            throw new ResourceNotFoundException("Tecnología no encontrada con ID: " + technologyId);
        }
        
        technologyRepository.delete(technology);
    }
    
    @Override
    public List<TechnologyResponseDTO> searchTechnologiesByName(int userId, String name) {
        User user = getUserById(userId);
        List<Technology> technologies = technologyRepository.findByNameContainingIgnoreCase(name);
        
        // Filtrar solo las tecnologías del usuario
        return technologies.stream()
                .filter(tech -> tech.getUser().getId() == user.getId())
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }
    
    // Métodos privados de conversión y utilidad
    private TechnologyResponseDTO convertToResponseDTO(Technology technology) {
        return new TechnologyResponseDTO(
                technology.getName(),
                technology.getLogo()
        );
    }
    
    private void updateTechnologyFromDTO(Technology technology, TechnologyRequestDTO requestDTO) {
        technology.setName(requestDTO.getName());
        technology.setLogo(requestDTO.getLogo());
    }
    
    private User getUserById(int userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + userId));
    }
}
