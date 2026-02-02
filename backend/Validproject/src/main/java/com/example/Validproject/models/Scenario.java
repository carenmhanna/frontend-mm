package com.example.Validproject.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.springframework.context.annotation.Primary;

import java.time.LocalDateTime;

@Entity
@Table(name="scenarios")
public class Scenario {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private int id;

    private String name;
    private String description;
    private String owner;
    private String module;
    private LocalDateTime created_at;
    private LocalDateTime modified_at;

    public Scenario(){
    }
    public Scenario(String name, String description,String owner,String module){
        this.name=name;
        this.owner=owner;
        this.description=description;
        this.module=module;
    }

    @PrePersist
    void generateTime(){
        created_at=LocalDateTime.now();
        modified_at=LocalDateTime.now();
    }

    @PreUpdate
    void UpdateTime(){
        modified_at=LocalDateTime.now();
    }

    public int getId(){return id;}
    public String getName(){
        return name;}
    public LocalDateTime getModified_at(){
        return modified_at;
    }

    public void setModified_at(LocalDateTime modified_at) {
        this.modified_at = modified_at;
    }

    public String getDescription(){
        return description;
    }

    public String getOwner(){return owner;}
    public String getModule(){return module;}
    public LocalDateTime getCreated_at(){return created_at;}

    public void setName(String name) {
        this.name=name;
    }

    public void setDescription(String description){
        this.description=description;
    }
    public void setOwner(String owner){
        this.owner=owner;
    }

    public void setModule(String module){
        this.module=module;
    }
    public void setCreated_at(LocalDateTime createdAt){
        created_at=createdAt;
    }
}
