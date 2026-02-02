package com.example.Validproject.services;

import com.example.Validproject.DTO.ScenarioGetDTO;
import com.example.Validproject.DTO.ScenarioDTO;
import com.example.Validproject.DTO.ScenarioCreateDTO;
import com.example.Validproject.Exceptions.ResourceNotFoundException;
import com.example.Validproject.models.Scenario;
import com.example.Validproject.repositories.ScenarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class ScenarioService {
    private final ScenarioRepository repo;

    public ScenarioService(ScenarioRepository repo){
        this.repo = repo;
    }

    private ScenarioGetDTO mapToGetDTO(Scenario scenario) {
        return new ScenarioGetDTO(scenario);
    }

    public ScenarioGetDTO create(ScenarioCreateDTO dto){
        Scenario scenario = new Scenario(dto.getName(), dto.getDescription(), dto.getOwner(), dto.getModule());
        repo.save(scenario);
        return mapToGetDTO(scenario);
    }

    public ScenarioGetDTO getScenarioFromId(int id){
        return mapToGetDTO(
                repo.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Scenario with ID " + id + " not found"))
        );
    }

    public List<ScenarioGetDTO> getAllScenarios(){
        List<Scenario> response = repo.findAll();
        List<ScenarioGetDTO> mylist = new ArrayList<>();
        for (Scenario s : response) {
            mylist.add(mapToGetDTO(s));
        }
        return mylist;
    }

    public void deleteScenarioById(int id){
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Scenario with ID " + id + " not found");
        }
        repo.deleteById(id);
    }

    public ScenarioGetDTO updateById(int id, ScenarioDTO newobject) {
        Scenario scenario = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scenario with ID " + id + " not found"));

        if (newobject.getOwner()!=null) scenario.setOwner(newobject.getOwner());
        if (newobject.getName()!=null) scenario.setName(newobject.getName());
        if (newobject.getDescription()!=null) scenario.setDescription(newobject.getDescription());
        if (newobject.getModule()!=null) scenario.setModule(newobject.getModule());

        scenario.setModified_at(LocalDateTime.now());
        return mapToGetDTO(repo.save(scenario));
    }
}