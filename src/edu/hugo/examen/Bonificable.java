package edu.hugo.examen;

public interface Bonificable {
        double PLUS_SALARIAL_TECNICO = 200.0;

        double plusSalarialJugador = 0;

    public class plusSalarialJugador implements Bonificable {
        double plusSalarialJugador;
        Jugador jugador;
        public plusSalarialJugador(Jugador jugador) {
            plusSalarialJugador = jugador.getSalarioBase()*0.1;
        }








        }

    }

