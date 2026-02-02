package com.example.Validproject.DTO;
import com.example.Validproject.models.Scenario;
import java.time.LocalDateTime;


//We should only have getters in DTO
public class ScenarioGetDTO {
    private int id;

    private String name;
    private String description;
    private String owner;
    private String module;
    private LocalDateTime created_at;
    private LocalDateTime modified_at;

    public ScenarioGetDTO(Scenario s){
        id=s.getId();
        name=s.getName();
        description=s.getDescription();
        owner=s.getOwner();
        module=s.getModule();
        created_at=s.getCreated_at();
        modified_at=s.getModified_at();
    }
    public String getName(){
        return name;
    }
    public int getId(){return id;}
    public String getDescription(){
        return description;
    }
    public String getOwner(){return owner;}
    public String getModule(){return module;}
    public LocalDateTime getCreated_at(){return created_at;}
    public LocalDateTime getModified_at(){return modified_at;}
}
