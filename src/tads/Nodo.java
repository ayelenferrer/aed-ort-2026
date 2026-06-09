package tads;

public class Nodo<T> {
    T valor;
    Nodo<T> siguiente;
    Nodo<T> anterior;

    public Nodo(T valor) {
        this.valor = valor;
        this.siguiente = null;
        this.anterior = null;
    }

    public T getValor() { return valor; }
    public void setValor(T valor) { this.valor = valor; }
    public Nodo<T> getSiguiente() { return siguiente; }
    public void setSiguiente(Nodo<T> siguiente) { this.siguiente = siguiente; }
    public Nodo<T> getAnterior() { return anterior; }
}