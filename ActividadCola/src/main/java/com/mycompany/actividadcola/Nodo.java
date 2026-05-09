package com.mycompany.actividadcola;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author quint
 */
class Nodo {
    Cliente cliente; // El cliente que está sentado en este nodo
    Nodo siguiente;  // El "brazo" que señala al siguiente asiento en la fila

    public Nodo(Cliente cliente) {
        this.cliente = cliente;
        this.siguiente = null; // Al principio, no hay nadie detrás
    }
}


