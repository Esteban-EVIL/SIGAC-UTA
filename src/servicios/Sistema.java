package servicios;

import estructuras.ABB;
import estructuras.ArbolGeneral;
import estructuras.Grafo;
import estructuras.Lista;
import estructuras.Vector;
import modelo.Estudiante;

public class Sistema {

    public final Vector vector = new Vector();
    public final Lista<Estudiante> lista = new Lista<>();
    public final ABB abb = new ABB();
    public final Grafo red = new Grafo();
    public final Grafo social = new Grafo();

    private final Lista<String> cola = new Lista<>();
    private final Lista<Runnable> historial = new Lista<>();

    public void alta(Estudiante estudiante) {
        if (estudiante == null
                || vector.buscar(estudiante.matricula()) != null) {
            throw new IllegalArgumentException("Alta invalida");
        }
        poner(estudiante);
        historial.apilar(() -> quitar(estudiante));
    }

    private void poner(Estudiante estudiante) {
        vector.agregar(estudiante);
        lista.agregar(estudiante);
        abb.insertar(estudiante);
    }

    private void quitar(Estudiante estudiante) {
        vector.eliminar(estudiante.matricula());
        lista.eliminar(estudiante);
        abb.eliminar(estudiante.matricula());
    }

    public void baja(int matricula) {
        Estudiante estudiante = vector.buscar(matricula);
        if (estudiante == null) {
            throw new IllegalArgumentException("No existe");
        }
        quitar(estudiante);
        historial.apilar(() -> poner(estudiante));
    }

    public void editar(int matricula, String nombre) {
        Estudiante viejo = vector.buscar(matricula);
        if (viejo == null) {
            throw new IllegalArgumentException("No existe");
        }

        Estudiante nuevo = new Estudiante(matricula, nombre);
        quitar(viejo);
        poner(nuevo);
        historial.apilar(() -> {
            quitar(nuevo);
            poner(viejo);
        });
    }

    public boolean deshacer() {
        Runnable accion = historial.sacar();
        if (accion == null) {
            return false;
        }
        accion.run();
        return true;
    }

    public void solicitar(String solicitud) {
        if (solicitud == null || solicitud.isBlank()) {
            throw new IllegalArgumentException();
        }
        cola.agregar(solicitud);
    }

    public String atender() {
        return cola.sacar();
    }

    public ArbolGeneral jerarquia() {
        ArbolGeneral raiz = new ArbolGeneral("UTA");
        ArbolGeneral software =
                raiz.agregar("FISEI").agregar("Software");
        for (Estudiante estudiante : lista) {
            software.agregar(estudiante.matricula()
                    + " " + estudiante.nombre());
        }
        return raiz;
    }

    public void amistad(String primera, String segunda) {
        social.conectar(primera, segunda, 1);
        social.conectar(segunda, primera, 1);
    }

    public static Sistema ejemplo() {
        Sistema sistema = new Sistema();
        for (int matricula : new int[]{
                50, 30, 70, 20, 40, 60, 80}) {
            sistema.alta(new Estudiante(
                    matricula,
                    "Estudiante " + matricula));
        }

        for (String identificador : new String[]{
                "PC1", "SW1", "SRV1", "PC2", "PC3", "PC4"}) {
            sistema.red.agregar(identificador);
        }
        sistema.red.conectar("PC1", "SW1", 1);
        sistema.red.conectar("SW1", "SRV1", 2);
        sistema.red.conectar("SRV1", "PC2", 3);
        sistema.red.conectar("PC1", "PC3", 1);

        for (String persona : new String[]{
                "Ana", "Beto", "Carla", "Diego", "Elena"}) {
            sistema.social.agregar(persona);
        }
        sistema.amistad("Ana", "Beto");
        sistema.amistad("Ana", "Carla");
        sistema.amistad("Beto", "Diego");
        sistema.amistad("Carla", "Diego");
        sistema.amistad("Carla", "Elena");
        return sistema;
    }
}
