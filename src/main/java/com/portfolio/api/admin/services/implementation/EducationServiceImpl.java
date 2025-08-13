package com.portfolio.api.admin.services.implementation;

import com.portfolio.api.admin.DTOs.EducationRequestDTO;
import com.portfolio.api.admin.DTOs.EducationResponseDTO;
import com.portfolio.api.admin.models.Education;
import com.portfolio.api.admin.repositories.EducationRepository;
import com.portfolio.api.admin.services.interfaces.EducationService;
import com.portfolio.api.auth.models.User;
import com.portfolio.api.auth.repositories.UserRepository;
import com.portfolio.api.shared.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EducationServiceImpl implements EducationService {
    
    private final EducationRepository educationRepository;
    private final UserRepository userRepository;
    
    @Autowired
    public EducationServiceImpl(EducationRepository educationRepository, UserRepository userRepository) {
        this.educationRepository = educationRepository;
        this.userRepository = userRepository;
    }
    
    @Override
    public List<EducationResponseDTO> getAllEducation(int userId) {
        User user = getUserById(userId);
        List<Education> educationList = educationRepository.findByUserIdOrderByStartDateDesc(user.getId());
        
        return educationList.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public EducationResponseDTO getEducationById(int userId, int educationId) {
        User user = getUserById(userId);
        Education education = educationRepository.findById(educationId)
                .orElseThrow(() -> new ResourceNotFoundException("Educación no encontrada con ID: " + educationId));
        
        // Verificar que la educación pertenece al usuario
        if (education.getUser().getId() != user.getId()) {
            throw new ResourceNotFoundException("Educación no encontrada con ID: " + educationId);
        }
        
        return convertToResponseDTO(education);
    }
    
    @Override
    public EducationResponseDTO createEducation(int userId, EducationRequestDTO requestDTO) {
        User user = getUserById(userId);
        
        Education education = new Education();
        updateEducationFromDTO(education, requestDTO);
        education.setUser(user);
        
        Education savedEducation = educationRepository.save(education);
        
        return convertToResponseDTO(savedEducation);
    }
    
    @Override
    public EducationResponseDTO updateEducation(int userId, int educationId, EducationRequestDTO requestDTO) {
        User user = getUserById(userId);
        Education education = educationRepository.findById(educationId)
                .orElseThrow(() -> new ResourceNotFoundException("Educación no encontrada con ID: " + educationId));
        
        // Verificar que la educación pertenece al usuario
        if (education.getUser().getId() != user.getId()) {
            throw new ResourceNotFoundException("Educación no encontrada con ID: " + educationId);
        }
        
        updateEducationFromDTO(education, requestDTO);
        Education savedEducation = educationRepository.save(education);
        
        return convertToResponseDTO(savedEducation);
    }
    
    @Override
    public void deleteEducation(int userId, int educationId) {
        User user = getUserById(userId);
        Education education = educationRepository.findById(educationId)
                .orElseThrow(() -> new ResourceNotFoundException("Educación no encontrada con ID: " + educationId));
        
        // Verificar que la educación pertenece al usuario
        if (education.getUser().getId() != user.getId()) {
            throw new ResourceNotFoundException("Educación no encontrada con ID: " + educationId);
        }
        
        educationRepository.delete(education);
    }
    
    // Métodos privados de conversión y utilidad
    private EducationResponseDTO convertToResponseDTO(Education education) {
        return new EducationResponseDTO(
                education.getInstitution(),
                education.getDegree(),
                education.getStartDate(),
                education.getEndDate(),
                education.getDescription()
        );
    }
    
    private void updateEducationFromDTO(Education education, EducationRequestDTO requestDTO) {
        education.setInstitution(requestDTO.getInstitution());
        education.setDegree(requestDTO.getDegree());
        education.setStartDate(requestDTO.getStartDate());
        education.setEndDate(requestDTO.getEndDate());
        education.setDescription(requestDTO.getDescription());
    }
    
    private User getUserById(int userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + userId));
    }
}
