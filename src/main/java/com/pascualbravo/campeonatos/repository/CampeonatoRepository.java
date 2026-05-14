package com.pascualbravo.campeonatos.repository;

import com.pascualbravo.campeonatos.model.Campeonato;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampeonatoRepository extends JpaRepository<Campeonato, Long> {

}