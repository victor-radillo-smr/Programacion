/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hojaDeEjercicios1;

import java.util.Arrays;

/**
 *
 * @author Alumno
 */
public class E16ComparacionDeNotas {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] notasEvaluacion1 = {7,8,6,9,5};
        int[] notasEvaluacion2 = {7,8,6,9,5};
        int[] notasEvaluacion3 = {5,9,6,8,7};
        
        System.out.println("Esta es la comparacion de dos arrays usando el operador ==: ");
        boolean iguales = notasEvaluacion1 == notasEvaluacion2;
        System.out.println( iguales);
        System.out.println(" ");
        
        System.out.println("Esta es la comparacion de dos arrays usando Arrays.equals(): ");
        System.out.println(Arrays.equals(notasEvaluacion1,notasEvaluacion2));
        System.out.println(" ");
        
        System.out.println("Esta es la comparacion de dos arrays usando Arrays.equals() despues de haber cambiado un digito del segundo array: ");
        notasEvaluacion2 [0] = 4;
        System.out.println(Arrays.equals(notasEvaluacion1,notasEvaluacion2));
        System.out.println(" ");
        
        System.out.println("Esta es la comparacion de dos arrays usando Arrays.equals() despues de haber cambiado un digito del segundo array: ");
        System.out.println(Arrays.equals(notasEvaluacion3,notasEvaluacion2));
        System.out.println(" ");
        
        System.out.println("Esta es la comparacion de dos arrays usando Arrays.equals() despues de haber cambiado un digito del segundo array: ");
        System.out.println(Arrays.equals(notasEvaluacion1,notasEvaluacion3));
        System.out.println(" ");
        
        System.out.println("Conclusion: para comparar dos arrays se debe hacer con Arrays.equals() ya que usar el operador == solo te devuelve si estan en la mismaposicion en memoria o no.");
                System.out.println("Tambien tenemos que teneren cuenta que si los 2 arrays no estan igual (mismos datos, longitud y ordenados) Arrays.equals() devolvera false.");
    }
}
