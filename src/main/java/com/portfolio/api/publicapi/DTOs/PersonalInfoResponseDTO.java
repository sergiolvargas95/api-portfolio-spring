package com.portfolio.api.publicapi.DTOs;

public class PersonalInfoResponseDTO {
    private String fullName;
    private String title;
    private String shortBio;
    private String longBio;
    private String profilePicture;

    public PersonalInfoResponseDTO() {}

    public PersonalInfoResponseDTO(String fullName, String title, String shortBio, String longBio, String profilePicture) {
        this.fullName = fullName;
        this.title = title;
        this.shortBio = shortBio;
        this.longBio = longBio;
        this.profilePicture = profilePicture;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getShortBio() {
        return shortBio;
    }

    public void setShortBio(String shortBio) {
        this.shortBio = shortBio;
    }

    public String getLongBio() {
        return longBio;
    }

    public void setLongBio(String longBio) {
        this.longBio = longBio;
    }

    public String getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }
}
