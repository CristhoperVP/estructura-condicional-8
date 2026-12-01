package ejercicio.n2.trabajo.pkg8;

import java.util.Scanner;

public class EjercicioN2Trabajo8 {
     public static void main(String[] args) {
       
         Scanner entrada = new 
Scanner (System.in);
         
         int edad;
         
         System.out.println("ingresa tu edad");
         edad = entrada.nextInt();
         
       if (edad >= 18){
        System.out.println("puede inglesar");
       }else{
        System.out.println("no puede ingresar");
             
       }
    
       entrada.close();
     }
    
}
