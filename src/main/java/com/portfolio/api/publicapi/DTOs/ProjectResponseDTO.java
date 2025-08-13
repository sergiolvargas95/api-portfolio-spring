package com.portfolio.api.publicapi.DTOs;

import java.util.List;

public class ProjectResponseDTO {
    private String name;
    private String description;
    private String link;
    private String image;
    private List<String> technologies;

    public ProjectResponseDTO() {}

    public ProjectResponseDTO(String name, String description, String link, String image, List<String> technologies) {
        this.name = name;
        this.description = description;
        this.link = link;
        this.image = image;
        this.technologies = technologies;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public List<String> getTechnologies() {
        return technologies;
    }

    public void setTechnologies(List<String> technologies) {
        this.technologies = technologies;
    }
}
