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
public class E512RellenarMatriz {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[][] matriz = new int[3][4];
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                matriz [i][j] = 10*i+j;
            }
        }
        for (int i = 0; i < 3; i++) {
            System.out.println(Arrays.toString(matriz[i]));
            
        }
    }    
}
