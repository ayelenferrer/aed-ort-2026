package sistemaViajes;

import dominio.Aeropuerto;
import dominio.Pasajero;
import dominio.Vuelo;
import tads.Lista;
import tads.Nodo;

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
        if (cedula == null || cedula.trim().isEmpty() ||
            nombre == null || nombre.trim().isEmpty() ||
            categoria == null) {
            return Retorno.error1();
        }
        if (!cedula.matches("[1-9]\\d{2}\\.\\d{3}-\\d|[1-9]\\.\\d{3}\\.\\d{3}-\\d")) {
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
        if (cedula == null || cedula.trim().isEmpty() ||
            !cedula.matches("[1-9]\\d{2}\\.\\d{3}-\\d|[1-9]\\.\\d{3}\\.\\d{3}-\\d")) {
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
        String resultado = "";
        for (int i = 0; i < pasajeros.getTamano(); i++) {
            if (i > 0) resultado += "|";
            resultado += pasajeros.obtener(i).toString();
        }
        return Retorno.ok(resultado);
    }

    @Override
    public Retorno listarPasajerosDescendente() {
        String resultado = "";
        Nodo<Pasajero> actual = pasajeros.getFin();
        boolean primero = true;
        while (actual != null) {
            if (!primero) resultado += "|";
            resultado += actual.getValor().toString();
            actual = actual.getAnterior();
            primero = false;
        }
        return Retorno.ok(resultado);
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
        if (codigo == null || codigo.isEmpty()) {
            return Retorno.error1();
        }
        for (int i = 0; i < aeropuertos.getTamano(); i++) {
            Aeropuerto a = aeropuertos.obtener(i);
            if (a.getCodigo().equals(codigo)) {
                return Retorno.ok(a.toString(), a.getColaVuelos().tamaño());
            }
        }
        return Retorno.error2();
    }

    @Override
    public Retorno registrarVuelo(String codigoAeropuertoOrigen, String codigoAeropuertoDestino, String codigoDeVuelo, int capacidad, int costoEnDolares) {
        return Retorno.noImplementada();
    }

    @Override
    public Retorno obtenerInformacionDeVuelo(String codigoDeVuelo) {
        return Retorno.noImplementada();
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