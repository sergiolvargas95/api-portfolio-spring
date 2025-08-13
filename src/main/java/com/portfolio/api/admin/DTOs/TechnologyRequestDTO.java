package com.portfolio.api.admin.DTOs;

public class TechnologyRequestDTO {
    private String name;
    private String logo;

    public TechnologyRequestDTO() {}

    public TechnologyRequestDTO(String name, String logo) {
        this.name = name;
        this.logo = logo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }
}
