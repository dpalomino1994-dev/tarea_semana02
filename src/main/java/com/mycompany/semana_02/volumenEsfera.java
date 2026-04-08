package com.mycompany.semana_02;

import java.util.Scanner;

public class volumenEsfera {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el radio de la esfera: ");
        double radio = sc.nextDouble();

        double volumen = (4.0 / 3.0) * Math.PI * Math.pow(radio, 3);

        System.out.printf("El volumen de la esfera es: %.3f\n", volumen);

    }
}
