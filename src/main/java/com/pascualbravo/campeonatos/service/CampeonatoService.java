package com.pascualbravo.campeonatos.service;

import com.pascualbravo.campeonatos.model.*;
import com.pascualbravo.campeonatos.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CampeonatoService {

    @Autowired
    private CampeonatoRepository campeonatoRepository;

    @Autowired
    private GrupoRepository grupoRepository;

    public List<Campeonato> listarCampeonatos() {
        return campeonatoRepository.findAll();
    }

    public List<Grupo> listarGruposPorCampeonato(Long idCampeonato) {
        return grupoRepository.findByCampeonatoId(idCampeonato);
    }

    public List<PosicionDTO> obtenerTablaPosiciones(Long idGrupo) {
        List<Object[]> filas = grupoRepository.obtenerPosiciones(idGrupo);
        List<PosicionDTO> tabla = new ArrayList<>();
        for (Object[] fila : filas) {
            tabla.add(new PosicionDTO(
                (String) fila[1],
                ((Number) fila[2]).intValue(),
                ((Number) fila[3]).intValue(),
                ((Number) fila[4]).intValue(),
                ((Number) fila[5]).intValue(),
                ((Number) fila[6]).intValue(),
                ((Number) fila[7]).intValue(),
                ((Number) fila[8]).intValue()
            ));
        }
        return tabla;
    }
}