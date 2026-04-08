package com.mycompany.semana_02;

import java.util.Scanner;

public class perimetroRectangulo {

    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Ingrese la longitud del rectángulo: ");
            double longitud = sc.nextDouble();

            System.out.print("Ingrese la anchura del rectángulo: ");
            double anchura = sc.nextDouble();

            double perimetro = 2 * (longitud + anchura);
            
            System.out.println("El perímetro del rectángulo es:"+ perimetro);

        }
    }


