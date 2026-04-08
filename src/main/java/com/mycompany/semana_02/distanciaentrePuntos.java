package com.mycompany.semana_02;

import java.util.Scanner;

public class distanciaentrePuntos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese x1: ");
        double x1 = sc.nextDouble();

        System.out.print("Ingrese y1: ");
        double y1 = sc.nextDouble();

        System.out.print("Ingrese x2: ");
        double x2 = sc.nextDouble();

        System.out.print("Ingrese y2: ");
        double y2 = sc.nextDouble();

        double distancia = Math.sqrt(
                Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2)
        );

        System.out.printf("Distancia entre (%.2f, %.2f) y (%.2f, %.2f): %.4f\n",
                x1, y1, x2, y2, distancia);

    }
}
