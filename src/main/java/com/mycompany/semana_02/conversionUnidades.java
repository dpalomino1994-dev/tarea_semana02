package com.mycompany.semana_02;

import java.util.Scanner;

public class conversionUnidades {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el peso en kilogramos: ");
        double kilogramos = sc.nextDouble();

        final double KG_A_LIBRAS = 2.20462;

        double libras = kilogramos * KG_A_LIBRAS;

        System.out.printf("El peso %.2f kg equivale a %.2f libras%n", kilogramos, libras);

    }
}

    

