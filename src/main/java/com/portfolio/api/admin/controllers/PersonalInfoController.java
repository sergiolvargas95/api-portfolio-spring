package com.portfolio.api.admin.controllers;

import com.portfolio.api.admin.DTOs.PersonalInfoRequestDTO;
import com.portfolio.api.admin.DTOs.PersonalInfoResponseDTO;
import com.portfolio.api.admin.models.PersonalInfo;
import com.portfolio.api.admin.services.implementation.PersonalInfoServiceImpl;
import com.portfolio.api.shared.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/personalinfo")
public class PersonalInfoController {
    @Autowired
    private PersonalInfoServiceImpl personalInfoServiceImpl;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PersonalInfoResponseDTO>> findPersonalInfoById(@PathVariable("id") int id) {
        try {
            PersonalInfoResponseDTO personalInfoDTO = personalInfoServiceImpl.findById(id);

            if(personalInfoDTO != null) {
                return ResponseEntity.ok(new ApiResponse<>(
                        true,
                        "Personal Information found",
                        false,
                        personalInfoDTO
                ));
            } else {
                return new ResponseEntity<>(new ApiResponse<>(
                        false,
                        "\"Doesn't exist information withe ID\" + id",
                        true,
                        null
                ), HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PersonalInfoResponseDTO>> updatePersonalInfo(@PathVariable("id") int id, @RequestBody PersonalInfoRequestDTO personalInfoRequestDTO) {
        PersonalInfoResponseDTO personalInfoExisiting = personalInfoServiceImpl.findById(id);

        if(personalInfoExisiting == null) {
            return ResponseEntity.notFound().build();
        }

        PersonalInfoResponseDTO personalInfoUpdated = personalInfoServiceImpl.update(id, personalInfoRequestDTO);
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Personal Information Updated Succesfully",
                false,
                personalInfoUpdated
        ));
    }
}
