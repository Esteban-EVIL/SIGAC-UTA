package estructuras;

public class Grafo {

    private record Arista(String destino, int peso) {
    }

    private static class Vertice {
        String identificador;
        Lista<Arista> vecinos = new Lista<>();

        Vertice(String identificador) {
            this.identificador = identificador;
        }
    }

    private Lista<Vertice> vertices = new Lista<>();

    private Vertice buscarVertice(String identificador) {
        for (Vertice vertice : vertices) {
            if (vertice.identificador.equals(identificador)) {
                return vertice;
            }
        }
        throw new IllegalArgumentException(
                "Vertice inexistente: " + identificador);
    }

    public void agregar(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        for (Vertice vertice : vertices) {
            if (vertice.identificador.equals(identificador)) {
                throw new IllegalArgumentException("Duplicado");
            }
        }
        vertices.agregar(new Vertice(identificador));
    }

    public void conectar(String origen, String destino, int peso) {
        Vertice verticeOrigen = buscarVertice(origen);
        buscarVertice(destino);
        if (origen.equals(destino)
                || peso <= 0
                || vecinos(origen).contiene(destino)) {
            throw new IllegalArgumentException("Arista invalida");
        }
        verticeOrigen.vecinos.agregar(new Arista(destino, peso));
    }

    public void eliminar(String origen, String destino) {
        Vertice verticeOrigen = buscarVertice(origen);
        buscarVertice(destino);
        for (Arista arista : verticeOrigen.vecinos) {
            if (arista.destino.equals(destino)) {
                verticeOrigen.vecinos.eliminar(arista);
                return;
            }
        }
    }

    public Lista<String> vecinos(String identificador) {
        Lista<String> resultados = new Lista<>();
        for (Arista arista : buscarVertice(identificador).vecinos) {
            resultados.agregar(arista.destino);
        }
        return resultados;
    }

    public Lista<String> bfs(String origen) {
        buscarVertice(origen);
        Lista<String> cola = new Lista<>();
        Lista<String> visitados = new Lista<>();
        cola.agregar(origen);
        visitados.agregar(origen);

        String actual;
        while ((actual = cola.sacar()) != null) {
            for (String vecino : vecinos(actual)) {
                if (!visitados.contiene(vecino)) {
                    visitados.agregar(vecino);
                    cola.agregar(vecino);
                }
            }
        }
        return visitados;
    }

    public Lista<String> dfs(String origen) {
        Lista<String> visitados = new Lista<>();
        recorrerDfs(origen, visitados);
        return visitados;
    }

    private void recorrerDfs(
            String identificador,
            Lista<String> visitados) {
        visitados.agregar(identificador);
        for (String vecino : vecinos(identificador)) {
            if (!visitados.contiene(vecino)) {
                recorrerDfs(vecino, visitados);
            }
        }
    }

    public Lista<String> noAlcanzables(String origen) {
        Lista<String> alcanzables = bfs(origen);
        Lista<String> resultados = new Lista<>();
        for (Vertice vertice : vertices) {
            if (!alcanzables.contiene(vertice.identificador)) {
                resultados.agregar(vertice.identificador);
            }
        }
        return resultados;
    }

    public void eliminarVertice(String identificador) {
        Vertice vertice = buscarVertice(identificador);
        for (Vertice otro : vertices) {
            eliminar(otro.identificador, identificador);
        }
        vertices.eliminar(vertice);
    }

    public String recomendar(String identificador) {
        Lista<String> directos = vecinos(identificador);
        Lista<String> candidatos = new Lista<>();

        for (String directo : directos) {
            for (String candidato : vecinos(directo)) {
                if (!candidato.equals(identificador)
                        && !directos.contiene(candidato)
                        && !candidatos.contiene(candidato)) {
                    candidatos.agregar(candidato);
                }
            }
        }

        String resultado = "";
        while (true) {
            String mejor = null;
            int mayorCoincidencia = 0;
            for (String candidato : candidatos) {
                int coincidencias = 0;
                for (String directo : directos) {
                    if (vecinos(directo).contiene(candidato)) {
                        coincidencias++;
                    }
                }
                if (coincidencias > mayorCoincidencia) {
                    mayorCoincidencia = coincidencias;
                    mejor = candidato;
                }
            }
            if (mejor == null) {
                return resultado;
            }

            resultado += (resultado.isEmpty() ? "" : ", ")
                    + mejor + " (" + mayorCoincidencia + ")";
            candidatos.eliminar(mejor);
        }
    }
}
