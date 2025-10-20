package com.tecsup.hospital.gestionhospitalaria.service;

import com.tecsup.hospital.gestionhospitalaria.model.AntecedenteMedico;
import com.tecsup.hospital.gestionhospitalaria.repository.AntecedenteMedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AntecedenteMedicoServiceImpl implements AntecedenteMedicoService {

    @Autowired
    private AntecedenteMedicoRepository repo;

    @Override
    public List<AntecedenteMedico> listarTodos() {
        return repo.findAll();
    }

    @Override
    public AntecedenteMedico registrar(AntecedenteMedico antecedente) {
        return repo.save(antecedente);
    }
}
