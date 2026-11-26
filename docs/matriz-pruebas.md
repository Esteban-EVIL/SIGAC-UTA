# Matriz de pruebas
| Caso | Tipo | Esperado | Resultado automatizado |
|---|---|---|---|
| Inorden inicial | Normal | 20,30,40,50,60,70,80 | OK |
| Baja 30 | Normal | 20,40,50,60,70,80 | OK |
| FIFO | Normal | S1,S2,S3 | OK |
| LIFO | Normal | Revertir alta 90 y baja 30 | OK |
| BFS PC1 | Normal | PC1,SW1,PC3,SRV1,PC2 | OK |
| DFS PC1 | Normal | PC1,SW1,SRV1,PC2,PC3 | OK |
| PC4 aislado | Extremo | PC4 | OK |
| Recomendar Ana | Normal | Diego (2), Elena (1) | OK |
| Eliminar SW1→SRV1 | Normal | SRV1,PC2,PC4 no alcanzables | OK |
| Alta duplicada | Erróneo | Rechazo | OK |
| Cola, pila y ABB vacíos | Extremo | Sin excepción | OK |

Salida real de ejecución: resultados.txt. Añadir capturas propias de terminal y menú en docs/capturas antes de entregar.
