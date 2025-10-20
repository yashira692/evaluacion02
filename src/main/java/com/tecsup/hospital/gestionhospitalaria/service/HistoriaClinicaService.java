package com.tecsup.hospital.gestionhospitalaria.service;

import com.tecsup.hospital.gestionhospitalaria.model.HistoriaClinica;
import java.util.List;

public interface HistoriaClinicaService {
    List<HistoriaClinica> listar();
    HistoriaClinica registrar(HistoriaClinica historia);
}
