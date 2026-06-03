package sistemaViajes;

public class Main {
    public static void main(String[] args) {
        ImplementacionSistema s = new ImplementacionSistema();
        Prueba p = new Prueba();
        juegoPrueba1(s, p);
    }

    public static void juegoPrueba1(ImplementacionSistema s, Prueba p) {
        // 01 - INICIALIZAR SISTEMA
        p.ver(s.inicializarSistema().getResultado(),
                Retorno.Resultado.OK,
                "Inicializar sistema");

        // 02 - REGISTRAR PASAJERO
        p.ver(s.registrarPasajero("1.345.345-4", "Ana", 25, Categoria.PLATINO).getResultado(),
                Retorno.Resultado.OK,
                "Registrar pasajero valido");
        p.ver(s.registrarPasajero(null, "Ana", 25, Categoria.PLATINO).getResultado(),
                Retorno.Resultado.ERROR_1,
                "Registrar pasajero - cedula null");
        p.ver(s.registrarPasajero("1.345.345-4", null, 25, Categoria.PLATINO).getResultado(),
                Retorno.Resultado.ERROR_1,
                "Registrar pasajero - nombre null");
        p.ver(s.registrarPasajero("1.3.45.345-4", "Guille", 53, Categoria.PLATINO).getResultado(),
                Retorno.Resultado.ERROR_2,
                "Registrar pasajero - cedula formato invalido");
        p.ver(s.registrarPasajero("2.345.345-4", "Carlos", -5, Categoria.FRECUENTE).getResultado(),
                Retorno.Resultado.ERROR_3,
                "Registrar pasajero - edad negativa");
        p.ver(s.registrarPasajero("1.345.345-4", "Ana", 25, Categoria.PLATINO).getResultado(),
                Retorno.Resultado.ERROR_4,
                "Registrar pasajero - cedula duplicada");

        // 03 - BUSCAR PASAJERO
        p.ver(s.buscarPasajero("1.345.345-4").getResultado(),
                Retorno.Resultado.OK,
                "Buscar pasajero - existe");
        p.ver(s.buscarPasajero("abc").getResultado(),
                Retorno.Resultado.ERROR_1,
                "Buscar pasajero - cedula formato invalido");
        p.ver(s.buscarPasajero("9.999.999-9").getResultado(),
                Retorno.Resultado.ERROR_2,
                "Buscar pasajero - no existe");

        // 06 - LISTAR POR CATEGORIA
        p.ver(s.listarPasajerosPorCategoría(Categoria.PLATINO).getResultado(),
                Retorno.Resultado.OK,
                "Listar pasajeros por categoria PLATINO");
        p.ver(s.listarPasajerosPorCategoría(Categoria.FRECUENTE).getResultado(),
                Retorno.Resultado.OK,
                "Listar pasajeros por categoria FRECUENTE - lista vacia");

        p.imprimirResumen();
    }
}