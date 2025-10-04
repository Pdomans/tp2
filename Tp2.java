/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tp2;
    
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
    
public class Tp2 {
Scanner entrada = new Scanner(System.in);
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
       /*System.out.println("ingrese un anio ");
                int anio=entrada.nextInt();
                
                if (anio % 4==0 && anio%100 !=0)   {
                    System.out.println("es viciesto ");
                    }else  {
                            System.out.println(" no es bisiesto");
                            }
            */
      // mayor (5,7,9);
      //edad();
       // System.out.println("el descuento es de :"+ descuento());
       // System.out.println(pares());
      // contador();
       // System.out.println(validador());
       // System.out.println( "el precio es "+calcularPrecioFinal(100,10,5));
       // arreglo();
       arreglorecu();
    }
                
       // definicion de  metodos 
    //ejercicio 2
     public static void  mayor (int x,int y,int z) {
            if (x>y && x>z) {
                System.out.println("el mayor es "+x);
                }else if (y<x && y>z) {
                    System.out.println("el mayor es "+y);
                }else{
                        System.out.println("el mayor es "+z);
                        }
                       
   
}
     // // ejercicio3 
     //no se usa el static porque no puedo acceder a la variable global escaner 
     public static void edad (){
         
         System.out.println("ingrese su edad ");
         Scanner entrada = new Scanner(System.in);       
         int edad=entrada.nextInt();
                
         if (edad<12 ) {
             System.out.println("niño");
                
         }
          if (edad>12 && edad<17 ) {
             System.out.println("adolecente");
                
         }      
          
          if (edad>18 && edad <59 ) {
             System.out.println("adulto");
                
         }
          if (edad>60 ) {
             System.out.println("adulto mayor");
                
         }
                
     }
        
        
     // ejercicio 4
     public static  double descuento (){
     Scanner entrada = new Scanner(System.in);    
     
     double a=0.10; double b=0.15; double c=0.20; double x; String categoria; double total ; 
         
         System.out.println("ingrese un precio");
         x=entrada.nextInt();
         entrada.nextLine();
         System.out.println("ingrese un descuento puede ser a, b o c ");
         categoria=entrada.nextLine();
         
          double respuesta= switch (categoria){
             
             case "a" -> 0.10;
             case "b" -> 0.15;
            case "c" -> 0.20;
            default  -> 0.0;
         
         };
         
         System.out.println("el precio es "+x);
         return   x*respuesta;
         
     }    
         
     
     
     
     public static int pares(){
     Scanner entrada = new Scanner(System.in);   
     int x=9; int resultado=0; 
     
     while (x !=0){
        
         if (x%2 ==0) {
         resultado=resultado+x;
         System.out.println("ingrese un numero para seguir sumando o 0 para salir ");
         x=entrada.nextInt();    
         }
         
          System.out.println("ingrese un numero para seguir sumando o 0 para salir ");
         x=entrada.nextInt();    
   
     }
     
     
     
     return resultado;
     
     
     }
     
     public static void contador (){
     Scanner entrada = new Scanner(System.in);   
      int x=0; int y=0 ; int z=0; 
         for (int i = 0; i < 10; i++) {
             
             System.out.println("ingrese un numero ");
             int num =entrada.nextInt();
             if (num >0){
                 x=x+1;
             }
             else if (num<0) {
                   y=y+1;  
                     }else{
                 z=z+1;
             }
             
             
         }
     
     
         System.out.println(" numeros mayores a 0 :"+x +"numeros menores a 0 : "+y+"y numeros = a 0 :"+z);
     
     }
     
     
     
     
     public static int validador() {
    Scanner entrada = new Scanner(System.in);
    int nota;
    do {
        System.out.print("Ingrese una nota (0-10): ");
        nota = entrada.nextInt();
    } while (nota < 0 || nota > 10);
    return nota;
     
     
     }
     
     
     
     
     public static double calcularPrecioFinal(double precio ,double impuesto,double descuento){
      double preciofinal=0; 
      
      preciofinal=precio+(precio*impuesto)-(precio*descuento);
      preciofinal=precio+(precio/impuesto)-(precio/descuento);
     
     return preciofinal;
     }
     
     
     
     
     
     
     
     
     //12
     public static void arreglo(){
        int [] x=new int [10];
        
        for (int i = 0; i < x.length; i++) {
        x[i] = ThreadLocalRandom.current().nextInt(0, 10); 
}
         //   for (int i = 0; i < x.length; i++) {
         int idx = 0;
         for (int i : x){  
         System.out.println("x[" + idx + "] = " + x[idx]);
         idx=idx+1;
}      
         x[9]=100;
         System.out.println("--------------------------------");
         int idx2 = 0;
        for (int i : x){  
         System.out.println("x[" +  idx2 + "] = " + x[idx2]);
         idx2=idx2+1;
     
     
        }
        }
     
     
     
     
     
     //13
     
     public static void arreglorecu(){

         int [] x=new int[10];
         for (int i = 0; i < x.length; i++) {
            x[i] = ThreadLocalRandom.current().nextInt(0, 10);    
         }

     
     for (int i = 0; i < x.length; i++) {
        x[i] = ThreadLocalRandom.current().nextInt(0, 10); 
          
     Rec(x,1);
     }

     
     
     
}
       

  
   public static void Rec(int[] x, int i) {
        if (i >= x.length) return;                     
        System.out.println("Precio: $" + x[i]);
        Rec(x, i + 1);                         
    }


public static void modificarPrecio(double[] x, int indice, double nuevo) {
        if (indice < 0 || indice >= x.length) {
            System.out.println("Índice inválido: " + indice);
            return;
        }
        x[indice] = nuevo;
    }
}


                

    

     




     