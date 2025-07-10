package com.portfolio.api.admin.services.implementation;

import com.portfolio.api.admin.DTOs.PersonalInfoRequestDTO;
import com.portfolio.api.admin.DTOs.PersonalInfoResponseDTO;
import com.portfolio.api.admin.models.PersonalInfo;
import com.portfolio.api.admin.repositories.PersonalInfoRepository;
import com.portfolio.api.admin.services.interfaces.PersonalInfoService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PersonalInfoServiceImpl implements PersonalInfoService {

    @Autowired
    private PersonalInfoRepository personalInfoRepo;

    @Override
    public PersonalInfoResponseDTO update(int id, PersonalInfoRequestDTO dto) {
        PersonalInfo entity = new PersonalInfo();
        entity.setId(id);
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setProfessionalTitle(dto.getProfessionalTitle());
        entity.setShortBio(dto.getShortBio());
        entity.setLongBio(dto.getLongBio());
        entity.setProfilePicture(dto.getProfilePicture());

        PersonalInfo personalInfoUpdated = personalInfoRepo.save(entity);

         return new PersonalInfoResponseDTO(
                personalInfoUpdated.getFirstName(),
                personalInfoUpdated.getLastName(),
                personalInfoUpdated.getProfessionalTitle(),
                personalInfoUpdated.getShortBio(),
                personalInfoUpdated.getLongBio(),
                personalInfoUpdated.getProfilePicture()
        );
    }

    @Override
    public PersonalInfoResponseDTO findById(Integer id) {
        final Optional<PersonalInfo> personalInfoOptional = personalInfoRepo.findById(id);

        if(personalInfoOptional.isEmpty()) {
            throw new EntityNotFoundException("Information not Found.");
        }

        final PersonalInfo personalInfoDB = personalInfoOptional.get();

        return new PersonalInfoResponseDTO(
                personalInfoDB.getFirstName(),
                personalInfoDB.getLastName(),
                personalInfoDB.getProfessionalTitle(),
                personalInfoDB.getShortBio(),
                personalInfoDB.getLongBio(),
                personalInfoDB.getProfilePicture()
        );
    }
}
