package com.tecsup.hospital.gestionhospitalaria.service;

import com.tecsup.hospital.gestionhospitalaria.model.Paciente;
import java.util.List;
import java.util.Optional;

public interface PacienteService {

    List<Paciente> listarTodos();
    Optional<Paciente> buscarPorId(Long id);
    Paciente registrar(Paciente paciente);
    Paciente actualizar(Long id, Paciente paciente);
    void eliminar(Long id);
}
