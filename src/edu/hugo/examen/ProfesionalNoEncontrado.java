package edu.hugo.examen;

public class ProfesionalNoEncontrado extends RuntimeException {
    public ProfesionalNoEncontrado(String message) {
        super("ProfesionalNoEncontrado: " + message);
    }
}
