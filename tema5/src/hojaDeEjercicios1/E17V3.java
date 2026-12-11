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
public class E17V3 {
/* Implementar la siguiente funci�n: 
static int[] sinRepetidos(int[] t) 
que devuelve una tabla como la recibida por par�metro pero eliminando
totalmente de la tabla cualquier elemento que est� repetido.
Debe utilizar el m�todo copyOf para ir construyendo el array sin los elementos repetidos.
Ejemplo de ejecuci�n:   tabla inicial: [1, 7, 2, 3, 2, 7, 0, 7, 1, 3, 4, 2, 3, 5]
                        tabla sin repetidos: [0, 4, 5]
*/
 static int[] conRepetidos(){
  int[] t = new int[0];
  boolean control = false;
  Scanner sc = new Scanner(System.in);
  
  while (!control){
    try{
      System.out.print("Porfavor introduce la longitud que quieres que tenga nuestro array: ");
      int longitud = sc.nextInt();
      t = new int [longitud];
      control = true;
    }catch (InputMismatchException e){
      System.out.println("ERROR la longitud del array debe de ser un número entero.");
      sc.nextLine();
    }catch (NegativeArraySizeException e){
      System.out.println("ERROR la longitud de un array no puede ser negativa. ");
      sc.nextLine();
    }
  }
  
    for (int i = 0 ; i < t.length ; i ++){
        control = false;
        while (!control){
            try{
                System.out.print("Porfavor introduce el dato número "+ (i+1) + " del array: ");
                int num = sc.nextInt(); 
                t[i] = num ;
                control = true;
            }catch (InputMismatchException e){
            System.out.println("ERROR los componentes del array deben de ser números enteros.");
            sc.nextLine();
            }
        }
   }
 return t;
}

   //  Devuelve true si el elemento num aparece m�s de una vez en el array t[]
 static boolean repetido (int[] t, int num) {
       int cont=0; // almacena el n�mero de veces que aparece el elemento en la tabla

       for (int i=0; i<t.length && cont<=1; i++) {//para cuando encuentra 2 ocurrencias del n�mero
            if (t[i] == num) cont++;
        }
        return cont>1; // si cont es mayor que 1 el elemento est� repetido (aparece m�s de una vez)
   }
   
 // Solo a?ade al nuevo array sinrep[] los valores que aparecen una �nica vez en toda la tabla inicial.  
 static int[] sinRepetidos(int[] t) {
      int sinrep[] = new int[0]; 

      for (int elemento : t) {
          if (!repetido(t, elemento)) {
            sinrep = Arrays.copyOf(sinrep, sinrep.length + 1); // a?ado un elemento a la tabla
            sinrep[sinrep.length - 1] = elemento; // incluyo el valor en el �ltimo elemento de la tabla (el que acabo de a?adir)
          }

      }
      return sinrep;
   }
 public static void main(String[] args) {
      int sin[], con[];
      con = conRepetidos();
      sin = sinRepetidos(con);
      System.out.println("Con:" + Arrays.toString(con));
      System.out.println("Sin:" + Arrays.toString(sin));
   }

  }