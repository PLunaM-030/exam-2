/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package examen2_25550696;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class Examen2_25550696 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int valor, valorp;
        //anyways... we need the user to give us a value and we will transform it into.. uh odd numbers.
        //repetir indefinidamente:
        do{
            System.out.println();
            System.out.println("Give us a number to build your half pyramid..");
            System.out.println("(Type 0 to cancel..)");
            valor = input.nextInt();
            
            System.out.println("Numeros par 2 a " + valor);
            for(int v = 2; v <= valor; v+=2){
                System.out.print(v + ",");}
System.out.println();
            for(int w = 2; w <= valor; w+=3){
                System.out.print(w + ",");}
System.out.println();
System.out.println();
            for(int i = 2; i <= valor; i++)
                {System.out.print("*");
                    System.out.println();
                for(int j = i; j <= valor; j++)
                {System.out.print("*");}   
                }

        }while(valor != 0);
        System.out.println("Goodbye!");
        
    }
    
}
