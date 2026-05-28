package sistemaViajes;

public class Prueba {

    private int correctas = 0;
    private int incorrectas = 0;
    private int noImplementadas = 0;

    public void ver(Retorno.Resultado resultado, Retorno.Resultado esperado, String comentario) {
        System.out.println("----------------------------------------------------------");
        System.out.println("  Prueba: " + comentario);

        if (resultado == esperado) {
            System.out.println("  ✔ OK - Resultado: " + resultado);
            correctas++;
        } else if (resultado == Retorno.Resultado.NO_IMPLEMENTADA) {
            System.out.println("  ⚠ NO IMPLEMENTADA - Se esperaba: " + esperado);
            noImplementadas++;
        } else {
            System.out.println("  ✘ ERROR - Resultado: " + resultado + " / Se esperaba: " + esperado);
            incorrectas++;
        }
        System.out.println("----------------------------------------------------------");
    }

    public void imprimirResumen() {
        System.out.println("\n==========================================");
        System.out.println("  RESUMEN DE PRUEBAS");
        System.out.println("  Correctas:       " + correctas);
        System.out.println("  Incorrectas:     " + incorrectas);
        System.out.println("  No implementadas:" + noImplementadas);
        System.out.println("==========================================\n");
    }
}