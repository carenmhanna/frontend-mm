package com.example.Validproject.DTO;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public class ScenarioCreateDTO {
    @NotBlank(message = "name is required")
    private String name;
    @NotBlank(message = "description is required")
    private String description;
    private String module;
    @NotBlank(message = "owner is required")
    @Length(max=200)
    private String owner;
    public String getOwner(){
        return owner;
    }

    public String getDescription() {
        return description;
    }

    public String getModule() {
        return module;
    }

    public String getName() {return name;}
}
