package sistemaViajes;

import dominio.Aeropuerto;
import dominio.Pasajero;
import dominio.Vuelo;
import tads.Lista;

public class ImplementacionSistema implements Sistema {

    private Lista<Pasajero> pasajeros;
    private Lista<Pasajero>[] pasajerosPorCategoria;
    private Lista<Aeropuerto> aeropuertos;
    private Lista<Vuelo> vuelos;

    @Override
    public Retorno inicializarSistema() {
        pasajeros = new Lista<>();
        pasajerosPorCategoria = new Lista[4];
        for (int i = 0; i < 4; i++) {
            pasajerosPorCategoria[i] = new Lista<>();
        }
        aeropuertos = new Lista<>();
        vuelos = new Lista<>();
        return Retorno.ok();
    }

    @Override
    public Retorno registrarPasajero(String cedula, String nombre, int edad, Categoria categoria) {
        if (cedula == null || cedula.isEmpty() ||
            nombre == null || nombre.isEmpty() ||
            categoria == null) {
            return Retorno.error1();
        }
        if (!cedula.matches("\\d{3}\\.\\d{3}-\\d|\\d\\.\\d{3}\\.\\d{3}-\\d")) {
            return Retorno.error2();
        }
        if (edad < 0) {
            return Retorno.error3();
        }
        for (int i = 0; i < pasajeros.getTamano(); i++) {
            if (pasajeros.obtener(i).getCedula().equals(cedula)) {
                return Retorno.error4();
            }
        }
        Pasajero nuevo = new Pasajero(cedula, nombre, edad, categoria);
        pasajeros.agregarOrdenado(nuevo);
        pasajerosPorCategoria[categoria.getIndice()].agregarOrdenado(nuevo);
        return Retorno.ok();
    }

    @Override
    public Retorno buscarPasajero(String cedula) {
        if (cedula == null || cedula.isEmpty() ||
            !cedula.matches("\\d{3}\\.\\d{3}-\\d|\\d\\.\\d{3}\\.\\d{3}-\\d")) {
            return Retorno.error1();
        }
        for (int i = 0; i < pasajeros.getTamano(); i++) {
            Pasajero p = pasajeros.obtener(i);
            if (p.getCedula().equals(cedula)) {
                return Retorno.ok(p.toString());
            }
        }
        return Retorno.error2();
    }

    @Override
    public Retorno listarPasajerosAscendente() {
        pasajeros.Mostrar();
        return Retorno.ok();
    }

    @Override
    public Retorno listarPasajerosDescendente() {
        pasajeros.Mostrardes();
        return Retorno.ok();
    }

    @Override
    public Retorno listarPasajerosPorCategoria(Categoria unaCategoria) {
        String resultado = "";
        Lista<Pasajero> lista = pasajerosPorCategoria[unaCategoria.getIndice()];
        for (int i = 0; i < lista.getTamano(); i++) {
            Pasajero p = lista.obtener(i);
            if (i > 0) resultado += "|";
            resultado += p.toString();
        }
        return Retorno.ok(resultado);
    }

@Override
public Retorno registrarAeropuerto(String codigo, String nombre) {
    if (codigo == null || codigo.isEmpty() ||
        nombre == null || nombre.isEmpty()) {
        return Retorno.error1();
    }
    for (int i = 0; i < aeropuertos.getTamano(); i++) {
        if (aeropuertos.obtener(i).getCodigo().equals(codigo)) {
            return Retorno.error2();
        }
    }
    aeropuertos.agregarFin(new Aeropuerto(codigo, nombre));
    return Retorno.ok();
}

    @Override
    public Retorno obtenerAeropuerto(String codigo) {
        if (codigo != null){
            int numero = Integer.parseInt(codigo);
             Aeropuerto aeropuerto = aeropuertos.obtener(numero);

            return Retorno.ok("Aeropuerto de codigo" + numero + ";" + aeropuerto.getNombre());
        }
        else{
            return Retorno.error1();
        }
    }


    public boolean stringValido(String string) {
        return string != null && !string.isEmpty();
    }

    public boolean intValido(int numero) {
        return numero > 0;
    }

    public Aeropuerto buscarAeropuerto(String codigo) {
        int numero = Integer.parseInt(codigo);
        return aeropuertos.obtener(numero);
    }

    public boolean existeVuelo(String codigoVuelo) {
        int numero = Integer.parseInt(codigoVuelo);
        return vuelos.obtener(numero) != null;
    }

    @Override
    public Retorno registrarVuelo(String codigoAeropuertoOrigen, String codigoAeropuertoDestino, String codigoDeVuelo, int capacidad, int costoEnDolares) {
        if (!existeVuelo(codigoDeVuelo)) {
            if (stringValido(codigoAeropuertoOrigen) && stringValido(codigoAeropuertoDestino) && stringValido(codigoDeVuelo)) {
                if (intValido(costoEnDolares) && intValido(capacidad)) {
                    Aeropuerto origen = buscarAeropuerto(codigoAeropuertoOrigen);
                    Aeropuerto destino = buscarAeropuerto(codigoAeropuertoDestino);
                    if (origen != null) {
                        if (destino != null) {
                            Vuelo nuevo = new Vuelo(codigoDeVuelo, origen, destino, capacidad, costoEnDolares);
                            vuelos.agregarFin(nuevo);
                            return Retorno.ok();
                        } else {
                            return Retorno.error4();
                        }
                    } else {
                        return Retorno.error3();
                    }
                } else {
                    return Retorno.error1();
                }
            } else {
                return Retorno.error2();
            }
        }else {
            return Retorno.error5();
        }
    }

    @Override
    public Retorno obtenerInformacionDeVuelo(String codigoDeVuelo) {
        if (codigoDeVuelo != null){
            int numero = Integer.parseInt(codigoDeVuelo);
            Vuelo vuelo = vuelos.obtener(numero);

            return Retorno.ok(vuelo.getCodigoOrigen() + ";" + vuelo.getCodigoDestino() + ";" + vuelo.getCodigoVuelo() + ";" + vuelo.getCapacidad() + ";" + vuelo.getCostoEnDolares() + ";" + vuelo.getEstado() + ";" + vuelo.getReservas().getTamano() + ";" + vuelo.getConfirmados().getTamano());
        }
        else{
            return Retorno.error1();
        }
    }

    @Override
    public Retorno abrirVuelo(String codigoDeVuelo) {
        return Retorno.noImplementada();
    }

    @Override
    public Retorno cerrarVuelo(String codigoDeVuelo) {
        return Retorno.noImplementada();
    }

    @Override
    public Retorno realizarReserva(String codigoDeVuelo, String cedula) {
        return Retorno.noImplementada();
    }

    @Override
    public Retorno realizarCheckIn(String codigoDeVuelo, String cedula) {
        return Retorno.noImplementada();
    }

    @Override
    public Retorno embarqueYDespegueDeVuelo(String codigoAeropuerto) {
        return Retorno.noImplementada();
    }

    @Override
    public Retorno consultaDisponibilidad(int[][] matriz, int cantidad, Clase unaClase) {
        return Retorno.noImplementada();
    }
}