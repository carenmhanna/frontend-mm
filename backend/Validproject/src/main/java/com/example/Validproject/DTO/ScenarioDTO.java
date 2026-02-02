package com.example.Validproject.DTO;

public class ScenarioDTO {
    private String name;
    private String description;
    private String owner;
    private String module;

    public String getOwner(){
        return owner;
    }

    public String getDescription() {
        return description;
    }

    public String getModule() {
        return module;
    }

    public String getName() {
        return name;
    }
}
