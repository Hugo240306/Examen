package edu.hugo.examen;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Profesional> plantillas = new ArrayList<>();

        Jugador jugador1 = new Jugador("Messi",2000,Posicion.DELANTERO);
        Jugador jugador2 = new Jugador("Yeremay",500,Posicion.DELANTERO);
        Jugador jugador3 = new Jugador("Bale",800,Posicion.DELANTERO);
        Jugador jugador4 = new Jugador("Neymar",1500,Posicion.DELANTERO);


        boolean bandera=true;

        while (bandera){
            switch (sc.nextLine()){
                case "1. CONTRATAR JUGADOR":
                    System.out.println("Dime Nombre del Jugador, su salario base y su posicion");
                    break;
                    case "2. CONTRATAR CUERPO TÉCNICO":
                        System.out.println("Dime Nombre del técnico, su salario base y su profesión");
                        break;
                        case "3. DESPEDIR PROFESIONAL":
                            System.out.println("");
                            break;
                            case "4. VER NÍMINAS":
                                System.out.println("");
                                break;
                                case "5. Salir":
                                    System.out.println("");
                                    break;
                                    default:
                                        System.out.println("Lo introducido no es válido, pruebe de nuevo con números del 1 al 5.");


            }
        }


        }
    }

