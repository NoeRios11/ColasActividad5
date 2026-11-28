/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.colas;

/**
 *
 * @author RIOS
 */
public class NodoCola {
    private int dato;
    private NodoCola siguiente;

    // inicializamos el nodo con un dato y sin enlace siguiente
    public NodoCola(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    // creamos un segundo constructor por si queremos enlazar desde el inicio
    public NodoCola(int dato, NodoCola siguiente) {
        this.dato = dato;
        this.siguiente = siguiente;
    }

    // regresamos el valor guardado en el nodo
    public int getDato() {
        return dato;
    }

    // modificamos el valor guardado en el nodo
    public void setDato(int dato) {
        this.dato = dato;
    }

    // regresamos la referencia al nodo que sigue en la fila
    public NodoCola getSiguiente() {
        return siguiente;
    }

    // asignamos cual sera el nodo que sigue en la fila
    public void setSiguiente(NodoCola siguiente) {
        this.siguiente = siguiente;
    }
    
}
