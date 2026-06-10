package dominio;

import sistemaViajes.Categoria;

public class Pasajero implements Comparable<Pasajero> {
    private String cedula;
    private String nombre;
    private int edad;
    private Categoria categoria;

    public Pasajero(String cedula, String nombre, int edad, Categoria categoria) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.edad = edad;
        this.categoria = categoria;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public int cedulaNumerica(String cedula) {
        String cedulaLimpia = cedula.replace(".", "")
                                    .replace("-", "");
        int cedulaNumerica = Integer.parseInt(cedulaLimpia);
        return cedulaNumerica;
    }

    @Override
    public String toString() {
        return cedula + ";" + nombre + ";" + edad + ";" + categoria.getTexto();
    }

    @Override
    public int compareTo(Pasajero otro) {
        return Integer.compare(cedulaNumerica(this.cedula), cedulaNumerica(otro.cedula));
    }
}
