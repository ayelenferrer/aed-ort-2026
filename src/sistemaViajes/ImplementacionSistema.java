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
        Nodo<Pasajero> aux = pasajeros.getCabeza();
        while (aux != null && aux.getValor().getCedula().compareTo(cedula) <= 0) {
            if (aux.getValor().getCedula().equals(cedula)) {
                return Retorno.error4();
            }
            aux = aux.getSiguiente();
        }
        Pasajero nuevo = new Pasajero(cedula, nombre, edad, categoria);
        pasajeros.agregarOrdenado(nuevo);
        pasajerosPorCategoria[categoria.getIndice()].agregarOrdenado(nuevo);
        return Retorno.ok();
    }

    @Override
    public Retorno buscarPasajero(String cedula) {
        if (cedula == null || cedula.trim().isEmpty() || !cedula.matches("[1-9]\\d{2}\\.\\d{3}-\\d|[1-9]\\.\\d{3}\\.\\d{3}-\\d")) {
            return Retorno.error1();
        }
        Nodo<Pasajero> aux = pasajeros.getCabeza();
        while (aux != null) {
            Pasajero p = aux.getValor();
            if (p.getCedula().equals(cedula)) {
                return Retorno.ok(p.toString());
            }
            aux = aux.getSiguiente();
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
        Nodo<Aeropuerto> aux = aeropuertos.getCabeza();
        while (aux != null) {
            if (aux.getValor().getCodigo().equals(codigo)) {
                return Retorno.error2();
            }
            aux = aux.getSiguiente();
        }
        aeropuertos.agregarFin(new Aeropuerto(codigo, nombre));
        return Retorno.ok();
    }

    @Override
    public Retorno obtenerAeropuerto(String codigo) {
        if (codigo != null && !codigo.isEmpty()) {
            Nodo<Aeropuerto> aux = aeropuertos.getCabeza();
            Aeropuerto aeropuerto = null;
            while (aux != null && aeropuerto == null) {
                if (aux.getValor().getCodigo().equals(codigo)) {
                    aeropuerto = aux.getValor();
                }
                aux = aux.getSiguiente();
            }
            if (aeropuerto != null) {
                return Retorno.ok(codigo + ";" + aeropuerto.getNombre(), aeropuerto.getColaVuelos().tamaño());
            } else {
                return Retorno.error2();
            }
        } else {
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
        Nodo<Aeropuerto> aux = aeropuertos.getCabeza();
        while (aux != null) {
            if (aux.getValor().getCodigo().equals(codigo)) {
                return aux.getValor();
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    public Vuelo buscarVuelo(String codigoVuelo) {
        Nodo<Vuelo> aux = vuelos.getCabeza();
        while (aux != null) {
            if (aux.getValor().getCodigoVuelo().equals(codigoVuelo)) {
                return aux.getValor();
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    @Override
    public Retorno registrarVuelo(String codigoAeropuertoOrigen, String codigoAeropuertoDestino, String codigoDeVuelo, int capacidad, int costoEnDolares) {
        if (!intValido(capacidad) || !intValido(costoEnDolares)) {
            return Retorno.error1();
        }
        if (!stringValido(codigoAeropuertoOrigen) || !stringValido(codigoAeropuertoDestino) || !stringValido(codigoDeVuelo)) {
            return Retorno.error2();
        }
        Aeropuerto origen = buscarAeropuerto(codigoAeropuertoOrigen);
        if (origen == null) {
            return Retorno.error3();
        }
        Aeropuerto destino = buscarAeropuerto(codigoAeropuertoDestino);
        if (destino == null) {
            return Retorno.error4();
        }
        if (buscarVuelo(codigoDeVuelo) != null) {
            return Retorno.error5();
        }
        Vuelo nuevo = new Vuelo(codigoDeVuelo, origen, destino, capacidad, costoEnDolares);
        vuelos.agregarFin(nuevo);
        return Retorno.ok();
    }

    @Override
    public Retorno obtenerInformacionDeVuelo(String codigoDeVuelo) {
        if (codigoDeVuelo != null && !codigoDeVuelo.isEmpty()) {
            Vuelo vuelo = buscarVuelo(codigoDeVuelo);
            if (vuelo != null) {
                return Retorno.ok(vuelo.toString());
            } else {
                return Retorno.error2();
            }
        } else {
            return Retorno.error1();
        }
    }

    @Override
    public Retorno abrirVuelo(String codigoDeVuelo) {
        if (!stringValido(codigoDeVuelo)) {
            return Retorno.error1();
        }
        Vuelo vuelo = buscarVuelo(codigoDeVuelo);
        if (vuelo == null) {
            return Retorno.error2();
        }
        if (vuelo.getEstado() != Estado.PROGRAMADO) {
            return Retorno.error3();
        } else {
            vuelo.setEstado(Estado.ABIERTO);
            return Retorno.ok();
        }
    }

    @Override
    public Retorno cerrarVuelo(String codigoDeVuelo) {
        if (!stringValido(codigoDeVuelo)) {
            return Retorno.error1();
        }
        Vuelo vuelo = buscarVuelo(codigoDeVuelo);
        if (vuelo == null) {
            return Retorno.error2();
        }
        if (vuelo.getEstado() != Estado.ABIERTO) {
            return Retorno.error3();
        } else {
            vuelo.setEstado(Estado.CERRADO);
            vuelo.getOrigen().getColaVuelos().encolar(vuelo);
            String listadoConfirmados = "";
            for (int i = 0; i < vuelo.getConfirmados().getTamano(); i++) {
                if (i > 0) listadoConfirmados += "|";
                listadoConfirmados += vuelo.getConfirmados().obtener(i).toString();
            }
            int sinCheckin = vuelo.getReservas().getTamano() - vuelo.getConfirmados().getTamano();
            return Retorno.ok(listadoConfirmados, sinCheckin);
        }
    }

    // --- Métodos auxiliares para reserva y check-in ---

    public boolean tieneReserva(String cedula, Vuelo vuelo) {
        boolean encontrado = false;
        Nodo<Pasajero> aux = vuelo.getReservas().getCabeza();
        while (aux != null && !encontrado) {
            if (aux.getValor().getCedula().equals(cedula)) {
                encontrado = true;
            }
            aux = aux.getSiguiente();
        }
        return encontrado;
    }

    public boolean hizoCheckin(String cedula, Vuelo vuelo) {
        boolean encontrado = false;
        Nodo<Pasajero> aux = vuelo.getConfirmados().getCabeza();
        while (aux != null && !encontrado) {
            if (aux.getValor().getCedula().equals(cedula)) {
                encontrado = true;
            }
            aux = aux.getSiguiente();
        }
        return encontrado;
    }

    public boolean limiteAlcanzado(Vuelo vuelo) {
        int limiteReservas = (int) Math.ceil(vuelo.getCapacidad() * 1.10);
        return vuelo.getReservas().getTamano() >= limiteReservas;
    }

    public Pasajero obtenerPasajero(String cedula) {
        Pasajero pasajero = null;
        Nodo<Pasajero> aux = pasajeros.getCabeza();
        while (aux != null) {
            if (aux.getValor().getCedula().equals(cedula)) {
                pasajero = aux.getValor();
            }
            aux = aux.getSiguiente();
        }
        return pasajero;
    }

    @Override
    public Retorno realizarReserva(String codigoDeVuelo, String cedula) {
        if (!stringValido(codigoDeVuelo) || !stringValido(cedula)) {
            return Retorno.error1();
        }
        if (!cedula.matches("[1-9]\\d{2}\\.\\d{3}-\\d|[1-9]\\.\\d{3}\\.\\d{3}-\\d")) {
            return Retorno.error2();
        }
        Vuelo vuelo = buscarVuelo(codigoDeVuelo);
        if (vuelo == null) {
            return Retorno.error3();
        }
        Pasajero pasajero = obtenerPasajero(cedula);
        if (pasajero == null) {
            return Retorno.error4();
        }
        if (vuelo.getEstado() != Estado.PROGRAMADO && vuelo.getEstado() != Estado.ABIERTO) {
            return Retorno.error5();
        }
        if (tieneReserva(cedula, vuelo) || hizoCheckin(cedula, vuelo)) {
            return Retorno.error6();
        }
        if (limiteAlcanzado(vuelo)) {
            return Retorno.error7();
        }
        vuelo.getReservas().agregarFin(pasajero);
        return Retorno.ok();
    }

@Override
public Retorno realizarCheckIn(String codigoDeVuelo, String cedula) {
    if (!stringValido(codigoDeVuelo) || !stringValido(cedula)) {
        return Retorno.error1();
    }
    if (!cedula.matches("[1-9]\\d{2}\\.\\d{3}-\\d|[1-9]\\.\\d{3}\\.\\d{3}-\\d")) {
        return Retorno.error2();
    }
    Vuelo vuelo = buscarVuelo(codigoDeVuelo);
    if (vuelo == null) {
        return Retorno.error3();
    }
    Pasajero pasajero = obtenerPasajero(cedula);
    if (pasajero == null) {
        return Retorno.error4();
    }
    if (vuelo.getEstado() != Estado.ABIERTO) {
        return Retorno.error5();
    }
    if (!tieneReserva(cedula, vuelo)) {
        return Retorno.error6();
    }
    if (hizoCheckin(cedula, vuelo)) {
        return Retorno.error7();
    }
    if (vuelo.getConfirmados().getTamano() >= vuelo.getCapacidad()) {
        return Retorno.error8();
    }
    vuelo.getConfirmados().agregarOrdenado(pasajero);
    return Retorno.ok();
}

@Override
public Retorno embarqueYDespegueDeVuelo(String codigoAeropuerto) {
    if (!stringValido(codigoAeropuerto)) {
        return Retorno.error1();
    }
    Aeropuerto aeropuerto = buscarAeropuerto(codigoAeropuerto);
    if (aeropuerto == null) {
        return Retorno.error2();
    }
    if (aeropuerto.getColaVuelos().estaVacia()) {
        return Retorno.error3();
    }
    Vuelo vuelo = aeropuerto.getColaVuelos().desencolar();
    vuelo.setEstado(Estado.FINALIZADO);
    return Retorno.ok(vuelo.getCodigoVuelo(), aeropuerto.getColaVuelos().tamaño());
}

    @Override
    public Retorno consultaDisponibilidad(int[][] matriz, int cantidad, Clase unaClase) {
        if (cantidad <= 0) {
            return Retorno.error1();
        }
        int cantidadOpciones = 0;
        String resultado = "";
        int filas = matriz.length;
        int columnas = matriz[0].length;
        for (int col = 0; col < columnas; col++) {
            for (int fila = 0; fila <= filas - cantidad; fila++) {
                boolean disponible = true;
                for (int i = 0; i < cantidad; i++) {
                    if (matriz[fila + i][col] == 1) {
                        disponible = false;
                    }
                }
                if (disponible) {
                    String opcion = "";
                    for (int i = 0; i < cantidad; i++) {
                        if (i > 0) {
                            opcion += "-";
                        }
                        char letra = (char) ('A' + fila + i);
                        opcion += letra + "" + (col + 1);
                    }
                    if (!resultado.isEmpty()) {
                        resultado += "|";
                    }
                    resultado += opcion;
                    cantidadOpciones++;
                }
            }
        }
        return Retorno.ok(resultado, cantidadOpciones);
    }
}