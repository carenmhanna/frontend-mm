package com.example.Validproject.controllers;

import com.example.Validproject.DTO.ScenarioGetDTO;
import com.example.Validproject.DTO.ScenarioCreateDTO;
import com.example.Validproject.DTO.ScenarioDTO;
import com.example.Validproject.services.ScenarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/scenarios")
public class ScenarioController {
    private final ScenarioService service;

    public ScenarioController(ScenarioService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ScenarioGetDTO> createScenario(@Valid @RequestBody ScenarioCreateDTO object){
        ScenarioGetDTO scenario = service.create(object);
        URI location = URI.create("/scenarios/" + scenario.getId());
        return ResponseEntity.created(location).body(scenario);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScenarioGetDTO> getScenarioByID(@PathVariable int id){
        return ResponseEntity.ok(service.getScenarioFromId(id));
    }

    @GetMapping
    public ResponseEntity<List<ScenarioGetDTO>> getAllScenarios(){
        return ResponseEntity.ok(service.getAllScenarios());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteScenarioById(@PathVariable int id){
        service.deleteScenarioById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ScenarioGetDTO> updateById(@PathVariable int id, @Valid @RequestBody ScenarioDTO newobj){
        return ResponseEntity.ok(service.updateById(id, newobj));
    }
}