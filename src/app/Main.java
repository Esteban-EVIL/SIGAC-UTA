package app;

import modelo.Estudiante;
import servicios.Sistema;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Sistema sistema = Sistema.ejemplo();
        try (Scanner entrada = new Scanner(System.in)) {
            while (true) {
                mostrarMenu();
                try {
                    switch (entrada.nextLine()) {
                        case "0":
                            return;
                        case "1":
                            sistema.alta(new Estudiante(
                                    Integer.parseInt(entrada.nextLine()),
                                    entrada.nextLine()));
                            break;
                        case "2":
                            int matricula = Integer.parseInt(entrada.nextLine());
                            System.out.println("Vector: " + sistema.vector.buscar(matricula)
                                    + " ABB: " + sistema.abb.buscar(matricula));
                            break;
                        case "3":
                            sistema.baja(Integer.parseInt(entrada.nextLine()));
                            break;
                        case "4":
                            sistema.editar(
                                    Integer.parseInt(entrada.nextLine()),
                                    entrada.nextLine());
                            break;
                        case "5":
                            System.out.println(sistema.lista);
                            break;
                        case "6":
                            sistema.solicitar(entrada.nextLine());
                            break;
                        case "7":
                            System.out.println(sistema.atender());
                            break;
                        case "8":
                            System.out.println(sistema.deshacer());
                            break;
                        case "9":
                            sistema.jerarquia().mostrar("");
                            break;
                        case "10":
                            mostrarRecorridos(sistema);
                            break;
                        case "11":
                            System.out.println(sistema.red.bfs(entrada.nextLine()));
                            break;
                        case "12":
                            System.out.println(sistema.red.dfs(entrada.nextLine()));
                            break;
                        case "13":
                            System.out.println(sistema.red.noAlcanzables(entrada.nextLine()));
                            break;
                        case "14":
                            sistema.red.eliminar(entrada.nextLine(), entrada.nextLine());
                            break;
                        case "15":
                            System.out.println(sistema.social.recomendar(entrada.nextLine()));
                            break;
                        case "16":
                            pruebas.Pruebas.main(new String[0]);
                            break;
                        case "17":
                            sistema.amistad(entrada.nextLine(), entrada.nextLine());
                            break;
                        default:
                            System.out.println("Opcion invalida");
                            break;
                    }
                } catch (RuntimeException exception) {
                    System.out.println("Error: " + exception.getMessage());
                }
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("             SIGAC-UTA");
        System.out.println("========================================");
        System.out.println(" 1  Alta");
        System.out.println(" 2  Buscar");
        System.out.println(" 3  Baja");
        System.out.println(" 4  Editar");
        System.out.println(" 5  Listar");
        System.out.println(" 6  Solicitar");
        System.out.println(" 7  Atender");
        System.out.println(" 8  Deshacer");
        System.out.println(" 9  Mostrar arbol");
        System.out.println("10  Recorridos ABB");
        System.out.println("11  BFS");
        System.out.println("12  DFS");
        System.out.println("13  No alcanzables");
        System.out.println("14  Eliminar arista");
        System.out.println("15  Recomendar");
        System.out.println("16  Ejecutar pruebas");
        System.out.println("17  Agregar amistad");
        System.out.println(" 0  Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private static void mostrarRecorridos(Sistema sistema) {
        for (String tipo : new String[]{"pre", "in", "post"}) {
            System.out.println(tipo + ": " + sistema.abb.recorrido(tipo));
        }
    }
}
