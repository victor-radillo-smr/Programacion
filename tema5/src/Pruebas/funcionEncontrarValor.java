/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pruebas;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class funcionEncontrarValor {
    
    static void encontrarValor(int t[]){
        boolean control = false;
        boolean encontrado = false;
        Scanner sc = new Scanner(System.in);
        int valor = 0;
        System.out.print("Introduce un valor que quieras buscar en el array: ");
        
        do {            
            try {
              valor = sc.nextInt();
              control = true;
            } catch (InputMismatchException e) {
                System.out.print("ERROR. Esta es una array de números enteros porfavor introduce un número entero: ");
                sc.nextLine();
            }
             
        } while (!control);
       
        for (int i = 0 ; i <= t.length - 1 ; i++) {
            if (valor == t[i]) {
                System.out.println("La posicion " + i + " del array coincide con el valor " + valor);
                encontrado = true;
            }
        }
        if (!encontrado){
                System.out.println("No se ha encontrado el valor en el array.");
        }
            
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    int[]tabla = {1,2,3,4,5,6,7,8,9,10};
    
        encontrarValor(tabla);
        
    }
}
