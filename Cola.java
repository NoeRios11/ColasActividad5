/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.colas;

/**
 *
 * @author RIOS
 */
public class Cola {
    private NodoCola frente;
    private NodoCola finalCola;
    private int tamanio;

    // empezamos nuestra cola vacia con frente y final en null
    public Cola() {
        this.frente = null;
        this.finalCola = null;
        this.tamanio = 0;
    }

    // checamos si la cola no tiene elementos
    public boolean isEmpty() {
        return frente == null;
    }

    // regresamos cuantos elementos hay formados en la cola
    public int getTamanio() {
        return tamanio;
    }

    // validamos que haya elementos antes de sacar o consultar el frente
    private void validarNoVacia() {
        if (isEmpty()) {
            throw new IllegalStateException("la cola esta vacia");
        }
    }

    // encolamos un nuevo elemento al final de la fila
    public void enqueue(int valor) {
        NodoCola nuevo = new NodoCola(valor);
        if (isEmpty()) {
            frente = nuevo;
        } else {
            finalCola.setSiguiente(nuevo);
        }
        finalCola = nuevo;
        tamanio++;
    }

    // desencolamos y regresamos el primer elemento que llego al frente
    public int dequeue() {
        validarNoVacia();
        int valor = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null) {
            finalCola = null;
        }
        tamanio--;
        return valor;
    }

    // consultamos quien esta en el frente sin sacarlo de la cola
    public int peek() {
        validarNoVacia();
        return frente.getDato();
    }

    // recorremos y mostramos todos los elementos desde el frente hasta el final
    public void mostrarCola() {
        if (isEmpty()) {
            System.out.println("la cola esta vacia");
            return;
        }
        NodoCola actual = frente;
        System.out.print("frente -> ");
        while (actual != null) {
            System.out.print(actual.getDato() + " -> ");
            actual = actual.getSiguiente();
        }
        System.out.println("final");
    }
    
}
