package com.portfolio.api.publicapi.DTOs;

import java.time.LocalDateTime;

public class EducationResponseDTO {
    private String institution;
    private String degree;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String description;

    public EducationResponseDTO() {}

    public EducationResponseDTO(String institution, String degree, LocalDateTime startDate, LocalDateTime endDate, String description) {
        this.institution = institution;
        this.degree = degree;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = description;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
