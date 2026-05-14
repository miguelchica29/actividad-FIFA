package com.pascualbravo.campeonatos.repository;

import com.pascualbravo.campeonatos.model.Grupo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface GrupoRepository extends JpaRepository<Grupo, Long> {

    List<Grupo> findByCampeonatoId(Long idCampeonato);

    @Query(value = "SELECT * FROM fn_tabla_posiciones(CAST(:idGrupo AS INTEGER))", nativeQuery = true)
    List<Object[]> obtenerPosiciones(@Param("idGrupo") Long idGrupo);
}