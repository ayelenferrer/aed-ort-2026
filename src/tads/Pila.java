package tads;

public class Pila<T> {
    private Nodo<T> tope;

    public Pila() {
        this.tope = null;
    }

    public void apilar(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.siguiente = tope;
        tope = nuevo;
    }

    public T desapilar() {
        if (estaVacia()) return null;
        T valor = tope.valor;
        tope = tope.siguiente;
        return valor;
    }

    public T verTope() {
        if (estaVacia()) return null;
        return tope.valor;
    }

    public boolean estaVacia() {
        return tope == null;
    }

    public int tamaño() {
        int count = 0;
        Nodo<T> actual = tope;
        while (actual != null) {
            count++;
            actual = actual.siguiente;
        }
        return count;
    }

    public void mostrar() {
        Nodo<T> actual = tope;
        while (actual != null) {
            System.out.println(actual.valor.toString());
            actual = actual.siguiente;
        }
    }
}