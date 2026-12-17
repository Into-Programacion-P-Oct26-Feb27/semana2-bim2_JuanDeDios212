/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete1;

/**
 *
 * @author reroes
 */
public class Ejemplo09 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java

        // Se declara un arreglo de tipo double, llamado promedios
        double[] promedios = {8.1, 9, 9.5, 10, 9.9};
        String[] estudiantes = {"Luis", "Ana", "Mónica", "José", "Juan"};
        String[] carrera = {"Computación", "Derecho", "Psicologia",
            "Nutrición", "Arquitectura"};
        String[] ciclo = {"Ciclo1", "Ciclo3", "Ciclo7", "Ciclo4", "Ciclo2"};
        String mensajeFinal = ""; // variable que acumula un reporte final
        // Se hace uso del ciclo repetitivo for para recorrer los arreglos
        // y presentar los valore de las posiciones

        for (int i = 0; i < promedios.length; i++) { // estudiantes.length 
            mensajeFinal = String.format("%sEstudiante:%s "
                    + "- Carrera: %s - Ciclo: %s - promedio: %.4f\n",
                    mensajeFinal,
                    estudiantes[i].toUpperCase(),
                    carrera[i].toUpperCase(),
                    ciclo[i].toUpperCase(),
                    promedios[i]);
        }

        System.out.printf("%s\n", mensajeFinal);
        /*
        
        Estudiante:LUIS - promedio: 8,1000
        Estudiante:ANA - promedio: 9,0000   
        Estudiante:MÓNICA - promedio: 9,5000
        Estudiante:JOSÉ - promedio: 10,0000
        Estudiante:JUAN - promedio: 9,9000
         */
    }

}
