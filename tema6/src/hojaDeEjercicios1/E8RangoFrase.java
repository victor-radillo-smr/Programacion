/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hojaDeEjercicios1;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class E8RangoFrase {
    public static String leerFrase(Scanner sc){
        System.out.print("Ingresa una frase: ");
        String mensaje = sc.nextLine();
        
        while (mensaje.length() = 0 || mensaje [0] = " " ) { 
            System.err.print("ERROR. La frase no puede estar vacia ni contener solo espacios porfavor introduce una frase: ");
            mensaje = sc.nextLine();
        }
        return mensaje;
    }
    public static int leerPosicionSimple(Scanner sc, int longitud, String mensaje){
        boolean condicion = false;
        int inicio, fin;
        while (!condicion) {           
            try {
                System.out.print("Ingresa Desde el caracter que quieras que se lea tu frase: ");
                inicio = sc.nextInt();
            } catch (InputMismatchException e) {
                System.err.print("ERROR. El dato introfucido no es un entero porfavor introduce con un entero por que caracter quieres que empieze a leer el programa: ");
            }
        }
    }
    public static int[] leerRango(Scanner sc, int longitud){
        
    }
    public static void mostrarRestoFrase(String frase, int inicio){
        
    }
    public static void mostrarSegmento(String frase, int inicio, int fin){
        
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase = leerFrase(sc);
        
        int longitud = frase.length();
        leerPosicionSimple(sc, longitud, frase);
        sc.close();
    } 
}
