package estructuras;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Lista<T> implements Iterable<T> {

    private static class Nodo<T> {
        T valor;
        Nodo<T> siguiente;

        Nodo(T valor) {
            this.valor = valor;
        }
    }

    private Nodo<T> primero;
    private Nodo<T> ultimo;

    public void agregar(T valor) {
        if (valor == null) {
            throw new IllegalArgumentException();
        }

        Nodo<T> nuevo = new Nodo<>(valor);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.siguiente = nuevo;
        }
        ultimo = nuevo;
    }

    public void apilar(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.siguiente = primero;
        primero = nuevo;
        if (ultimo == null) {
            ultimo = nuevo;
        }
    }

    public T sacar() {
        if (primero == null) {
            return null;
        }

        T valor = primero.valor;
        primero = primero.siguiente;
        if (primero == null) {
            ultimo = null;
        }
        return valor;
    }

    public boolean eliminar(T valor) {
        Nodo<T> anterior = null;
        for (Nodo<T> nodo = primero; nodo != null;
             anterior = nodo, nodo = nodo.siguiente) {
            if (nodo.valor.equals(valor)) {
                if (anterior == null) {
                    primero = nodo.siguiente;
                } else {
                    anterior.siguiente = nodo.siguiente;
                }
                if (nodo == ultimo) {
                    ultimo = anterior;
                }
                return true;
            }
        }
        return false;
    }

    public boolean contiene(T valor) {
        for (T elemento : this) {
            if (elemento.equals(valor)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Nodo<T> nodo = primero;

            @Override
            public boolean hasNext() {
                return nodo != null;
            }

            @Override
            public T next() {
                if (nodo == null) {
                    throw new NoSuchElementException();
                }
                T valor = nodo.valor;
                nodo = nodo.siguiente;
                return valor;
            }
        };
    }

    @Override
    public String toString() {
        String resultado = "";
        for (T valor : this) {
            resultado += resultado.isEmpty() ? valor : ", " + valor;
        }
        return resultado;
    }
}
