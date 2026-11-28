/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.colas;
import java.util.Scanner;

/**
 *
 * @author RIOS
 */
public class MainCola {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Cola cola = new Cola();
        int opcion = 0;

        // repetimos el menu hasta que decidamos salir con 6
        do {
            System.out.println();
            System.out.println("MENU DE NUESTRA COLA");
            System.out.println("=========================================");
            System.out.println("  1 encolar dato enqueue");
            System.out.println("  2 desencolar dato dequeue");
            System.out.println("  3 ver el frente peek");
            System.out.println("  4 checar si esta vacia");
            System.out.println("  5 ver tamanio y mostrar cola");
            System.out.println("  6 salir");
            System.out.print("elige una opcion: ");
            opcion = teclado.nextInt();

            System.out.println();

            switch (opcion) {
                case 1:
                    // pedimos el numero y lo formamos al final de la cola
                    System.out.print("ingresa el numero a encolar: ");
                    int dato = teclado.nextInt();
                    cola.enqueue(dato);
                    System.out.println("dato encolado correctamente");
                    break;

                case 2:
                    // intentamos sacar el dato del frente controlando si esta vacia
                    try {
                        int eliminado = cola.dequeue();
                        System.out.println("elemento desencolado: " + eliminado);
                    } catch (IllegalStateException e) {
                        System.out.println("error: " + e.getMessage());
                    }
                    break;

                case 3:
                    // consultamos el frente sin sacarlo de la cola
                    try {
                        System.out.println("el frente actual es: " + cola.peek());
                    } catch (IllegalStateException e) {
                        System.out.println("error: " + e.getMessage());
                    }
                    break;

                case 4:
                    // usamos un if basico para indicar si tiene elementos o no
                    if (cola.isEmpty()) {
                        System.out.println("la cola esta vacia");
                    } else {
                        System.out.println("la cola si tiene elementos");
                    }
                    break;

                case 5:
                    // mostramos el total y toda la fila desde el frente al final
                    System.out.println("tamanio actual: " + cola.getTamanio());
                    cola.mostrarCola();
                    break;

                case 6:
                    System.out.println("cerramos el programa");
                    break;

                default:
                    System.out.println("opcion no valida intenta de nuevo");
            }

        } while (opcion != 6);

        teclado.close();
    }
    
}
