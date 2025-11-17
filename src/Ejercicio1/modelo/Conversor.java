/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio1.modelo;

/**
 *
 * @author Alumno
 */

public class Conversor {
    public double celsiusAFahrenheit(double gradosCelsius) {
        return gradosCelsius * 9.0 / 5.0 + 32.0;
    }

    public double fahrenheitACelsius(double gradosFahrenheit) {
        return (gradosFahrenheit - 32.0) * 5.0 / 9.0;
    }
}

