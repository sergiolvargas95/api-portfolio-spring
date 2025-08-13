package com.portfolio.api.publicapi.services.implementation;

import com.portfolio.api.admin.models.*;
import com.portfolio.api.admin.repositories.*;
import com.portfolio.api.auth.models.User;
import com.portfolio.api.auth.repositories.UserRepository;
import com.portfolio.api.publicapi.DTOs.*;
import com.portfolio.api.publicapi.services.interfaces.PublicPortfolioService;
import com.portfolio.api.shared.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PublicPortfolioServiceImpl implements PublicPortfolioService {
    
    private final PersonalInfoRepository personalInfoRepository;
    private final ContactInfoRepository contactInfoRepository;
    private final ProjectRepository projectRepository;
    private final TechnologyRepository technologyRepository;
    private final EducationRepository educationRepository;
    private final SocialNetworkRepository socialNetworkRepository;
    private final UserRepository userRepository;
    
    @Autowired
    public PublicPortfolioServiceImpl(
            PersonalInfoRepository personalInfoRepository,
            ContactInfoRepository contactInfoRepository,
            ProjectRepository projectRepository,
            TechnologyRepository technologyRepository,
            EducationRepository educationRepository,
            SocialNetworkRepository socialNetworkRepository,
            UserRepository userRepository) {
        this.personalInfoRepository = personalInfoRepository;
        this.contactInfoRepository = contactInfoRepository;
        this.projectRepository = projectRepository;
        this.technologyRepository = technologyRepository;
        this.educationRepository = educationRepository;
        this.socialNetworkRepository = socialNetworkRepository;
        this.userRepository = userRepository;
    }
    
    @Override
    public PersonalInfoResponseDTO getPersonalInfo() {
        // Asumimos que hay un usuario principal (ID 1) para el portafolio público
        User user = getUserById(1);
        PersonalInfo personalInfo = personalInfoRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Información personal no encontrada"));
        
        return new PersonalInfoResponseDTO(
                personalInfo.getFullName(),
                personalInfo.getTitle(),
                personalInfo.getShortBio(),
                personalInfo.getLongBio(),
                personalInfo.getProfilePicture()
        );
    }
    
    @Override
    public ContactInfoResponseDTO getContactInfo() {
        User user = getUserById(1);
        ContactInfo contactInfo = contactInfoRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Información de contacto no encontrada"));
        
        return new ContactInfoResponseDTO(
                contactInfo.getEmail(),
                contactInfo.getPhone(),
                contactInfo.getLocation()
        );
    }
    
    @Override
    public List<ProjectResponseDTO> getAllProjects() {
        User user = getUserById(1);
        List<Project> projects = projectRepository.findByUserIdWithTechnologies(user.getId());
        
        return projects.stream()
                .map(this::convertToProjectResponseDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<TechnologyResponseDTO> getAllTechnologies() {
        User user = getUserById(1);
        List<Technology> technologies = technologyRepository.findByUserId(user.getId());
        
        return technologies.stream()
                .map(this::convertToTechnologyResponseDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<EducationResponseDTO> getAllEducation() {
        User user = getUserById(1);
        List<Education> educationList = educationRepository.findByUserIdOrderByStartDateDesc(user.getId());
        
        return educationList.stream()
                .map(this::convertToEducationResponseDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<SocialNetworkResponseDTO> getAllSocialNetworks() {
        User user = getUserById(1);
        List<SocialNetwork> socialNetworks = socialNetworkRepository.findByUserId(user.getId());
        
        return socialNetworks.stream()
                .map(this::convertToSocialNetworkResponseDTO)
                .collect(Collectors.toList());
    }
    
    // Métodos privados de conversión
    private ProjectResponseDTO convertToProjectResponseDTO(Project project) {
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
    
    private TechnologyResponseDTO convertToTechnologyResponseDTO(Technology technology) {
        return new TechnologyResponseDTO(
                technology.getName(),
                technology.getLogo()
        );
    }
    
    private EducationResponseDTO convertToEducationResponseDTO(Education education) {
        return new EducationResponseDTO(
                education.getInstitution(),
                education.getDegree(),
                education.getStartDate(),
                education.getEndDate(),
                education.getDescription()
        );
    }
    
    private SocialNetworkResponseDTO convertToSocialNetworkResponseDTO(SocialNetwork socialNetwork) {
        return new SocialNetworkResponseDTO(
                socialNetwork.getName(),
                socialNetwork.getUrl(),
                socialNetwork.getIcon()
        );
    }
    
    private User getUserById(int userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + userId));
    }
}
