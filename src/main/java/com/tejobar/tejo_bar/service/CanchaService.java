package com.tejobar.tejo_bar.service;

import com.tejobar.tejo_bar.model.Cancha;
import com.tejobar.tejo_bar.repository.CanchaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CanchaService {

    @Autowired
    private CanchaRepository canchaRepository;

    public List<Cancha> findAll() {
        return canchaRepository.findAll();
    }

    public Optional<Cancha> findById(Integer id) {
        return canchaRepository.findById(id);
    }

    public Cancha save(Cancha cancha) {
        return canchaRepository.save(cancha);
    }

    public void deleteById(Integer id) {
        canchaRepository.deleteById(id);
    }

    public List<Cancha> findDisponibles() {
        return canchaRepository.findByEstadoTrue();
    }

    public List<Cancha> findOcupadas() {
        return canchaRepository.findByEstadoFalse();
    }

    public void cambiarEstado(Integer id) {
        Cancha cancha = canchaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cancha no encontrada"));
        cancha.setEstado(!cancha.getEstado());
        canchaRepository.save(cancha);
    }
}


