package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Sistema de control de ascenso de personas");

        Scanner leerTeclado = new Scanner(System.in);

        Integer pesoUsuarios;
        Integer alturaUsuarios;

        System.out.println("Cuanto pesan cinto personas");
        pesoUsuarios=leerTeclado.nextInt();

        System.out.println("Cuanto miden cinco personas");
        alturaUsuarios=leerTeclado.nextInt();

        if (pesoUsuarios<150){
            System.out.println("sigue tu destino gracias");
        }else {
            System.out.println("lo siento, no puedes pasar");
        }


    }
}