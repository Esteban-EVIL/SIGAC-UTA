package estructuras;

public class ArbolGeneral {

    public final String nombre;
    public final Lista<ArbolGeneral> hijos = new Lista<>();

    public ArbolGeneral(String nombre) {
        this.nombre = nombre;
    }

    public ArbolGeneral agregar(String nombre) {
        ArbolGeneral arbol = new ArbolGeneral(nombre);
        hijos.agregar(arbol);
        return arbol;
    }

    public void mostrar(String sangria) {
        System.out.println(sangria + nombre);
        for (ArbolGeneral hijo : hijos) {
            hijo.mostrar(sangria + "  ");
        }
    }

    @Override
    public String toString() {
        return nombre;
    }
}
