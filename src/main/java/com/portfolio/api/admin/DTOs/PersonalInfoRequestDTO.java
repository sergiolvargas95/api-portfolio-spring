package com.portfolio.api.admin.DTOs;

import java.io.Serializable;

public class PersonalInfoRequestDTO implements Serializable {
    private  Integer id;
    private  String firstName;
    private  String lastName;
    private  String professionalTitle;
    private  String shortBio;
    private  String longBio;
    private  String profilePicture;

    public PersonalInfoRequestDTO() {
    }

    public PersonalInfoRequestDTO(int id, String firstName, String lastName, String professionalTitle, String shortBio, String longBio, String profilePicture) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.professionalTitle = professionalTitle;
        this.shortBio = shortBio;
        this.longBio = longBio;
        this.profilePicture = profilePicture;
    }

    public int getId() {
        return id;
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
