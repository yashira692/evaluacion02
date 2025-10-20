package com.tecsup.hospital.gestionhospitalaria.controller;

import com.tecsup.hospital.gestionhospitalaria.model.AntecedenteMedico;
import com.tecsup.hospital.gestionhospitalaria.service.AntecedenteMedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/antecedentes")
@CrossOrigin(origins = "*")
public class AntecedenteMedicoController {

    @Autowired
    private AntecedenteMedicoService service;

    @GetMapping
    public List<AntecedenteMedico> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public AntecedenteMedico registrar(@RequestBody AntecedenteMedico antecedente) {
        return service.registrar(antecedente);
    }
}
