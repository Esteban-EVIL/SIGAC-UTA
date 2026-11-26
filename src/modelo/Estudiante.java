package modelo;

public record Estudiante(int matricula, String nombre) {

    public Estudiante {
        if (matricula <= 0 || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Estudiante invalido");
        }
    }
}
