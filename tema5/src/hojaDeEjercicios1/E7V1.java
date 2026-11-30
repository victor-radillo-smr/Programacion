/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hojaDeEjercicios1;
/**
 *
 * @author Alumno
 */
public class E7V1 {
    
    /**
     * Funcion que recorre un array y devuelve el número máximo.
     * @param t array el cual se va a recorrer para seleccionar el máximo. 
     * @return devuelve el valor máximo.
     */
    static int maximo(int t[]){
        int num = t[0];
        
        for (int i = 0 ; i<= t.length -1 ; i ++){
            if (num < t[i]) {
               num = t[i];    
            }
        }
        return num;
    }
    
    /**
     * Funcion que recorre un array y devuelve el número mínimo.
     * @param t array el cual se va a recorrer para seleccionar el mínimo. 
     * @return devuelve el valor mínimo.
     */
    static int minimo(int t[]){
        int num = t[0];
        
        for (int i = 0 ; i<= t.length -1 ; i ++){
            if (num > t[i]) {
               num = t[i];    
            }
        }
        return num;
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

        int max = maximo(tabla);
        int min = minimo(tabla);
                
        System.out.print("Este seria nuestro array: ");
        for (int i = 0 ; i<= tabla.length -1 ; i ++) {
            if (i == tabla.length -1) {
                System.out.println(tabla[i] + ".");
            }else{
                System.out.print(tabla[i] + ", ");
            }
        }           
        System.out.println("Este es el valor máximo del array: " + max);
        System.out.println("Este es el valor mínimo del array: " + min);
    }
}
