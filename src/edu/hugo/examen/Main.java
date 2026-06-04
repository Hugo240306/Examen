package edu.hugo.examen;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);



        ArrayList<Profesional> plantillas = new ArrayList<>();

        Jugador jugador1 = new Jugador("Messi", 4500, Posicion.DELANTERO);
        Jugador jugador2 = new Jugador("Noubi", 2000, Posicion.DEFENSA);
        Jugador jugador3 = new Jugador("Joan García", 3000, Posicion.PORTERO);
        Jugador jugador4 = new Jugador("Modric", 4000, Posicion.CENTROCAMPISTA);

        Tecnico tecnico1 = new Tecnico("Hansi Flick", 2000, "Entrenador");
        Tecnico tecnico2 = new Tecnico("Bordalás", 1000, "Entrenador");
        Tecnico tecnico3 = new Tecnico("Lucas", 500, "Médico");
        Tecnico tecnico4 = new Tecnico("Hugo", 300, "Fisio");

        plantillas.add(jugador1);
        plantillas.add(jugador2);
        plantillas.add(jugador3);
        plantillas.add(jugador4);
        plantillas.add(tecnico1);
        plantillas.add(tecnico2);
        plantillas.add(tecnico3);
        plantillas.add(tecnico4);

        System.out.println(Arrays.toString(plantillas.toArray()));


       boolean bandera=true;

        while (bandera){
            switch (sc.nextLine()){
                case "1. CONTRATAR JUGADOR":
                    System.out.println("Dime Nombre del Jugador, su salario base y su posicion");
                    try{
                        Profesional.getNombre().equals(sc.nextLine());
                            plantillas.add(jugador1);
                            System.out.println("Jugador : " + Profesional + "incorporado a la plantilla");
                    }
                        catch(ProfesionalNoEncontrado ex){
                        System.err.println(ex.getMessage());
                        }
                    bandera=false;
                    case "2. CONTRATAR CUERPO TÉCNICO":
                        System.out.println("Dime Nombre del técnico, su salario base y su profesión");
                        try{
                            Profesional.getNombre().equals(sc.nextLine());
                            plantillas.add(jugador1);
                            System.out.println( Profesional + "incorporado a la plantilla");
                        }
                        catch(ProfesionalNoEncontrado ex){
                            System.err.println(ex.getMessage());
                        }
                        bandera=false;
                        case "3. DESPEDIR PROFESIONAL":
                            try{

                            }
                            catch(ProfesionalNoEncontrado ex){
                                System.err.println(ex.getMessage());
                            }
                            bandera=false;
                            case "4. VER NÍMINAS":
                                System.out.println("");
                                bandera=false;
                                case "5. Salir":
                                    System.out.println("");
                                    bandera=false;
                                    default:
                                        System.out.println("Lo introducido no es válido, pruebe de nuevo con números del 1 al 5.");


            }
        }



    }
}

