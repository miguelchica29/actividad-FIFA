package com.pascualbravo.campeonatos.controller;

import com.pascualbravo.campeonatos.model.*;
import com.pascualbravo.campeonatos.service.CampeonatoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class CampeonatoController {

    @Autowired
    private CampeonatoService service;

    @GetMapping("/campeonatos/listar")
    public List<Campeonato> listarCampeonatos() {
        return service.listarCampeonatos();
    }

    @GetMapping("/campeonatos/grupos/{id}")
    public List<Grupo> listarGrupos(@PathVariable Long id) {
        return service.listarGruposPorCampeonato(id);
    }

    @GetMapping("/grupos/{id}/posiciones")
    public List<PosicionDTO> tablaPosiciones(@PathVariable Long id) {
        return service.obtenerTablaPosiciones(id);
    }
}