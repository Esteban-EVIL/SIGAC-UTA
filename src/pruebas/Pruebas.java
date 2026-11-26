package pruebas;

import modelo.Estudiante;
import servicios.Sistema;

public class Pruebas {

    static void verificarIgualdad(Object actual, Object esperado) {
        if (!java.util.Objects.equals(actual, esperado)) {
            throw new AssertionError(actual + " != " + esperado);
        }
        System.out.println("OK: " + actual);
    }

    public static void main(String[] args) {
        Sistema sistema = Sistema.ejemplo();

        verificarIgualdad(
                sistema.abb.recorrido("in"),
                "20, 30, 40, 50, 60, 70, 80");

        sistema.baja(30);
        verificarIgualdad(
                sistema.abb.recorrido("in"),
                "20, 40, 50, 60, 70, 80");

        for (String solicitud : new String[]{"S1", "S2", "S3"}) {
            sistema.solicitar(solicitud);
        }
        for (String esperada : new String[]{"S1", "S2", "S3"}) {
            verificarIgualdad(sistema.atender(), esperada);
        }
        verificarIgualdad(sistema.atender(), null);

        sistema.alta(new Estudiante(90, "Temporal"));
        verificarIgualdad(sistema.deshacer(), true);
        verificarIgualdad(sistema.vector.buscar(90), null);
        verificarIgualdad(sistema.deshacer(), true);
        verificarIgualdad(
                sistema.vector.buscar(30),
                sistema.abb.buscar(30));

        verificarIgualdad(
                sistema.red.bfs("PC1").toString(),
                "PC1, SW1, PC3, SRV1, PC2");
        verificarIgualdad(
                sistema.red.dfs("PC1").toString(),
                "PC1, SW1, SRV1, PC2, PC3");
        verificarIgualdad(
                sistema.red.noAlcanzables("PC1").toString(),
                "PC4");
        verificarIgualdad(
                sistema.social.recomendar("Ana"),
                "Diego (2), Elena (1)");

        sistema.red.eliminar("SW1", "SRV1");
        verificarIgualdad(
                sistema.red.noAlcanzables("PC1").toString(),
                "SRV1, PC2, PC4");

        try {
            sistema.alta(new Estudiante(50, "Duplicado"));
            throw new AssertionError();
        } catch (IllegalArgumentException exception) {
            System.out.println("OK: duplicado rechazado");
        }

        verificarIgualdad(new Sistema().deshacer(), false);
        verificarIgualdad(new Sistema().abb.recorrido("in"), "");
    }
}
