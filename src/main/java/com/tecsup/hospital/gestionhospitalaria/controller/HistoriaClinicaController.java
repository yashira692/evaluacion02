package com.tecsup.hospital.gestionhospitalaria.controller;

import com.tecsup.hospital.gestionhospitalaria.model.HistoriaClinica;
import com.tecsup.hospital.gestionhospitalaria.repository.HistoriaClinicaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historias")
@CrossOrigin(origins = "*")
public class HistoriaClinicaController {

    private final HistoriaClinicaRepository repository;

    public HistoriaClinicaController(HistoriaClinicaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<HistoriaClinica> listar() {
        return repository.findAll();
    }

    @PostMapping
    public HistoriaClinica registrar(@RequestBody HistoriaClinica historia) {
        return repository.save(historia);
    }
}
