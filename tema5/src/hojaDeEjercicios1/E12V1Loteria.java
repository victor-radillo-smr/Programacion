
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
    /**
     * Con esta funcion contaremos el numero de numeros coincidentes en un boleto de primitiva con el número ganador.
     * @param tDes array de nuestro boleto.
     * @param tOrd array del boleto ganador.
     * @return devuelve cuantos aciertos hemos tenido en el boleto.
     */
    static int numeroAciertos(int tDes[], int tOrd[]){
        int contador =0;
        
        for (int i = 0; i <= tDes.length - 1; i++) {
            for (int j = 0; j < tOrd.length ; j++) {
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
        int [] boleto = new int[6];
        int num = 0;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Introduce los números de tu boleto de la primitiva para ver cuantos números  has acertado.");
        
        for (int i = 0; i <= boleto.length - 1; i++) {
            boolean control = false;
            while (!control){          
                try {
                    System.out.print("Introduce el " + (i+1) + "º número de tu voleto: ");
                    num = sc.nextInt();
                    while (num<1 || num> 49) {
                        if (num<1) {
                            System.out.print("Los digitos del número de la primitiva no pueden ser negativos porfavor introduce un número positivo: ");
                            num = sc.nextInt();
                        } else {
                            System.out.print("Los digitos del número de la primitiva no puede ser mayor que 49  porfavor introduce un número valido: ");
                            num = sc.nextInt();
                        }
                    }
                    boleto[i]= num;
                    premio[i]=(int)(Math.random()*49 + 1);
                    control = true;
                } catch (InputMismatchException e) {
                    System.out.println("ERROR. El valor introducido no es un número entero.");
                    sc.nextLine();
                }
            }
        }
        
        System.out.println(Arrays.toString(boleto));
        System.out.println(Arrays.toString(premio));
        
        int resultado = numeroAciertos(boleto, premio);
        System.out.println("El número de aciertos que tuviste fue de " + resultado + " números");
        
        //Estube pensando en como hacer que no se repitan los números tanto en el boleto como en el premio pero 
        //no se como hacer que los números de la primitiva no se puedan repetir.
        
    }
}
