/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enrollengine;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PersonalDataModule {

    private List<String> direcciones;
    private Random rand;

    public PersonalDataModule() {
        rand = new Random();
        direcciones = new ArrayList<>();
        generarCatalogoDirecciones();
    }

    private void generarCatalogoDirecciones() {
        for (int i = 1; i <= 1000; i++) {
            direcciones.add("Calle " + i + ", Colonia " + (char)(65 + (i % 26)) + ", CDMX");
        }
    }

    public int generarEdad(int semestre) {
        // Edad base entre 18 y 27 años
        int edad = 18 + rand.nextInt(10);
        // Asegurar coherencia con semestre
        if (semestre >= 5 && edad < 21) edad += 2;
        if (semestre >= 8 && edad < 23) edad += 3;
        return Math.min(edad, 27);
    }

    public String obtenerDireccionAleatoria() {
        return direcciones.get(rand.nextInt(direcciones.size()));
    }

    // Método de prueba
    public void generarEjemplo(int semestre) {
        System.out.println("Edad generada: " + generarEdad(semestre));
        System.out.println("Dirección: " + obtenerDireccionAleatoria());
    }
}