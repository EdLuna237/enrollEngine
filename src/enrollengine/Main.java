/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package enrollengine;

/**
 *
 * @author Reid_
 */

public class Main {
    public static void main(String[] args) {

        NamesModule nombres = new NamesModule();
        PersonalDataModule datos = new PersonalDataModule();

        System.out.println("=== Generación de alumnos de prueba ===");
        for (int i = 0; i < 5; i++) {
            String nombre = nombres.generarNombreCompleto();
            int semestre = 1 + (int)(Math.random() * 10);
            int edad = datos.generarEdad(semestre);
            String direccion = datos.obtenerDireccionAleatoria();

            System.out.println("\nAlumno " + (i+1));
            System.out.println("Nombre: " + nombre);
            System.out.println("Semestre: " + semestre);
            System.out.println("Edad: " + edad);
            System.out.println("Dirección: " + direccion);
        }
    }
}