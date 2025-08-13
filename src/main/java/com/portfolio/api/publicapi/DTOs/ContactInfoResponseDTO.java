package com.portfolio.api.publicapi.DTOs;

public class ContactInfoResponseDTO {
    private String email;
    private String phone;
    private String location;

    public ContactInfoResponseDTO() {}

    public ContactInfoResponseDTO(String email, String phone, String location) {
        this.email = email;
        this.phone = phone;
        this.location = location;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
