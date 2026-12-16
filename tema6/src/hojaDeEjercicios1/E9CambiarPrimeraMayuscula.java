/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hojaDeEjercicios1;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Alumno
 */

/*
Nivel 2) Escribe un programa que:
○ Solicite al usuario un texto que contenga varias palabras separadas por espacios.

○ Extraiga la primera y última palabra del texto leído (ignorando los caracteres blancos del
principio y final de la cadena). Pista: puedes usar split() para hacer esto.

○ Cambie la primera letra de cada palabra extraída a mayúscula, utilizando el método static
String capitalizarPrimeraLetra(String palabra), que recibe una cadena y la devuelve con la
primera letra en mayúsculas. Pista: utiliza una combinación de substring() y toUpperCase().

*/
public class E9CambiarPrimeraMayuscula {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Introduce la primera cadena: ");
        String cadena = sc.nextLine();

        String[] palabras = cadena.split(" ");
        System.out.println(Arrays.toString(palabras));
        
        String primera = palabras [1];
        String ultima = palabras [palabras.length];
    }
}
