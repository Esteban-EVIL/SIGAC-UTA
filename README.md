# SIGAC-UTA
Proyecto integrador de Estructura de Datos. Requiere JDK 17 o superior.

## Ejecutar en PowerShell desde la carpeta del proyecto
```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out app.Main
java -cp out pruebas.Pruebas
```
El menú carga el caso obligatorio. Para opciones con parámetros, escriba cada dato en una línea: alta/editar: matrícula y nombre; buscar/baja: matrícula; BFS/DFS/no alcanzables: equipo; eliminar arista/amistad: dos identificadores; recomendar: nombre; solicitar: texto.

## Decisiones técnicas
Red de laboratorio dirigida, pesos positivos de ejemplo; vecinos en orden de inserción. Red social no dirigida mediante dos aristas. ABB elimina nodos con dos hijos mediante sucesor inorden. La jerarquía se reconstruye desde la lista actual. El historial revierte altas, bajas y ediciones, no solicitudes. Deshacer restaura los datos, no necesariamente la forma exacta del árbol.

## Complejidad
- Búsqueda vectorial: O(n).
- Búsqueda y eliminación ABB: O(h), peor caso O(n), árbol equilibrado O(log n).
- Inserción vectorial: O(1) amortizado; eliminación O(n).
- Encolar, desencolar, apilar y desapilar: O(1).
- BFS/DFS: esta implementación usa búsqueda lineal de vértices y visitados, por lo que su cota es O(V² + VE), no la cota clásica O(V+E) con índices eficientes.

Consultar docs para pruebas y contribuciones. Cada integrante debe revisar y aportar cambios propios verificables.
