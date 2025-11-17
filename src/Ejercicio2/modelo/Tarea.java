/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio2.modelo;

/**
 *
 * @author Martin
 */
public class Tarea {
    private String descripcion;
    private boolean finalizada;

    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.finalizada = false; // al crearse, arranca como NO completada
    }

    public String getNombre() {
        return descripcion;
    }

    public boolean isCompletada() {
        return finalizada;
    }

    public void setCompletada(boolean finalizada) {
        this.finalizada = finalizada;
    }

    @Override
    public String toString() {
        // Esto es lo que ve el JList
        return (finalizada ? "[✔] " : "[ ] ") + descripcion;
    }
}
