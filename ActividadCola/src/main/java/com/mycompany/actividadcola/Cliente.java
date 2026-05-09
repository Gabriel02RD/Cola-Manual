package com.mycompany.actividadcola;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author quint
 */
public class Cliente {
    int id;               // Su número de turno (1, 2, 3...)
    int tiempoAtencion;   // Cuánto tiempo (minutos) tardará el cajero con él

    // El CONSTRUCTOR: Sirve para crear al cliente con sus datos de una vez
    public Cliente(int id, int tiempoAtencion) {
        this.id = id;
        this.tiempoAtencion = tiempoAtencion;
    }
}
