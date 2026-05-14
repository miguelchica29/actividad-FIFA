package com.pascualbravo.campeonatos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "campeonato")
public class Campeonato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "campeonato")
    private String nombre;

    @Column(name = "anio")
    private Integer anio;

    @ManyToOne
    @JoinColumn(name = "id_pais")
    private Pais pais;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }

    public Pais getPais() { return pais; }
    public void setPais(Pais pais) { this.pais = pais; }
}