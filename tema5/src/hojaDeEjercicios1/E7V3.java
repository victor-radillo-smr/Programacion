/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hojaDeEjercicios1;
/**
 *
 * @author Alumno
 */
public class E7V3 {
    
    /**
     * Funcion que recorre un array y almacena el número máximo y mínimo los almacena en un array distinto el cual se devuelve a main.
     * @param t array el cual se va a recorrer para seleccionar el máximo y el mínimo. 
     * @return array creado con el valor máximo y mínimo.
     */
    static int[] maximo_minimo(int t[]){
        int max = t[0];
        int min = t[0];
        
        for (int i = 0 ; i<= t.length -1 ; i ++){
            if (max < t[i]) {
               max = t[i];    
            }
            if (min > t[i]) {
               min = t[i];  
            }
        }
        int[] max_min = {max, min};
            
        return max_min;
    }

    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] tabla = new int [15];
        int num;
            
        System.out.println("Este es un array de 15 números enteros en el cual se devolvera el valor máximo y mínimo ingresado por el usuario");

                for (int i = 0 ; i<= tabla.length -1 ; i ++) {
                    num = (int) (Math.random()*100)+1; 
                    tabla [i] = num;
                }

        int[] resultado = maximo_minimo(tabla);
                
        System.out.print("Este seria nuestro array: ");
        for (int i = 0 ; i<= tabla.length -1 ; i ++) {
            if (i == tabla.length -1) {
                System.out.println(tabla[i] + ".");
            }else{
                System.out.print(tabla[i] + ", ");
            }
        }           
        System.out.println("Este es el valor máximo del array: " + resultado [0]);
        System.out.println("Este es el valor mínimo del array: " + resultado [1]);
    }
}
