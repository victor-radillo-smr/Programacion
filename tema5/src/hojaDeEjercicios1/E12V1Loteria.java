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
public class E12V1Loteria {
    
    static int numeroAciertos(int tDes[], int tOrd[]){
        int contador =0;
        
        for (int i = 0; i <= tDes.length -1; i++) {
            for (int j = 0; j < tOrd.length -1 ; j++) {
                if (tDes[i] == tOrd[j]) {
                    contador ++;
                }
            }
        }
        return contador;
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] premio = new int[6];
        int [] voleto = new int[6];
        boolean control = false;
        int num = 0;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Introduce los números de tu voleto de la primitiva para ver cuantos números  has acertado.");
        
        do {            
            try {
                for (int i = 0; i <= voleto.length - 1; i++) {
                    System.out.print("Introduce el " + (i+1) + "º número de tu voleto: ");
                    num = sc.nextInt();
                    while (num<0 || num> 99) {
                        if (num<0) {
                            System.out.print("Los digitos del número de la primitiva no pueden ser negativos porfavor introduce un número positivo: ");
                            num = sc.nextInt();
                        } else {
                            System.out.print("Los digitos del número de la primitiva no puede ser más de dos digitos porfavor introduce un valor valido: ");
                            num = sc.nextInt();
                        }
                    }
                    voleto[i]= num;
                    premio[i]=(int)(Math.random()*100);
                    control = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("ERROR. El valor introducido no es un número entero.");
                sc.nextLine();
            }
        } while (!control);
        
        System.out.println(Arrays.toString(voleto));
        System.out.println(Arrays.toString(premio));
        
        int resultado = numeroAciertos(voleto, premio);
        System.out.println("El número de aciertos que tuviste fue de " + resultado + " números");
        
        //Estube pensando en como hacer que no se repitan los números tanto en el voleto como en el premio pero 
        //no se como hacer que los números de la primitiva no se puedan repetir.
        
    }
}
