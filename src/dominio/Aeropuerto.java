package dominio;

import tads.Cola;

public class Aeropuerto implements Comparable<Aeropuerto>{
    private String codigo;
    private String nombre;
    private Cola<Vuelo> colaVuelos;

    public Aeropuerto(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.colaVuelos = new Cola<>();
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public Cola<Vuelo> getColaVuelos() { return colaVuelos; }

    @Override
    public String toString() {
        return codigo + ";" + nombre;
    }

    @Override
    public int compareTo(Aeropuerto otro) {
        return this.codigo.compareTo(otro.codigo);
    }
}