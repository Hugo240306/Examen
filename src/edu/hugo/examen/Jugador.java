package edu.hugo.examen;

public class Jugador extends Profesional {
    private Posicion posicion;

    public Jugador(String nombre, int salarioBase, Posicion posicion) {
        super(nombre, salarioBase);
        this.posicion = posicion;
    }

    public Jugador(Posicion posicion) {
        this.posicion = posicion;
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    @Override
    public String toString() {
        return "Jugador{" +
                "posicion=" + posicion +
                '}';
    }


}

