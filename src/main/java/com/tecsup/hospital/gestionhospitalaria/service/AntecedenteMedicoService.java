package com.tecsup.hospital.gestionhospitalaria.service;

import com.tecsup.hospital.gestionhospitalaria.model.AntecedenteMedico;
import java.util.List;

public interface AntecedenteMedicoService {
    List<AntecedenteMedico> listarTodos();
    AntecedenteMedico registrar(AntecedenteMedico antecedente);
}
