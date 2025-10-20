package com.tecsup.hospital.gestionhospitalaria.service;

import com.tecsup.hospital.gestionhospitalaria.model.Paciente;
import com.tecsup.hospital.gestionhospitalaria.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private PacienteRepository repo;

    @Override
    public List<Paciente> listarTodos() {
        return repo.findAll();
    }

    @Override
    public Optional<Paciente> buscarPorId(Long id) {
        return repo.findById(id);
    }

    @Override
    public Paciente registrar(Paciente paciente) {
        return repo.save(paciente);
    }

    @Override
    public Paciente actualizar(Long id, Paciente p) {
        return repo.findById(id).map(x -> {
            x.setNombres(p.getNombres());
            x.setApellidos(p.getApellidos());
            x.setFechaNacimiento(p.getFechaNacimiento());
            x.setSexo(p.getSexo());
            x.setDireccion(p.getDireccion());
            x.setTelefono(p.getTelefono());
            x.setCorreo(p.getCorreo());
            x.setEstado(p.getEstado());
            return repo.save(x);
        }).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
