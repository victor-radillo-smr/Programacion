/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hojaDeEjercicios1;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class E9Copia {
    
    static int[] copiaArray (int[] arrayOrigen, int numElemArray){
        int[] copia = new int [arrayOrigen.length];
        
        
        for (int i = 0; i < numElemArray ; i++) {
            copia[i] = arrayOrigen[i]; 
        }
        return copia;
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] tabla_original = {1,2,3,4,5,6,7,8,9,10,11,12};
        int posicion = 0;
        boolean control = false;
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Introduce del 1 al " + tabla_original.length + " las posiciones que quieres copiar del array: ");
        
        do {            
            try {
                posicion = sc.nextInt();
                
                if (posicion < 1) {
                    System.out.print("ERROR. Por favor introduce un entero mayor o igual que 1: ");
                } else if (posicion > tabla_original.length) {
                    System.out.print("ERROR. El valor tiene que ser menor o igual que " + tabla_original.length + ". Introduce un valor válido: ");
                } else {                
                    control = true;
                }
                
            } catch (InputMismatchException e) {
                System.out.print("ERROR. El valor introducido tiene que ser un entero porfavor introduce un valor valido: ");
                sc.nextLine();
            }
            
        } while (!control);
        
        int[] tabla_copiada = copiaArray(tabla_original, posicion);
        System.out.println(Arrays.toString(tabla_original));
        System.out.println(Arrays.toString(tabla_copiada));
    }
}
