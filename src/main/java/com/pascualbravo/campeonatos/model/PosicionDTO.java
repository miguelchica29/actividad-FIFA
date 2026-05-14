package com.pascualbravo.campeonatos.model;

public class PosicionDTO {

    private String pais;
    private int pj;
    private int pg;
    private int pe;
    private int pp;
    private int gf;
    private int gc;
    private int puntos;

    public PosicionDTO(String pais, int pj, int pg, int pe, int pp, int gf, int gc, int puntos) {
        this.pais = pais;
        this.pj = pj;
        this.pg = pg;
        this.pe = pe;
        this.pp = pp;
        this.gf = gf;
        this.gc = gc;
        this.puntos = puntos;
    }

    public String getPais() { return pais; }
    public int getPj() { return pj; }
    public int getPg() { return pg; }
    public int getPe() { return pe; }
    public int getPp() { return pp; }
    public int getGf() { return gf; }
    public int getGc() { return gc; }
    public int getPuntos() { return puntos; }
}