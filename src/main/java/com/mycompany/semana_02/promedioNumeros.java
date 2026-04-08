package com.mycompany.semana_02;

import java.util.Scanner;

public class promedioNumeros {
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
      
        System.out.print("Ingrese el primer número: ");
        double numero1 = sc.nextDouble();
        
        System.out.print("Ingrese el segundo número: ");
        double numero2 = sc.nextDouble();
        
        System.out.print("Ingrese el tercer número: ");
        double numero3 = sc.nextDouble();
        
        // Calcular el promedio: promedio = (n1 + n2 + n3) / 3
        double promedio = (numero1 + numero2 + numero3) / 3.0;
        
        // Mostrar resultados formateados a 2 decimales usando printf
        System.out.println("\n=== RESULTADO ===");
            System.out.println("El promedio de los numeros es:"+promedio);
       
    }
}
    
    

