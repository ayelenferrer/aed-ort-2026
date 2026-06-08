package tads;

public class Lista<T extends Comparable<T>> {
    private Nodo<T> cabeza;
    private Nodo<T> ultimo;
    private int tamano;

    public Lista() {
        this.cabeza = null;
        this.ultimo = null;
        this.tamano = 0;
    }

    public Nodo<T> getCabeza() {
        return cabeza;
    }

    public Nodo<T> getFin() {
        return ultimo;
    }

    public void setCabeza(Nodo<T> cabeza) {
        this.cabeza = cabeza;
    }

    public int getTamano() {
        return tamano;
    }

    public boolean esVacia() {
        return this.cabeza == null;
    }

    public void agregarFin(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            ultimo.siguiente.anterior = ultimo;
        }
        ultimo = nuevo;
        tamano++;
    }

    public void agregarInicio(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        if (cabeza == null) {
            ultimo = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
        }
        cabeza = nuevo;
        tamano++;
    }

    public void agregarOrdenado(T elemento) {
        if (!this.esVacia()) {
            //si va antes del primero
            if (elemento.compareTo(cabeza.valor) < 0) {
                agregarInicio(elemento);
            }else {
                //si va despues del ultimo
                if (elemento.compareTo(ultimo.valor) > 0) {
                    agregarFin(elemento);
                }else {
                    Nodo<T> aux = cabeza;
                    //agrego en el medio despues del aux
                    while (aux.siguiente != null && aux.siguiente.valor.compareTo(elemento) < 0) {
                        aux = aux.siguiente;
                    }
                    Nodo<T> nuevo = new Nodo<>(elemento);
                    nuevo.siguiente = aux.siguiente;
                    nuevo.anterior = aux;
                    aux.siguiente.anterior = nuevo;
                    aux.siguiente = nuevo;
                    tamano++;
                }
            }
        } else {
            agregarInicio(elemento);
        }
    }

    public void borrarInicio() {
        if (!this.esVacia()) {
            cabeza = cabeza.siguiente;
            if (cabeza != null) {
                cabeza.anterior = null;
            } else {
                ultimo = null;
            }
            tamano--;
        }
    }

    public void borrarFin() {
        if (!this.esVacia()) {
            if (cabeza.siguiente == null) {
                cabeza = null;
                ultimo = null;
            } else {
                ultimo = ultimo.anterior;
                ultimo.siguiente = null;
            }
            tamano--;
        }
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
        if (!this.esVacia()) {
            if (cabeza.valor.equals(elemento)) {
                borrarInicio();
            } else {
                Nodo<T> actual = cabeza;
                while (actual != null && !actual.valor.equals(elemento)) {
                    actual = actual.siguiente;
                }
                if (actual != null) {
                    if (actual.siguiente != null) {
                        actual.anterior.siguiente = actual.siguiente;
                        actual.siguiente.anterior = actual.anterior;
                    } else {
                        actual.anterior.siguiente = null;
                        ultimo = actual.anterior;
                    }
                    tamano--;
                }
            }
        }
    }

    public T eliminar(int indice) {
        verificarIndice(indice);
        T eliminado;
        if (indice == 0) {
            eliminado = cabeza.valor;
            borrarInicio();
        } else if (indice == tamano - 1) {
            eliminado = ultimo.valor;
            borrarFin();
        } else {
            Nodo<T> actual = cabeza;
            for (int i = 0; i < indice; i++) {
                actual = actual.siguiente;
            }
            eliminado = actual.valor;
            actual.anterior.siguiente = actual.siguiente;
            actual.siguiente.anterior = actual.anterior;
            tamano--;
        }
        return eliminado;
    }

    private void verificarIndice(int indice) {
        if (indice < 0 || indice >= tamano) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
    }

    public void Mostrar() {
        Nodo<T> aux = this.getCabeza();
        while (aux != null) {
            System.out.println(aux.getValor().toString());
            aux = aux.getSiguiente();
        }
    }

    public void Mostrardes() {
        Nodo<T> aux = this.getFin();
        while (aux != null) {
            System.out.println(aux.getValor().toString());
            aux = aux.anterior;
        }
    }
}