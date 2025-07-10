package com.portfolio.api.admin.services.interfaces;

import com.portfolio.api.admin.DTOs.PersonalInfoRequestDTO;
import com.portfolio.api.admin.DTOs.PersonalInfoResponseDTO;
import com.portfolio.api.admin.models.PersonalInfo;

public interface PersonalInfoService {
    PersonalInfoResponseDTO update(int id, PersonalInfoRequestDTO personalInfo);
    PersonalInfoResponseDTO findById(Integer id);
}
