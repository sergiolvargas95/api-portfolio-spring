package com.portfolio.api.admin.DTOs;

import java.io.Serializable;

public class PersonalInfoResponseDTO implements Serializable {
    final String firstName;
    final String lastName;
    final String professionalTitle;
    final String shortBio;
    final String longBio;
    final String profilePicture;

    public PersonalInfoResponseDTO(String firstName, String lastName, String professionalTitle, String shortBio, String longBio, String profilePicture) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.professionalTitle = professionalTitle;
        this.shortBio = shortBio;
        this.longBio = longBio;
        this.profilePicture = profilePicture;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getProfessionalTitle() {
        return professionalTitle;
    }

    public String getShortBio() {
        return shortBio;
    }

    public String getLongBio() {
        return longBio;
    }

    public String getProfilePicture() {
        return profilePicture;
    }
}
