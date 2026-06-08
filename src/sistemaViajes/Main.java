package sistemaViajes;

public class Main {

    public static void main(String[] args) {
        ImplementacionSistema o = new ImplementacionSistema();
        o.inicializarSistema();
        Prueba p = new Prueba();
        juegodeprueba1(o, p);
    }

    public static void juegodeprueba1(ImplementacionSistema o, Prueba p) {

        System.out.println("=== 02 - REGISTRAR PASAJERO ===");
        p.ver(o.registrarPasajero("1.345.345-4", "Juan Perez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "Se registra pasajero Juan Perez");
        p.ver(o.registrarPasajero("1.345.345-1", "Ana Gomez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "Se registra pasajero Ana Gomez");
        p.ver(o.registrarPasajero("1.345.345-2", "Pedro Picapiedra", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "Se registra pasajero Pedro Picapiedra");
        p.ver(o.registrarPasajero("1.345.345-3", "Pablo Marmol", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "Se registra pasajero Pablo Marmol");
        p.ver(o.registrarPasajero("1.345.345-5", "Dino Gonzalez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "Se registra pasajero Dino Gonzalez");
        p.ver(o.registrarPasajero("1.345.345-6", "Carlos Gomez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "Se registra pasajero Carlos Gomez");
        p.ver(o.registrarPasajero("1.345.345-7", "Maria Gonzalez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "Se registra pasajero Maria Gonzalez");
        p.ver(o.registrarPasajero("1.345.345-8", "Andres Mondino", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "Se registra pasajero Andres Mondino");
        p.ver(o.registrarPasajero("1.345.345-4", "Juan Perez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_4, "Error - cedula duplicada");
        p.ver(o.registrarPasajero("2.234.567-0", null, 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_1, "Error - parametro null");
        p.ver(o.registrarPasajero("3.345.345-4", "Guille", -23, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_3, "Error - edad negativa");
        p.ver(o.registrarPasajero("1234567", "Pedro Gonzalez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_2, "Error - cedula sin formato");

        System.out.println("\n=== 03 - BUSCAR PASAJERO ===");
        p.ver(o.buscarPasajero("1.345.345-4").getResultado(), Retorno.Resultado.OK, "Pasajero encontrado: " + o.buscarPasajero("1.345.345-4").getValorString());
        p.ver(o.buscarPasajero("1345345-4").getResultado(), Retorno.Resultado.ERROR_1, "Error - cedula sin formato");
        p.ver(o.buscarPasajero("9.999.999-9").getResultado(), Retorno.Resultado.ERROR_2, "Error - pasajero no existe");

        System.out.println("\n=== 04 - LISTAR PASAJEROS ASCENDENTE ===");
        p.ver(o.listarPasajerosAscendente().getResultado(), Retorno.Resultado.OK, "Listado: " + o.listarPasajerosAscendente().getValorString());

        System.out.println("\n=== 05 - LISTAR PASAJEROS DESCENDENTE ===");
        p.ver(o.listarPasajerosDescendente().getResultado(), Retorno.Resultado.OK, "Listado: " + o.listarPasajerosDescendente().getValorString());

        System.out.println("\n=== 06 - LISTAR PASAJEROS POR CATEGORIA ===");
        p.ver(o.listarPasajerosPorCategoria(Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "Platino: " + o.listarPasajerosPorCategoria(Categoria.PLATINO).getValorString());
        p.ver(o.listarPasajerosPorCategoria(Categoria.FRECUENTE).getResultado(), Retorno.Resultado.OK, "Frecuente (vacia): " + o.listarPasajerosPorCategoria(Categoria.FRECUENTE).getValorString());

        System.out.println("\n=== 07 - REGISTRAR AEROPUERTO ===");
        p.ver(o.registrarAeropuerto("001", "MVD").getResultado(), Retorno.Resultado.OK, "Se registra aeropuerto 001 MVD");
        p.ver(o.registrarAeropuerto("002", "MAD").getResultado(), Retorno.Resultado.OK, "Se registra aeropuerto 002 MAD");
        p.ver(o.registrarAeropuerto("002", null).getResultado(), Retorno.Resultado.ERROR_1, "Error - parametro null");
        p.ver(o.registrarAeropuerto("001", "MVD").getResultado(), Retorno.Resultado.ERROR_2, "Error - aeropuerto ya existe");

        System.out.println("\n=== 08 - OBTENER AEROPUERTO ===");
        p.ver(o.obtenerAeropuerto("001").getResultado(), Retorno.Resultado.OK, "Aeropuerto encontrado: " + o.obtenerAeropuerto("001").getValorString());
        p.ver(o.obtenerAeropuerto(null).getResultado(), Retorno.Resultado.ERROR_1, "Error - parametro null");
        p.ver(o.obtenerAeropuerto("999").getResultado(), Retorno.Resultado.ERROR_2, "Error - aeropuerto no existe");

        System.out.println("\n=== 09 - REGISTRAR VUELO ===");
        p.ver(o.registrarVuelo("001", "002", "001", 5, 1000).getResultado(), Retorno.Resultado.OK, "Se registra vuelo 001");
        p.ver(o.registrarVuelo("001", "002", "001", -5, 1000).getResultado(), Retorno.Resultado.ERROR_1, "Error - capacidad negativa");
        p.ver(o.registrarVuelo("001", "002", null, 5, 1000).getResultado(), Retorno.Resultado.ERROR_2, "Error - parametro null");
        p.ver(o.registrarVuelo("999", "002", "002", 5, 1000).getResultado(), Retorno.Resultado.ERROR_3, "Error - origen no existe");
        p.ver(o.registrarVuelo("001", "999", "003", 5, 1000).getResultado(), Retorno.Resultado.ERROR_4, "Error - destino no existe");
        p.ver(o.registrarVuelo("001", "002", "001", 5, 1000).getResultado(), Retorno.Resultado.ERROR_5, "Error - vuelo ya existe");
        p.ver(o.registrarVuelo("001", "002", "010", 5, 1000).getResultado(), Retorno.Resultado.OK, "Se registra vuelo 010");
        p.ver(o.registrarVuelo("001", "002", "011", 5, 1000).getResultado(), Retorno.Resultado.OK, "Se registra vuelo 011");

        System.out.println("\n=== 10 - OBTENER INFORMACION DE VUELO ===");
        p.ver(o.obtenerInformacionDeVuelo("001").getResultado(), Retorno.Resultado.OK, "Vuelo encontrado: " + o.obtenerInformacionDeVuelo("001").getValorString());
        p.ver(o.obtenerInformacionDeVuelo(null).getResultado(), Retorno.Resultado.ERROR_1, "Error - codigo null");
        p.ver(o.obtenerInformacionDeVuelo("999").getResultado(), Retorno.Resultado.ERROR_2, "Error - vuelo no existe");

        System.out.println("\n=== 11 - ABRIR VUELO ===");
        p.ver(o.abrirVuelo("001").getResultado(), Retorno.Resultado.OK, "Se abre vuelo 001");
        p.ver(o.abrirVuelo("010").getResultado(), Retorno.Resultado.OK, "Se abre vuelo 010");
        p.ver(o.abrirVuelo("011").getResultado(), Retorno.Resultado.OK, "Se abre vuelo 011");
        p.ver(o.abrirVuelo(null).getResultado(), Retorno.Resultado.ERROR_1, "Error - codigo null");
        p.ver(o.abrirVuelo("999").getResultado(), Retorno.Resultado.ERROR_2, "Error - vuelo no existe");
        p.ver(o.abrirVuelo("001").getResultado(), Retorno.Resultado.ERROR_3, "Error - vuelo ya no esta programado");

        System.out.println("\n=== 12 - CERRAR VUELO ===");
        p.ver(o.cerrarVuelo("001").getResultado(), Retorno.Resultado.OK, "Se cierra vuelo 001");
        p.ver(o.cerrarVuelo(null).getResultado(), Retorno.Resultado.ERROR_1, "Error - codigo null");
        p.ver(o.cerrarVuelo("999").getResultado(), Retorno.Resultado.ERROR_2, "Error - vuelo no existe");
        p.ver(o.cerrarVuelo("002").getResultado(), Retorno.Resultado.ERROR_3, "Error - vuelo no esta abierto");

        System.out.println("\n=== 13 - REALIZAR RESERVA ===");
        p.ver(o.realizarReserva("010", "1.345.345-4").getResultado(), Retorno.Resultado.OK, "Reserva pasajero Juan Perez en vuelo 010");
        p.ver(o.realizarReserva(null, "1.345.345-4").getResultado(), Retorno.Resultado.ERROR_1, "Error - parametro null");
        p.ver(o.realizarReserva("010", "1345345-4").getResultado(), Retorno.Resultado.ERROR_2, "Error - cedula sin formato");
        p.ver(o.realizarReserva("999", "1.345.345-4").getResultado(), Retorno.Resultado.ERROR_3, "Error - vuelo no existe");
        p.ver(o.realizarReserva("010", "9.999.999-9").getResultado(), Retorno.Resultado.ERROR_4, "Error - pasajero no existe");
        p.ver(o.realizarReserva("011", "1.345.345-4").getResultado(), Retorno.Resultado.ERROR_5, "Error - vuelo no abierto");
        p.ver(o.realizarReserva("010", "1.345.345-4").getResultado(), Retorno.Resultado.ERROR_6, "Error - reserva ya existe");
        p.ver(o.realizarReserva("010", "1.345.345-1").getResultado(), Retorno.Resultado.OK, "Reserva pasajero Ana Gomez");
        p.ver(o.realizarReserva("010", "1.345.345-2").getResultado(), Retorno.Resultado.OK, "Reserva pasajero Pedro Picapiedra");
        p.ver(o.realizarReserva("010", "1.345.345-3").getResultado(), Retorno.Resultado.OK, "Reserva pasajero Pablo Marmol");
        p.ver(o.realizarReserva("010", "1.345.345-5").getResultado(), Retorno.Resultado.OK, "Reserva pasajero Dino Gonzalez");
        p.ver(o.realizarReserva("010", "1.345.345-6").getResultado(), Retorno.Resultado.ERROR_7, "Error - overbooking superado");

        System.out.println("\n=== 14 - REALIZAR CHECK-IN ===");
        p.ver(o.realizarCheckIn("010", "1.345.345-1").getResultado(), Retorno.Resultado.OK, "Check-in Ana Gomez");
        p.ver(o.realizarCheckIn("010", "1.345.345-2").getResultado(), Retorno.Resultado.OK, "Check-in Pedro Picapiedra");
        p.ver(o.realizarCheckIn("010", "1.345.345-3").getResultado(), Retorno.Resultado.OK, "Check-in Pablo Marmol");
        p.ver(o.realizarCheckIn("010", "1.345.345-4").getResultado(), Retorno.Resultado.OK, "Check-in Juan Perez");
        p.ver(o.realizarCheckIn("010", "1.345.345-5").getResultado(), Retorno.Resultado.OK, "Check-in Dino Gonzalez");
        p.ver(o.realizarCheckIn(null, "1.345.345-1").getResultado(), Retorno.Resultado.ERROR_1, "Error - parametro null");
        p.ver(o.realizarCheckIn("001", "1345345-6").getResultado(), Retorno.Resultado.ERROR_2, "Error - cedula sin formato");
        p.ver(o.realizarCheckIn("999", "1.345.345-6").getResultado(), Retorno.Resultado.ERROR_3, "Error - vuelo no existe");
        p.ver(o.realizarCheckIn("001", "9.999.999-9").getResultado(), Retorno.Resultado.ERROR_4, "Error - pasajero no existe");
        p.ver(o.realizarCheckIn("011", "1.345.345-1").getResultado(), Retorno.Resultado.ERROR_5, "Error - vuelo no abierto");
        p.ver(o.realizarCheckIn("010", "1.345.345-8").getResultado(), Retorno.Resultado.ERROR_6, "Error - sin reserva");
        p.ver(o.realizarCheckIn("010", "1.345.345-1").getResultado(), Retorno.Resultado.ERROR_7, "Error - ya tiene check-in");
        p.ver(o.realizarCheckIn("010", "1.345.345-6").getResultado(), Retorno.Resultado.ERROR_8, "Error - capacidad maxima");

        p.imprimirResumen();
    }
}