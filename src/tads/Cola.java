package tads;

public class Cola<T> {
    private Nodo<T> frente;
    private Nodo<T> fondo;

    public Cola() {
        this.frente = null;
        this.fondo = null;
    }

    public void encolar(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (fondo != null) {
            fondo.siguiente = nuevo;
        }
        fondo = nuevo;
        if (frente == null) {
            frente = nuevo;
        }
    }

    public T desencolar() {
        if (estaVacia()) return null;
        T valor = frente.valor;
        frente = frente.siguiente;
        if (frente == null) fondo = null;
        return valor;
    }

    public T verFrente() {
        if (estaVacia()) return null;
        return frente.valor;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int tamaño() {
        int count = 0;
        Nodo<T> actual = frente;
        while (actual != null) {
            count++;
            actual = actual.siguiente;
        }
        return count;
    }
}