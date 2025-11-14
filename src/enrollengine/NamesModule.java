/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enrollengine;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class NamesModule {

    private List<String> nombres;
    private List<String> apellidos;
    private Random rand;

    public NamesModule() {
        nombres = new ArrayList<>();
        apellidos = new ArrayList<>();
        rand = new Random();
        inicializarListas();
    }

    private void inicializarListas() {
        // 50 nombres
        String[] baseNombres = {"Ana", "Luis", "Carlos", "María", "Fernando", "Lucía", "José", "Paola", "Jorge", "Elena",
                                "Miguel", "Sara", "Daniel", "Andrea", "Sofía", "Raúl", "Emilio", "Carmen", "Diego", "Julia",
                                "Valeria", "David", "Alejandro", "Patricia", "Ricardo", "Laura", "Eduardo", "Isabel", "Iván",
                                "Mónica", "Pablo", "Claudia", "Rosa", "Tomás", "Silvia", "César", "Luz", "Manuel", "Beatriz",
                                "Álvaro", "Nora", "Óscar", "Gabriela", "Hugo", "Verónica", "Rafael", "Inés", "Rubén", "Teresa", "Arturo"};
        for (String n : baseNombres) nombres.add(n);

        // 50 apellidos
        String[] baseApellidos = {"García", "López", "Martínez", "Pérez", "González", "Rodríguez", "Hernández", "Ramírez",
                                  "Flores", "Torres", "Sánchez", "Díaz", "Cruz", "Reyes", "Morales", "Ortiz", "Gutierrez",
                                  "Castro", "Mendoza", "Jiménez", "Ramos", "Aguilar", "Romero", "Herrera", "Vargas",
                                  "Chávez", "Domínguez", "Velázquez", "Méndez", "Santos", "Navarro", "Cortés", "Delgado",
                                  "Rojas", "Espinoza", "Suárez", "Valdez", "Campos", "Miranda", "Pineda", "Salazar", "Montes",
                                  "Vega", "Serrano", "Solís", "Rivas", "Cabrera", "Fuentes", "Mejía", "Carrillo"};
        for (String a : baseApellidos) apellidos.add(a);
    }

    public String generarNombreCompleto() {
        String nombre;
        // 20% con dos nombres, 80% con uno
        if (rand.nextInt(100) < 20) {
            nombre = nombres.get(rand.nextInt(nombres.size())) + " " +
                     nombres.get(rand.nextInt(nombres.size()));
        } else {
            nombre = nombres.get(rand.nextInt(nombres.size()));
        }

        String apellido1 = apellidos.get(rand.nextInt(apellidos.size()));
        String apellido2 = apellidos.get(rand.nextInt(apellidos.size()));

        return nombre + " " + apellido1 + " " + apellido2;
    }

    // Método para probar generación de nombres
    public void generarEjemplo(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            System.out.println((i+1) + ". " + generarNombreCompleto());
        }
    }
}