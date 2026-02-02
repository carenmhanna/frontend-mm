package com.example.Validproject.repositories;


import com.example.Validproject.models.Scenario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScenarioRepository extends JpaRepository<Scenario, Integer> {
    //I can add more if I want to
}
