package sistemaViajes;

public class Prueba {

    private int correctas = 0;
    private int incorrectas = 0;
    private int noImplementadas = 0;
    private int numeroPrueba = 1;

    public void ver(Retorno.Resultado resultado,
                    Retorno.Resultado esperado,
                    String comentario) {

        System.out.println();
        System.out.println("==================================================");
        System.out.println(" PRUEBA #" + numeroPrueba);
        System.out.println("--------------------------------------------------");
        System.out.println(" Descripcion : " + comentario);
        System.out.println(" Esperado    : " + esperado);
        System.out.println(" Obtenido    : " + resultado);

        if (resultado == esperado) {

            System.out.println(" Resultado   : OK");
            correctas++;

        } else if (resultado == Retorno.Resultado.NO_IMPLEMENTADA) {

            System.out.println(" Resultado   : NO IMPLEMENTADA");
            noImplementadas++;

        } else {

            System.out.println(" Resultado   : ERROR");
            incorrectas++;
        }

        System.out.println("==================================================");

        numeroPrueba++;
    }

    public void imprimirResumen() {

        int total = correctas + incorrectas + noImplementadas;

        System.out.println();
        System.out.println("##################################################");
        System.out.println("#               RESUMEN FINAL                     #");
        System.out.println("##################################################");
        System.out.println(" Total pruebas    : " + total);
        System.out.println(" Correctas        : " + correctas);
        System.out.println(" Incorrectas      : " + incorrectas);
        System.out.println(" No implementadas : " + noImplementadas);

        if (incorrectas == 0 && noImplementadas == 0) {
            System.out.println(" Estado general   : APROBADO");
        } else {
            System.out.println(" Estado general   : REVISAR");
        }

        System.out.println("##################################################");
        System.out.println();
    }
}