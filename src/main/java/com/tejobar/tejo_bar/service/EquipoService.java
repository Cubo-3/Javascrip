package com.tejobar.tejo_bar.service;

import com.tejobar.tejo_bar.model.Equipo;
import com.tejobar.tejo_bar.repository.EquipoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipoService {

    @Autowired
    private EquipoRepository equipoRepository;

    public List<Equipo> findAll() {
        return equipoRepository.findAll();
    }

    public Optional<Equipo> findById(Integer id) {
        return equipoRepository.findById(id);
    }

    public Equipo save(Equipo equipo) {
        return equipoRepository.save(equipo);
    }

    public void deleteById(Integer id) {
        equipoRepository.deleteById(id);
    }

    public List<Equipo> buscarPorNombre(String nombre) {
        return equipoRepository.findByNombreEquipoContainingIgnoreCase(nombre);
    }
}


