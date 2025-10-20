package com.tecsup.hospital.gestionhospitalaria.service;

import com.tecsup.hospital.gestionhospitalaria.model.HistoriaClinica;
import com.tecsup.hospital.gestionhospitalaria.repository.HistoriaClinicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HistoriaClinicaServiceImpl implements HistoriaClinicaService {

    @Autowired
    private HistoriaClinicaRepository repo;

    @Override
    public List<HistoriaClinica> listar() {
        return repo.findAll();
    }

    @Override
    public HistoriaClinica registrar(HistoriaClinica historia) {
        return repo.save(historia);
    }
}
