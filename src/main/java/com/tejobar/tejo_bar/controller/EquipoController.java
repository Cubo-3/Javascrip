package com.tejobar.tejo_bar.controller;

import com.tejobar.tejo_bar.model.Equipo;
import com.tejobar.tejo_bar.service.EquipoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/equipos")
public class EquipoController {

    @Autowired
    private EquipoService equipoService;

    @GetMapping
    public String listarEquipos(Model model) {
        List<Equipo> equipos = equipoService.findAll();
        model.addAttribute("equipos", equipos);
        return "equipos/index";
    }

    @GetMapping("/{id}")
    public String verEquipo(@PathVariable Integer id, Model model) {
        Equipo equipo = equipoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado"));
        model.addAttribute("equipo", equipo);
        return "equipos/show";
    }
}








