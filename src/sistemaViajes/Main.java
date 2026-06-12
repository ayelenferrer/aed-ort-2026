package sistemaViajes;

public class Main {

    public static void main(String[] args) {
        ImplementacionSistema o = new ImplementacionSistema();
        o.inicializarSistema();
        Prueba p = new Prueba();
        juegodeprueba3(o, p);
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
        p.ver(o.registrarVuelo("001", "002", "010", 4, 1000).getResultado(), Retorno.Resultado.OK, "Se registra vuelo 010");
        p.ver(o.registrarVuelo("001", "002", "011", 5, 1000).getResultado(), Retorno.Resultado.OK, "Se registra vuelo 011");

        System.out.println("\n=== 10 - OBTENER INFORMACION DE VUELO ===");
        p.ver(o.obtenerInformacionDeVuelo("001").getResultado(), Retorno.Resultado.OK, "Vuelo encontrado: " + o.obtenerInformacionDeVuelo("001").getValorString());
        p.ver(o.obtenerInformacionDeVuelo(null).getResultado(), Retorno.Resultado.ERROR_1, "Error - codigo null");
        p.ver(o.obtenerInformacionDeVuelo("999").getResultado(), Retorno.Resultado.ERROR_2, "Error - vuelo no existe");
        p.ver(o.obtenerInformacionDeVuelo("010").getResultado(), Retorno.Resultado.OK, "Vuelo encontrado: " + o.obtenerInformacionDeVuelo("010").getValorString());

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
        p.ver(o.cerrarVuelo("002").getResultado(), Retorno.Resultado.ERROR_2, "Error - vuelo no existe");

        System.out.println("\n=== 13 - REALIZAR RESERVA ===");
        p.ver(o.realizarReserva("010", "1.345.345-4").getResultado(), Retorno.Resultado.OK, "Reserva pasajero Juan Perez en vuelo 010");
        p.ver(o.realizarReserva(null, "1.345.345-4").getResultado(), Retorno.Resultado.ERROR_1, "Error - parametro null");
        p.ver(o.realizarReserva("010", "1345345-4").getResultado(), Retorno.Resultado.ERROR_2, "Error - cedula sin formato");
        p.ver(o.realizarReserva("999", "1.345.345-4").getResultado(), Retorno.Resultado.ERROR_3, "Error - vuelo no existe");
        p.ver(o.realizarReserva("010", "9.999.999-9").getResultado(), Retorno.Resultado.ERROR_4, "Error - pasajero no existe");
        p.ver(o.realizarReserva("001", "1.345.345-4").getResultado(), Retorno.Resultado.ERROR_5, "Error - vuelo no abierto ni programado");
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

    // ============================================================
    // JUEGO DE PRUEBA DEL PROFESOR
    // ============================================================
    public static void juegodeprueba3(ImplementacionSistema o, Prueba p) {

        System.out.println("\n=== 02 - REGISTRAR PASAJERO ===");
        p.ver(o.registrarPasajero("1.345.345-4", "Juan Perez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "2. Se registro pasajero Juan Perez");
        p.ver(o.registrarPasajero("1.345.345-1", "Ana Gomez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "2. Se registro pasajero Ana Gomez");
        p.ver(o.registrarPasajero("1.345.345-2", "Pedro Picapiedra", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "2. Se registro pasajero Pedro Picapiedra");
        p.ver(o.registrarPasajero("1.345.345-3", "Pablo Marmol", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "2. Se registro pasajero Pablo Marmol");
        p.ver(o.registrarPasajero("1.345.345-5", "Dino Gonzalez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "2. Se registro pasajero Dino Gonzalez");
        p.ver(o.registrarPasajero("1.345.345-6", "Carlos Gomez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "2. Se registro pasajero Carlos Gomez");
        p.ver(o.registrarPasajero("1.345.345-7", "Maria Gonzalez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "2. Se registro pasajero Maria Gonzalez");
        p.ver(o.registrarPasajero("1.345.345-8", "Andres Mondino", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "2. Se registro pasajero Andres Mondino");
        p.ver(o.registrarPasajero("4.123.456-7", "Bebe Gomez", 0, Categoria.ESTANDAR).getResultado(), Retorno.Resultado.OK, "2. Se registro pasajero Bebe Gomez con edad 0");
        p.ver(o.registrarPasajero("1.345.345-4", "Juan Perez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_4, "2. Ya existe pasajero Juan Perez");
        p.ver(o.registrarPasajero("2.234.567-0", null, 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_1, "2. Error: Nombre nulo");
        p.ver(o.registrarPasajero("2.234.567-0", "", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_1, "2. Error: Nombre vacio");
        p.ver(o.registrarPasajero("2.234.567-0", "   ", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_1, "2. Error: Nombre con solo espacios");
        p.ver(o.registrarPasajero("2.234.567-0", "Luis", 20, null).getResultado(), Retorno.Resultado.ERROR_1, "2. Error: Categoria nula");
        p.ver(o.registrarPasajero("3.345.345-4", "Guille", -1, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_3, "2. Edad incorrecta (-1)");
        p.ver(o.registrarPasajero("3.345.345-4", "Guille", -23, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_3, "2. Edad incorrecta (-23)");
        p.ver(o.registrarPasajero("1234567", "Pedro Gonzalez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_2, "2. Cedula sin puntos ni guion");
        p.ver(o.registrarPasajero("1.345345-4", "Pedro Gonzalez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_2, "2. Cedula falta un punto");
        p.ver(o.registrarPasajero("1.345.3454", "Pedro Gonzalez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_2, "2. Cedula falta el guion");
        p.ver(o.registrarPasajero("1.345.345-A", "Pedro Gonzalez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_2, "2. Cedula con digito verificador letra");
        p.ver(o.registrarPasajero(null, "Pedro Gonzalez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_1, "2. Cedula nula");
        p.ver(o.registrarPasajero("", "Pedro Gonzalez", 20, Categoria.PLATINO).getResultado(), Retorno.Resultado.ERROR_1, "2. Cedula vacia");

        System.out.println("\n=== 03 - BUSCAR PASAJERO ===");
        p.ver(o.buscarPasajero("1.345.345-4").getResultado(), Retorno.Resultado.OK, "3. Pasajero valido " + o.buscarPasajero("1.345.345-4").getValorString());
        p.ver(o.buscarPasajero("4.123.456-7").getResultado(), Retorno.Resultado.OK, "3. Pasajero de edad limite encontrado");
        p.ver(o.buscarPasajero("1345345-4").getResultado(), Retorno.Resultado.ERROR_1, "3. Cedula sin formato valido");
        p.ver(o.buscarPasajero(null).getResultado(), Retorno.Resultado.ERROR_1, "3. Cedula nula");
        p.ver(o.buscarPasajero("").getResultado(), Retorno.Resultado.ERROR_1, "3. Cedula vacia");
        p.ver(o.buscarPasajero("9.999.999-9").getResultado(), Retorno.Resultado.ERROR_2, "3. Pasajero no registrado");

        System.out.println("\n=== 04 - LISTAR PASAJEROS ASCENDENTE ===");
        p.ver(o.listarPasajerosAscendente().getResultado(), Retorno.Resultado.OK, "4. Listado ascendente: " + o.listarPasajerosAscendente().getValorString());

        System.out.println("\n=== 05 - LISTAR PASAJEROS DESCENDENTE ===");
        p.ver(o.listarPasajerosDescendente().getResultado(), Retorno.Resultado.OK, "5. Listado descendente: " + o.listarPasajerosDescendente().getValorString());

        System.out.println("\n=== 06 - LISTAR PASAJEROS POR CATEGORIA ===");
        p.ver(o.listarPasajerosPorCategoria(Categoria.PLATINO).getResultado(), Retorno.Resultado.OK, "6. PLATINO: " + o.listarPasajerosPorCategoria(Categoria.PLATINO).getValorString());
        p.ver(o.listarPasajerosPorCategoria(Categoria.FRECUENTE).getResultado(), Retorno.Resultado.OK, "6. FRECUENTE: " + o.listarPasajerosPorCategoria(Categoria.FRECUENTE).getValorString());
        p.ver(o.listarPasajerosPorCategoria(Categoria.ESTANDAR).getResultado(), Retorno.Resultado.OK, "6. ESTANDAR: " + o.listarPasajerosPorCategoria(Categoria.ESTANDAR).getValorString());
        p.ver(o.listarPasajerosPorCategoria(Categoria.ESPORADICO).getResultado(), Retorno.Resultado.OK, "6. ESPORADICO: " + o.listarPasajerosPorCategoria(Categoria.ESPORADICO).getValorString());

        System.out.println("\n=== 07 - REGISTRAR AEROPUERTO ===");
        p.ver(o.registrarAeropuerto("001", "MVD").getResultado(), Retorno.Resultado.OK, "7. Se registra aeropuerto 001 MVD");
        p.ver(o.registrarAeropuerto("002", "MAD").getResultado(), Retorno.Resultado.OK, "7. Se registra aeropuerto 002 MAD");
        p.ver(o.registrarAeropuerto("003", "BUE").getResultado(), Retorno.Resultado.OK, "7. Se registra aeropuerto 003 BUE");
        p.ver(o.registrarAeropuerto("004", null).getResultado(), Retorno.Resultado.ERROR_1, "7. Nombre null");
        p.ver(o.registrarAeropuerto(null, "EZE").getResultado(), Retorno.Resultado.ERROR_1, "7. Codigo null");
        p.ver(o.registrarAeropuerto("", "EZE").getResultado(), Retorno.Resultado.ERROR_1, "7. Codigo vacio");
        p.ver(o.registrarAeropuerto("001", "MVD").getResultado(), Retorno.Resultado.ERROR_2, "7. Aeropuerto 001 ya existe");

        System.out.println("\n=== 08 - OBTENER AEROPUERTO ===");
        p.ver(o.obtenerAeropuerto("001").getResultado(), Retorno.Resultado.OK, "8. Aeropuerto encontrado: " + o.obtenerAeropuerto("001").getValorString());
        p.ver(o.obtenerAeropuerto(null).getResultado(), Retorno.Resultado.ERROR_1, "8. Codigo null");
        p.ver(o.obtenerAeropuerto("").getResultado(), Retorno.Resultado.ERROR_1, "8. Codigo vacio");
        p.ver(o.obtenerAeropuerto("999").getResultado(), Retorno.Resultado.ERROR_2, "8. Aeropuerto no existe");

        System.out.println("\n=== 09 - REGISTRAR VUELO ===");
        p.ver(o.registrarVuelo("001", "002", "V001", 5, 1000).getResultado(), Retorno.Resultado.OK, "9. Se registro vuelo V001");
        p.ver(o.registrarVuelo("001", "002", "V010", 5, 1000).getResultado(), Retorno.Resultado.OK, "9. Se registro vuelo V010");
        p.ver(o.registrarVuelo("002", "003", "V011", 2, 1500).getResultado(), Retorno.Resultado.OK, "9. Se registro vuelo V011");
        p.ver(o.registrarVuelo("001", "002", "V002", -1, 1000).getResultado(), Retorno.Resultado.ERROR_1, "9. Cupo negativo");
        p.ver(o.registrarVuelo("001", "002", "V002", 5, -500).getResultado(), Retorno.Resultado.ERROR_1, "9. Costo negativo");
        p.ver(o.registrarVuelo("001", "002", null, 5, 1000).getResultado(), Retorno.Resultado.ERROR_2, "9. Codigo null");
        p.ver(o.registrarVuelo("001", "002", "", 5, 1000).getResultado(), Retorno.Resultado.ERROR_2, "9. Codigo vacio");
        p.ver(o.registrarVuelo("999", "002", "V005", 5, 1000).getResultado(), Retorno.Resultado.ERROR_3, "9. Aeropuerto origen no existe");
        p.ver(o.registrarVuelo("001", "999", "V006", 5, 1000).getResultado(), Retorno.Resultado.ERROR_4, "9. Aeropuerto destino no existe");
        p.ver(o.registrarVuelo("001", "002", "V001", 5, 1000).getResultado(), Retorno.Resultado.ERROR_5, "9. Vuelo V001 ya existe");

        System.out.println("\n=== 10 - OBTENER INFORMACION DE VUELO ===");
        p.ver(o.obtenerInformacionDeVuelo("V001").getResultado(), Retorno.Resultado.OK, "10. Datos de V001: " + o.obtenerInformacionDeVuelo("V001").getValorString());
        p.ver(o.obtenerInformacionDeVuelo(null).getResultado(), Retorno.Resultado.ERROR_1, "10. Codigo null");
        p.ver(o.obtenerInformacionDeVuelo("").getResultado(), Retorno.Resultado.ERROR_1, "10. Codigo vacio");
        p.ver(o.obtenerInformacionDeVuelo("V999").getResultado(), Retorno.Resultado.ERROR_2, "10. Vuelo no existe");

        System.out.println("\n=== 11 - ABRIR VUELO ===");
        p.ver(o.abrirVuelo("V001").getResultado(), Retorno.Resultado.OK, "11. Se abre vuelo V001");
        p.ver(o.abrirVuelo("V010").getResultado(), Retorno.Resultado.OK, "11. Se abre vuelo V010");
        p.ver(o.abrirVuelo(null).getResultado(), Retorno.Resultado.ERROR_1, "11. Parametro null");
        p.ver(o.abrirVuelo("").getResultado(), Retorno.Resultado.ERROR_1, "11. Parametro vacio");
        p.ver(o.abrirVuelo("V999").getResultado(), Retorno.Resultado.ERROR_2, "11. Vuelo V999 no existe");
        p.ver(o.abrirVuelo("V001").getResultado(), Retorno.Resultado.ERROR_3, "11. Vuelo V001 ya esta abierto");

        System.out.println("\n=== 12 - CERRAR VUELO ===");
        p.ver(o.cerrarVuelo("V001").getResultado(), Retorno.Resultado.OK, "12. Se cierra vuelo V001");
        p.ver(o.cerrarVuelo(null).getResultado(), Retorno.Resultado.ERROR_1, "12. Parametro null");
        p.ver(o.cerrarVuelo("").getResultado(), Retorno.Resultado.ERROR_1, "12. Parametro vacio");
        p.ver(o.cerrarVuelo("V999").getResultado(), Retorno.Resultado.ERROR_2, "12. Vuelo V999 no existe");
        p.ver(o.cerrarVuelo("V011").getResultado(), Retorno.Resultado.ERROR_3, "12. V011 nunca fue abierto");
        p.ver(o.cerrarVuelo("V001").getResultado(), Retorno.Resultado.ERROR_3, "12. V001 ya fue cerrado");

        System.out.println("\n=== 13 - REALIZAR RESERVA ===");
        p.ver(o.realizarReserva("V010", "1.345.345-4").getResultado(), Retorno.Resultado.OK, "13. Reserva 1/5 Juan Perez");
        p.ver(o.realizarReserva("V010", "1.345.345-1").getResultado(), Retorno.Resultado.OK, "13. Reserva 2/5 Ana Gomez");
        p.ver(o.realizarReserva("V010", "1.345.345-2").getResultado(), Retorno.Resultado.OK, "13. Reserva 3/5 Pedro Picapiedra");
        p.ver(o.realizarReserva("V010", "1.345.345-3").getResultado(), Retorno.Resultado.OK, "13. Reserva 4/5 Pablo Marmol");
        p.ver(o.realizarReserva("V010", "1.345.345-5").getResultado(), Retorno.Resultado.OK, "13. Reserva 5/5 Dino Gonzalez");
        p.ver(o.realizarReserva(null, "1.345.345-4").getResultado(), Retorno.Resultado.ERROR_1, "13. Vuelo null");
        p.ver(o.realizarReserva("", "1.345.345-4").getResultado(), Retorno.Resultado.ERROR_1, "13. Vuelo vacio");
        p.ver(o.realizarReserva("V010", "1345345-4").getResultado(), Retorno.Resultado.ERROR_2, "13. Cedula sin formato");
        p.ver(o.realizarReserva("V010", null).getResultado(), Retorno.Resultado.ERROR_1, "13. Cedula null");
        p.ver(o.realizarReserva("V999", "1.345.345-4").getResultado(), Retorno.Resultado.ERROR_3, "13. Vuelo no existe");
        p.ver(o.realizarReserva("V010", "9.999.999-9").getResultado(), Retorno.Resultado.ERROR_4, "13. Pasajero no existe");
        p.ver(o.realizarReserva("V011", "1.345.345-4").getResultado(), Retorno.Resultado.OK, "13. Reserva en V011 PROGRAMADO");
        p.ver(o.realizarReserva("V001", "1.345.345-4").getResultado(), Retorno.Resultado.ERROR_5, "13. V001 cerrado");
        p.ver(o.realizarReserva("V010", "1.345.345-4").getResultado(), Retorno.Resultado.ERROR_6, "13. Pasajero ya tiene reserva");
        p.ver(o.realizarReserva("V010", "1.345.345-6").getResultado(), Retorno.Resultado.OK, "13. Reserva con overbooking");
        p.ver(o.realizarReserva("V010", "1.345.345-7").getResultado(), Retorno.Resultado.ERROR_7, "13. Overbooking superado");

        System.out.println("\n=== 14 - REALIZAR CHECK-IN ===");
        p.ver(o.realizarCheckIn("V010", "1.345.345-4").getResultado(), Retorno.Resultado.OK, "14. Check-in Juan Perez");
        p.ver(o.realizarCheckIn("V010", "1.345.345-1").getResultado(), Retorno.Resultado.OK, "14. Check-in Ana Gomez");
        p.ver(o.realizarCheckIn("V010", "1.345.345-2").getResultado(), Retorno.Resultado.OK, "14. Check-in Pedro Picapiedra");
        p.ver(o.realizarCheckIn("V010", "1.345.345-3").getResultado(), Retorno.Resultado.OK, "14. Check-in Pablo Marmol");
        p.ver(o.realizarCheckIn("V010", "1.345.345-5").getResultado(), Retorno.Resultado.OK, "14. Check-in Dino Gonzalez");
        p.ver(o.realizarCheckIn(null, "1.345.345-1").getResultado(), Retorno.Resultado.ERROR_1, "14. Vuelo null");
        p.ver(o.realizarCheckIn("", "1.345.345-1").getResultado(), Retorno.Resultado.ERROR_1, "14. Vuelo vacio");
        p.ver(o.realizarCheckIn("V010", "1345345-6").getResultado(), Retorno.Resultado.ERROR_2, "14. Cedula sin formato");
        p.ver(o.realizarCheckIn("V010", null).getResultado(), Retorno.Resultado.ERROR_1, "14. Cedula null");
        p.ver(o.realizarCheckIn("V999", "1.345.345-6").getResultado(), Retorno.Resultado.ERROR_3, "14. Vuelo no existe");
        p.ver(o.realizarCheckIn("V010", "9.999.999-9").getResultado(), Retorno.Resultado.ERROR_4, "14. Pasajero no existe");
        p.ver(o.realizarCheckIn("V011", "1.345.345-8").getResultado(), Retorno.Resultado.ERROR_5, "14. V011 no abierto");
        p.ver(o.realizarCheckIn("V001", "1.345.345-8").getResultado(), Retorno.Resultado.ERROR_5, "14. V001 cerrado");
        p.ver(o.realizarCheckIn("V010", "1.345.345-8").getResultado(), Retorno.Resultado.ERROR_6, "14. Sin reserva");
        p.ver(o.realizarCheckIn("V010", "1.345.345-1").getResultado(), Retorno.Resultado.ERROR_7, "14. Ya hizo check-in");
        p.ver(o.realizarCheckIn("V010", "1.345.345-6").getResultado(), Retorno.Resultado.ERROR_8, "14. Capacidad maxima");

        System.out.println("\n=== 15 - EMBARQUE Y DESPEGUE ===");
        p.ver(o.obtenerInformacionDeVuelo("V001").getResultado(), Retorno.Resultado.OK, "(INFO) V001 antes: " + o.obtenerInformacionDeVuelo("V001").getValorString());
        Retorno embarque001 = o.embarqueYDespegueDeVuelo("001");
        p.ver(embarque001.getResultado(), Retorno.Resultado.OK, "15. Embarque OK: " + embarque001.getValorString() + " " + embarque001.getValorEntero());
        p.ver(o.obtenerInformacionDeVuelo("V001").getResultado(), Retorno.Resultado.OK, "(INFO) V001 despues: " + o.obtenerInformacionDeVuelo("V001").getValorString());
        p.ver(o.embarqueYDespegueDeVuelo("").getResultado(), Retorno.Resultado.ERROR_1, "15. Codigo vacio");
        p.ver(o.embarqueYDespegueDeVuelo(null).getResultado(), Retorno.Resultado.ERROR_1, "15. Codigo null");
        p.ver(o.embarqueYDespegueDeVuelo("999").getResultado(), Retorno.Resultado.ERROR_2, "15. Aeropuerto no existe");
        p.ver(o.embarqueYDespegueDeVuelo("001").getResultado(), Retorno.Resultado.ERROR_3, "15. No hay vuelos en cola 001");
        p.ver(o.embarqueYDespegueDeVuelo("002").getResultado(), Retorno.Resultado.ERROR_3, "15. No hay vuelos en cola 002");

        System.out.println("\n=== 16 - CONSULTA DISPONIBILIDAD ===");
        int[][] m1 = {{1,1,1},{0,0,1},{1,0,0},{1,0,1}};
        int[][] m2 = {{1,1,1,1},{1,0,1,0},{0,0,1,0},{1,1,0,0},{0,0,0,1},{1,1,0,1}};
        int[][] m3 = {
            {1,1,0,1,1,0,0,1,0,0,1,0,1,0,1,1,1,0,1},
            {1,0,0,1,0,0,1,0,1,0,1,1,1,0,1,1,1,0,1},
            {1,1,1,0,1,0,1,1,1,0,1,0,1,1,0,0,1,1,0},
            {1,0,0,1,1,1,0,1,0,1,0,1,1,1,0,1,0,0,1},
            {0,1,1,1,0,1,1,1,0,1,1,0,0,1,0,0,1,0,1},
            {0,0,1,0,0,1,0,1,1,1,0,1,1,0,1,1,1,0,1}
        };
        p.ver(o.consultaDisponibilidad(m1, 3, Clase.PRIMERA).getResultado(), Retorno.Resultado.OK, "16. PRIMERA: " + o.consultaDisponibilidad(m1, 3, Clase.PRIMERA).getValorEntero() + " " + o.consultaDisponibilidad(m1, 3, Clase.PRIMERA).getValorString());
        p.ver(o.consultaDisponibilidad(m2, 3, Clase.EJECUTIVA).getResultado(), Retorno.Resultado.OK, "16. EJECUTIVA: " + o.consultaDisponibilidad(m2, 3, Clase.EJECUTIVA).getValorEntero() + " " + o.consultaDisponibilidad(m2, 3, Clase.EJECUTIVA).getValorString());
        p.ver(o.consultaDisponibilidad(m3, 3, Clase.TURISTA).getResultado(), Retorno.Resultado.OK, "16. TURISTA: " + o.consultaDisponibilidad(m3, 3, Clase.TURISTA).getValorEntero() + " " + o.consultaDisponibilidad(m3, 3, Clase.TURISTA).getValorString());
        p.ver(o.consultaDisponibilidad(m1, 4, Clase.PRIMERA).getResultado(), Retorno.Resultado.OK, "16. PRIMERA sin disp: " + o.consultaDisponibilidad(m1, 4, Clase.PRIMERA).getValorEntero() + " " + o.consultaDisponibilidad(m1, 4, Clase.PRIMERA).getValorString());
        p.ver(o.consultaDisponibilidad(m2, 4, Clase.EJECUTIVA).getResultado(), Retorno.Resultado.OK, "16. EJECUTIVA sin disp: " + o.consultaDisponibilidad(m2, 4, Clase.EJECUTIVA).getValorEntero() + " " + o.consultaDisponibilidad(m2, 4, Clase.EJECUTIVA).getValorString());
        p.ver(o.consultaDisponibilidad(m3, 4, Clase.TURISTA).getResultado(), Retorno.Resultado.OK, "16. TURISTA sin disp: " + o.consultaDisponibilidad(m3, 4, Clase.TURISTA).getValorEntero() + " " + o.consultaDisponibilidad(m3, 4, Clase.TURISTA).getValorString());
        p.ver(o.consultaDisponibilidad(m1, -1, Clase.PRIMERA).getResultado(), Retorno.Resultado.ERROR_1, "16. PRIMERA error cantidad negativa");
        p.ver(o.consultaDisponibilidad(m2, 0, Clase.EJECUTIVA).getResultado(), Retorno.Resultado.ERROR_1, "16. EJECUTIVA error cantidad cero");
        p.ver(o.consultaDisponibilidad(m3, -1, Clase.TURISTA).getResultado(), Retorno.Resultado.ERROR_1, "16. TURISTA error cantidad negativa");

        System.out.println("\n=== CONTROL FINAL ===");
        p.ver(o.listarPasajerosAscendente().getResultado(), Retorno.Resultado.OK, "CONTROL FINAL - Pasajeros: " + o.listarPasajerosAscendente().getValorString());
        p.ver(o.obtenerInformacionDeVuelo("V001").getResultado(), Retorno.Resultado.OK, "CONTROL FINAL - V001: " + o.obtenerInformacionDeVuelo("V001").getValorString());
        p.ver(o.obtenerInformacionDeVuelo("V010").getResultado(), Retorno.Resultado.OK, "CONTROL FINAL - V010: " + o.obtenerInformacionDeVuelo("V010").getValorString());
        p.ver(o.obtenerInformacionDeVuelo("V011").getResultado(), Retorno.Resultado.OK, "CONTROL FINAL - V011: " + o.obtenerInformacionDeVuelo("V011").getValorString());

        p.imprimirResumen();
    }
}