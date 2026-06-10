package dominio;

import sistemaViajes.Estado;
import tads.Lista;

public class Vuelo implements Comparable<Vuelo>{
    private String codigoVuelo;
    private Aeropuerto origen;
    private Aeropuerto destino;
    private int capacidad;
    private int costoEnDolares;
    private Estado estado;
    private Lista<Pasajero> reservas;
    private Lista<Pasajero> confirmados;

    public Vuelo(String codigoVuelo, Aeropuerto origen, Aeropuerto destino, int capacidad, int costoEnDolares) {
        this.codigoVuelo = codigoVuelo;
        this.origen = origen;
        this.destino = destino;
        this.capacidad = capacidad;
        this.costoEnDolares = costoEnDolares;
        this.estado = Estado.PROGRAMADO;
        this.reservas = new Lista<>();
        this.confirmados = new Lista<>();
    }

    public String getCodigoVuelo() {
        return codigoVuelo;
    }
    public Aeropuerto getOrigen() {
        return origen;
    }
    public String getCodigoOrigen() {
        return origen.getCodigo();
    }
    public Aeropuerto getDestino() {
        return destino;
    }
    public String getCodigoDestino() {
        return destino.getCodigo();
    }
    public int getCapacidad() {
        return capacidad;
    }
    public int getCostoEnDolares() {
        return costoEnDolares;
    }
    public Estado getEstado() {
        return estado;
    }
    public void setEstado(Estado estado) {
        this.estado = estado;
    }
    public Lista<Pasajero> getReservas() {
        return reservas;
    }
    public Lista<Pasajero> getConfirmados() {
        return confirmados;
    }

    public int getLimiteOverbooking() {
        return (int) Math.ceil(capacidad * 1.1);
    }

    @Override
    public String toString() {
        return origen.getCodigo() + ":" + destino.getCodigo() + ";" +
               codigoVuelo + ";" + capacidad + ";" + costoEnDolares + ";" +
               estado.getTexto() + ";" + reservas.getTamano() + ";" + confirmados.getTamano();
    }

    @Override
    public int compareTo(Vuelo otro) {
        return this.codigoVuelo.compareTo(otro.codigoVuelo);
    }
}