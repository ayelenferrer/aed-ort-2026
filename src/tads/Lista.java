package tads;

public class Lista<T> {
    private Nodo<T> cabeza;
    private int tamaño;

    public Lista() {
        this.cabeza = null;
        this.tamaño = 0;
    }

    public Nodo<T> getCabeza() { return cabeza; }
    public void setCabeza(Nodo<T> cabeza) { this.cabeza = cabeza; }
    public int getTamaño() { return tamaño; }

    public boolean esVacia() {
        return this.cabeza == null;
    }

    public void agregar(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamaño++;
    }

    public void agregarInicio(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        tamaño++;
    }

    public void borrarInicio() {
        if (!this.esVacia()) {
            cabeza = cabeza.siguiente;
            tamaño--;
        }
    }

    public void borrarFin() {
        if (esVacia()) return;
        if (cabeza.siguiente == null) {
            cabeza = null;
            tamaño--;
            return;
        }
        Nodo<T> actual = cabeza;
        while (actual.siguiente.siguiente != null) {
            actual = actual.siguiente;
        }
        actual.siguiente = null;
        tamaño--;
    }

    public T obtener(int indice) {
        verificarIndice(indice);
        Nodo<T> actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual.valor;
    }

    public void eliminarNodo(T elemento) {
        if (cabeza == null) return;
        if (cabeza.valor.equals(elemento)) {
            cabeza = cabeza.siguiente;
            tamaño--;
            return;
        }
        Nodo<T> actual = cabeza;
        while (actual.siguiente != null && !actual.siguiente.valor.equals(elemento)) {
            actual = actual.siguiente;
        }
        if (actual.siguiente != null) {
            actual.siguiente = actual.siguiente.siguiente;
            tamaño--;
        }
    }

    public T eliminar(int indice) {
        verificarIndice(indice);
        T eliminado;
        if (indice == 0) {
            eliminado = cabeza.valor;
            cabeza = cabeza.siguiente;
        } else {
            Nodo<T> anterior = cabeza;
            for (int i = 0; i < indice - 1; i++) {
                anterior = anterior.siguiente;
            }
            eliminado = anterior.siguiente.valor;
            anterior.siguiente = anterior.siguiente.siguiente;
        }
        tamaño--;
        return eliminado;
    }

    private void verificarIndice(int indice) {
        if (indice < 0 || indice >= tamaño) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
    }

    public int tamaño() {
        return tamaño;
    }
}