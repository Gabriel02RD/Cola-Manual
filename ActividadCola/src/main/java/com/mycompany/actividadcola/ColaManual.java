package com.mycompany.actividadcola;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author quint
 */


public class ColaManual {
    private Nodo frente;
    private Nodo fin;

    public ColaManual() {
        this.frente = null;
        this.fin = null;
    }

    // Método para saber si la fila no tiene nadie
    public boolean estaVacia() {
        return frente == null;
    }

    // Método para agregar a la fila
    public void encolar(Cliente c) {
        Nodo nuevo = new Nodo(c);
        if (estaVacia()) {
            frente = fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
    }

    // Método para sacar de la fila (el que te marca error)
    public Cliente desencolar() {
        if (estaVacia()) {
            return null;
        }
        Cliente aux = frente.cliente;
        frente = frente.siguiente;
        
        if (frente == null) {
            fin = null;
        }
        return aux;
    }
}