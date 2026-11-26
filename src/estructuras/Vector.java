package estructuras;

import modelo.Estudiante;

public class Vector {

    private Estudiante[] elementos = new Estudiante[4];
    private int longitud;

    public void agregar(Estudiante estudiante) {
        if (longitud == elementos.length) {
            Estudiante[] nuevoArreglo = new Estudiante[longitud * 2];
            System.arraycopy(elementos, 0, nuevoArreglo, 0, longitud);
            elementos = nuevoArreglo;
        }
        elementos[longitud++] = estudiante;
    }

    public Estudiante buscar(int matricula) {
        for (int i = 0; i < longitud; i++) {
            if (elementos[i].matricula() == matricula) {
                return elementos[i];
            }
        }
        return null;
    }

    public void eliminar(int matricula) {
        for (int i = 0; i < longitud; i++) {
            if (elementos[i].matricula() == matricula) {
                for (int j = i; j < longitud - 1; j++) {
                    elementos[j] = elementos[j + 1];
                }
                elementos[--longitud] = null;
                return;
            }
        }
    }
}
