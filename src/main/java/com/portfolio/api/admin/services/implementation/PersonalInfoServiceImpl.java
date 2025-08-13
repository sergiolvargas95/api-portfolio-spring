package com.portfolio.api.admin.services.implementation;

import com.portfolio.api.admin.DTOs.PersonalInfoRequestDTO;
import com.portfolio.api.admin.DTOs.PersonalInfoResponseDTO;
import com.portfolio.api.admin.models.PersonalInfo;
import com.portfolio.api.admin.repositories.PersonalInfoRepository;
import com.portfolio.api.admin.services.interfaces.PersonalInfoService;
import com.portfolio.api.auth.models.User;
import com.portfolio.api.auth.repositories.UserRepository;
import com.portfolio.api.shared.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonalInfoServiceImpl implements PersonalInfoService {
    
    private final PersonalInfoRepository personalInfoRepository;
    private final UserRepository userRepository;
    
    @Autowired
    public PersonalInfoServiceImpl(PersonalInfoRepository personalInfoRepository, UserRepository userRepository) {
        this.personalInfoRepository = personalInfoRepository;
        this.userRepository = userRepository;
    }
    
    @Override
    public PersonalInfoResponseDTO getPersonalInfo(int userId) {
        User user = getUserById(userId);
        PersonalInfo personalInfo = personalInfoRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Información personal no encontrada para el usuario: " + userId));
        
        return convertToResponseDTO(personalInfo);
    }
    
    @Override
    public PersonalInfoResponseDTO updatePersonalInfo(int userId, PersonalInfoRequestDTO requestDTO) {
        User user = getUserById(userId);
        PersonalInfo personalInfo = personalInfoRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Información personal no encontrada para el usuario: " + userId));
        
        updatePersonalInfoFromDTO(personalInfo, requestDTO);
        PersonalInfo savedPersonalInfo = personalInfoRepository.save(personalInfo);
        
        return convertToResponseDTO(savedPersonalInfo);
    }
    
    @Override
    public PersonalInfoResponseDTO createPersonalInfo(int userId, PersonalInfoRequestDTO requestDTO) {
        User user = getUserById(userId);
        
        // Verificar si ya existe información personal para este usuario
        if (personalInfoRepository.findByUser(user).isPresent()) {
            throw new IllegalArgumentException("Ya existe información personal para el usuario: " + userId);
        }
        
        PersonalInfo personalInfo = new PersonalInfo();
        updatePersonalInfoFromDTO(personalInfo, requestDTO);
        personalInfo.setUser(user);
        
        PersonalInfo savedPersonalInfo = personalInfoRepository.save(personalInfo);
        
        return convertToResponseDTO(savedPersonalInfo);
    }
    
    // Métodos privados de conversión y utilidad
    private PersonalInfoResponseDTO convertToResponseDTO(PersonalInfo personalInfo) {
        return new PersonalInfoResponseDTO(
                personalInfo.getFullName(),
                personalInfo.getTitle(),
                personalInfo.getShortBio(),
                personalInfo.getLongBio(),
                personalInfo.getProfilePicture()
        );
    }
    
    private void updatePersonalInfoFromDTO(PersonalInfo personalInfo, PersonalInfoRequestDTO requestDTO) {
        personalInfo.setFullName(requestDTO.getFullName());
        personalInfo.setTitle(requestDTO.getTitle());
        personalInfo.setShortBio(requestDTO.getShortBio());
        personalInfo.setLongBio(requestDTO.getLongBio());
        personalInfo.setProfilePicture(requestDTO.getProfilePicture());
    }
    
    private User getUserById(int userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + userId));
    }
}
