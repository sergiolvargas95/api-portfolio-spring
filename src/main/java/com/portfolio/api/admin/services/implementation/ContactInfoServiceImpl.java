package com.portfolio.api.admin.services.implementation;

import com.portfolio.api.admin.DTOs.ContactInfoRequestDTO;
import com.portfolio.api.admin.DTOs.ContactInfoResponseDTO;
import com.portfolio.api.admin.models.ContactInfo;
import com.portfolio.api.admin.repositories.ContactInfoRepository;
import com.portfolio.api.admin.services.interfaces.ContactInfoService;
import com.portfolio.api.auth.models.User;
import com.portfolio.api.auth.repositories.UserRepository;
import com.portfolio.api.shared.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContactInfoServiceImpl implements ContactInfoService {
    
    private final ContactInfoRepository contactInfoRepository;
    private final UserRepository userRepository;
    
    @Autowired
    public ContactInfoServiceImpl(ContactInfoRepository contactInfoRepository, UserRepository userRepository) {
        this.contactInfoRepository = contactInfoRepository;
        this.userRepository = userRepository;
    }
    
    @Override
    public ContactInfoResponseDTO getContactInfo(int userId) {
        User user = getUserById(userId);
        ContactInfo contactInfo = contactInfoRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Información de contacto no encontrada para el usuario: " + userId));
        
        return convertToResponseDTO(contactInfo);
    }
    
    @Override
    public ContactInfoResponseDTO updateContactInfo(int userId, ContactInfoRequestDTO requestDTO) {
        User user = getUserById(userId);
        ContactInfo contactInfo = contactInfoRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Información de contacto no encontrada para el usuario: " + userId));
        
        updateContactInfoFromDTO(contactInfo, requestDTO);
        ContactInfo savedContactInfo = contactInfoRepository.save(contactInfo);
        
        return convertToResponseDTO(savedContactInfo);
    }
    
    @Override
    public ContactInfoResponseDTO createContactInfo(int userId, ContactInfoRequestDTO requestDTO) {
        User user = getUserById(userId);
        
        // Verificar si ya existe información de contacto para este usuario
        if (contactInfoRepository.findByUser(user).isPresent()) {
            throw new IllegalArgumentException("Ya existe información de contacto para el usuario: " + userId);
        }
        
        ContactInfo contactInfo = new ContactInfo();
        updateContactInfoFromDTO(contactInfo, requestDTO);
        contactInfo.setUser(user);
        
        ContactInfo savedContactInfo = contactInfoRepository.save(contactInfo);
        
        return convertToResponseDTO(savedContactInfo);
    }
    
    // Métodos privados de conversión y utilidad
    private ContactInfoResponseDTO convertToResponseDTO(ContactInfo contactInfo) {
        return new ContactInfoResponseDTO(
                contactInfo.getEmail(),
                contactInfo.getPhone(),
                contactInfo.getLocation()
        );
    }
    
    private void updateContactInfoFromDTO(ContactInfo contactInfo, ContactInfoRequestDTO requestDTO) {
        contactInfo.setEmail(requestDTO.getEmail());
        contactInfo.setPhone(requestDTO.getPhone());
        contactInfo.setLocation(requestDTO.getLocation());
    }
    
    private User getUserById(int userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + userId));
    }
}
