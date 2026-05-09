/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividadcola;
import java.util.Random; // Obligatorio 
public class ActividadCola {
public static void main(String[] args) {
        ColaManual fila = new ColaManual();
        Random azar = new Random(); // La "suerte" del banco
        int contador = 1;

        System.out.println("--- SIMULACION BANCARIA EN NETBEANS ---");

        // Un ciclo 'for' que representa 10 minutos de tiempo
        for (int minuto = 1; minuto <= 10; minuto++) {
            System.out.println("\n[Minuto " + minuto + "]");

            // 1. ¿Llega un cliente? (50% de probabilidad con nextBoolean)
            if (azar.nextBoolean()) {
                int t = azar.nextInt(4) + 1; // Tiempo de 1 a 4 minutos
                Cliente nuevo = new Cliente(contador++, t);
                fila.encolar(nuevo); // Lo metemos a la fila manual
                System.out.println(">>> Cliente #" + nuevo.id + " entro a la fila.");
            }

            // 2. Atender al que sigue
            if (!fila.estaVacia()) {
                Cliente atendido = fila.desencolar();
                System.out.println("<<< Atendiendo a Cliente #" + atendido.id);
            } else {
                System.out.println("... Ventanilla vacia.");
            }
        }
    }
}
