package sistemaViajes;

import dominio.Aeropuerto;
import dominio.Pasajero;
import dominio.Vuelo;
import tads.Cola;
import tads.Lista;
import tads.Nodo;

public class ImplementacionSistema implements Sistema {

    private Lista<Pasajero> pasajeros;
    private Lista<Pasajero>[] pasajerosPorCategoria;
    private Lista<Aeropuerto> aeropuertos;
    private Lista<Vuelo> vuelos;

/*
 * Obligatorio - Sistema de Viajes
 * Estudiante 1: Ayelén Ferrer - 297055
 * Estudiante 2: Valentina Mazzulla - 351576
 */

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
        //Expresión regular para validar el formato de la cédula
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
        //retorna error2 porque sale del while lo que significa que nunca encontró el pasajero (no retornó)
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
        //Defino variable primero para no mostrar el | en el primero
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
        if (!stringValido(codigo) || !stringValido(nombre)) {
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
        if (!stringValido(codigo)) {
            return Retorno.error1();
        }
        Nodo<Aeropuerto> aux = aeropuertos.getCabeza();
        Aeropuerto aeropuerto = null;
        while (aux != null && aeropuerto == null) {
            if (aux.getValor().getCodigo().equals(codigo)) {
                aeropuerto = aux.getValor();
            }
            aux = aux.getSiguiente();
        }
        if (aeropuerto == null) {
            return Retorno.error2();
        }
        Cola<Vuelo> cola = aeropuerto.getColaVuelos();
        return Retorno.ok(codigo + ";" + aeropuerto.getNombre(), cola.tamaño());
    }

    public boolean stringValido(String string) {
        return string != null && !string.trim().isEmpty();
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
        vuelos.agregarFin(new Vuelo(codigoDeVuelo, origen, destino, capacidad, costoEnDolares));
        return Retorno.ok();
    }

    @Override
    public Retorno obtenerInformacionDeVuelo(String codigoDeVuelo) {
        if (!stringValido(codigoDeVuelo)) {
            return Retorno.error1();
        }
        Vuelo vuelo = buscarVuelo(codigoDeVuelo);
        if (vuelo == null) {
            return Retorno.error2();
        }
        return Retorno.ok(vuelo.toString());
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
        }
        vuelo.setEstado(Estado.ABIERTO);
        return Retorno.ok();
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
        }
        vuelo.setEstado(Estado.CERRADO);
         // Encolo el vuelo en la cola de vuelos del aeropuerto origen
        vuelo.getOrigen().getColaVuelos().encolar(vuelo);
         // Armo el listado de pasajeros que hicieron check-in separados por |
        Lista<Pasajero> confirmados = vuelo.getConfirmados();
        String listadoConfirmados = "";
        for (int i = 0; i < confirmados.getTamano(); i++) {
            if (i > 0) listadoConfirmados += "|";
            listadoConfirmados += confirmados.obtener(i).toString();
        }
        // Calculo cuántos tenían reserva pero no hicieron check-in
        int sinCheckin = vuelo.getReservas().getTamano() - confirmados.getTamano();
        return Retorno.ok(listadoConfirmados, sinCheckin);
    }

    // --- Métodos auxiliares ---

    public boolean tieneReserva(String cedula, Vuelo vuelo) {
        Nodo<Pasajero> aux = vuelo.getReservas().getCabeza();
        while (aux != null) {
            if (aux.getValor().getCedula().equals(cedula)) {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    public boolean hizoCheckin(String cedula, Vuelo vuelo) {
        Nodo<Pasajero> aux = vuelo.getConfirmados().getCabeza();
        while (aux != null) {
            if (aux.getValor().getCedula().equals(cedula)) {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }
  // El overbooking permite 10% más de reservas que la capacidad
    public boolean limiteAlcanzado(Vuelo vuelo) {
        int limiteReservas = (int) Math.ceil(vuelo.getCapacidad() * 1.10);
        return vuelo.getReservas().getTamano() >= limiteReservas;
    }

    public Pasajero obtenerPasajero(String cedula) {
        Nodo<Pasajero> aux = pasajeros.getCabeza();
        while (aux != null) {
            if (aux.getValor().getCedula().equals(cedula)) {
                return aux.getValor();
            }
            aux = aux.getSiguiente();
        }
        return null;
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
        // No puede reservar si se superó el límite de overbooking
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
         // No puede hacer check-in si ya se alcanzó la capacidad real del vuelo
        Lista<Pasajero> confirmados = vuelo.getConfirmados();
        if (confirmados.getTamano() >= vuelo.getCapacidad()) {
            return Retorno.error8();
        }
        confirmados.agregarOrdenado(pasajero);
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
        Cola<Vuelo> colaVuelos = aeropuerto.getColaVuelos();
        if (colaVuelos.estaVacia()) {
            return Retorno.error3();
        }
        Vuelo vuelo = colaVuelos.desencolar();
        vuelo.setEstado(Estado.FINALIZADO);
        return Retorno.ok(vuelo.getCodigoVuelo(), colaVuelos.tamaño());
    }

    @Override
public Retorno consultaDisponibilidad(int[][] matriz, int cantidad, Clase unaClase) {
    if (cantidad <= 0) {
        return Retorno.error1();
    }

    // Definir rango de columnas según la clase
    // PRIMERA: cols 1-3 (índices 0-2) | EJECUTIVA: cols 4-7 (índices 3-6) | TURISTA: cols 8-26 (índices 7+)
    int colInicio, colFin;
    if (unaClase == Clase.PRIMERA) {
        colInicio = 0; colFin = 2;
    } else if (unaClase == Clase.EJECUTIVA) {
        colInicio = 3; colFin = 6;
    } else {
        colInicio = 7; colFin = matriz[0].length - 1;
    }

    // Si la clase pedida empieza más allá de las columnas que tiene esta matriz, no hay nada que buscar
    if (colInicio >= matriz[0].length) {
        return Retorno.ok("", 0);
    }
    // Si colFin supera las columnas reales de la matriz, lo ajusto para no salirme de rango
    colFin = Math.min(colFin, matriz[0].length - 1);

    String resultado = "";
    int cantidadOpciones = 0;
    int filas = matriz.length;

    for (int col = colInicio; col <= colFin; col++) {
        // Recolecto solo las filas disponibles (D=0), ignoro ocupadas (O=1) y no disponibles (N=2)
        int[] disponibles = new int[filas];
        int cantDisp = 0;
        for (int fila = 0; fila < filas; fila++) {
            if (matriz[fila][col] == 0) {
                disponibles[cantDisp++] = fila;
            }
        }
        // Busco grupos de `cantidad` consecutivos en la lista de filas disponibles
        for (int i = 0; i <= cantDisp - cantidad; i++) {
            String opcion = "";
            for (int j = 0; j < cantidad; j++) {
                if (j > 0) opcion += "-";
                // Convierto índice de fila a letra (0=A, 1=B, etc.)
                char letra = (char) ('A' + disponibles[i + j]);
                opcion += letra + "" + (col + 1);
            }
            if (!resultado.isEmpty()) resultado += "|";
            resultado += opcion;
            cantidadOpciones++;
        }
    }
    return Retorno.ok(resultado, cantidadOpciones);
}
}