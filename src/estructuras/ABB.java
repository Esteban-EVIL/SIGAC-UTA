package estructuras;

import modelo.Estudiante;

public class ABB {

    private static class Nodo {
        Estudiante estudiante;
        Nodo izquierdo;
        Nodo derecho;

        Nodo(Estudiante estudiante) {
            this.estudiante = estudiante;
        }
    }

    private Nodo raiz;

    public Estudiante buscar(int matricula) {
        Nodo nodo = raiz;
        while (nodo != null) {
            if (matricula == nodo.estudiante.matricula()) {
                return nodo.estudiante;
            }
            nodo = matricula < nodo.estudiante.matricula()
                    ? nodo.izquierdo
                    : nodo.derecho;
        }
        return null;
    }

    public void insertar(Estudiante estudiante) {
        if (buscar(estudiante.matricula()) != null) {
            throw new IllegalArgumentException("Duplicado");
        }
        raiz = insertar(raiz, estudiante);
    }

    private Nodo insertar(Nodo nodo, Estudiante estudiante) {
        if (nodo == null) {
            return new Nodo(estudiante);
        }
        if (estudiante.matricula() < nodo.estudiante.matricula()) {
            nodo.izquierdo = insertar(nodo.izquierdo, estudiante);
        } else {
            nodo.derecho = insertar(nodo.derecho, estudiante);
        }
        return nodo;
    }

    public void eliminar(int matricula) {
        raiz = eliminar(raiz, matricula);
    }

    private Nodo eliminar(Nodo nodo, int matricula) {
        if (nodo == null) {
            return null;
        }

        if (matricula < nodo.estudiante.matricula()) {
            nodo.izquierdo = eliminar(nodo.izquierdo, matricula);
        } else if (matricula > nodo.estudiante.matricula()) {
            nodo.derecho = eliminar(nodo.derecho, matricula);
        } else {
            if (nodo.izquierdo == null) {
                return nodo.derecho;
            }
            if (nodo.derecho == null) {
                return nodo.izquierdo;
            }

            Nodo sucesor = nodo.derecho;
            while (sucesor.izquierdo != null) {
                sucesor = sucesor.izquierdo;
            }
            nodo.estudiante = sucesor.estudiante;
            nodo.derecho = eliminar(nodo.derecho, sucesor.estudiante.matricula());
        }
        return nodo;
    }

    public String recorrido(String tipo) {
        Lista<Integer> resultados = new Lista<>();
        recorrer(raiz, tipo, resultados);
        return resultados.toString();
    }

    private void recorrer(Nodo nodo, String tipo, Lista<Integer> resultados) {
        if (nodo == null) {
            return;
        }
        if (tipo.equals("pre")) {
            resultados.agregar(nodo.estudiante.matricula());
        }
        recorrer(nodo.izquierdo, tipo, resultados);
        if (tipo.equals("in")) {
            resultados.agregar(nodo.estudiante.matricula());
        }
        recorrer(nodo.derecho, tipo, resultados);
        if (tipo.equals("post")) {
            resultados.agregar(nodo.estudiante.matricula());
        }
    }
}
