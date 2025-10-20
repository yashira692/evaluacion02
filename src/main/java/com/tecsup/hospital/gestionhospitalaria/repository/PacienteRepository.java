package com.tecsup.hospital.gestionhospitalaria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tecsup.hospital.gestionhospitalaria.model.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    boolean existsByDni(String dni);
}
