package com.portfolio.api.admin.DTOs;

import java.util.List;

public class ProjectRequestDTO {
    private String name;
    private String description;
    private String link;
    private String image;
    private List<Integer> technologyIds;

    public ProjectRequestDTO() {}

    public ProjectRequestDTO(String name, String description, String link, String image, List<Integer> technologyIds) {
        this.name = name;
        this.description = description;
        this.link = link;
        this.image = image;
        this.technologyIds = technologyIds;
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

    public List<Integer> getTechnologyIds() {
        return technologyIds;
    }

    public void setTechnologyIds(List<Integer> technologyIds) {
        this.technologyIds = technologyIds;
    }
}
