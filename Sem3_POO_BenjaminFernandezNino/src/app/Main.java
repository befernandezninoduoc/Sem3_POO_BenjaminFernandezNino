package app;

import model.Direccion;
import model.Empleado;
import model.Excepciones.PersonaException;
import model.Persona;

/**
 * Clase principal del sistema Salmontt.
 * Uso de composición, herencia, encapsulamiento y manejo de excepciones.
 *
 * @author Benjamín Fernández-Niño
 * @version 1.0
 */
public class Main {

    /**
     * Punto de entrada del programa.
     * Crea instancias válidas e inválidas para probar el sistema.
     *
     */
    public static void main(String[] args) {
        System.out.println("**=== SISTEMA SALMONTT - PRUEBA DE FUNCIONALIDAD ===**\n");

        probarCasosExitosos();
        probarCasosFallidos();


    }

    /**
     * Prueba creación exitosa de objetos.
     */
    private static void probarCasosExitosos() {
        try {
            // Crear dirección
            Direccion dir1 = new Direccion("Santiago", "Los Artistas", "11560");
            Direccion dir2 = new Direccion("Santiago", "Los Escritores", "11500");

            // Crear persona
            Persona persona = new Persona("Matías Fernández", 26, dir1);
            System.out.println("Persona creada: " + persona);

            // Crear empleado
            Empleado empleado = new Empleado("Lya Morales", 35, dir2, "Jefe de Planta", "Recursos Humanos");
             System.out.println("Empleado creado: " + empleado);

        } catch (PersonaException e) {
            System.err.println("Error inesperado: " + e.getMessage());
        }
    }

    /**
     * Prueba casos de error intencionales.
     */
    private static void probarCasosFallidos() {
        System.out.println("\n--- PRUEBAS DE ERRORES ---");

        // Caso 1: Nombre vacío
        try {
            new Persona("", 25, new Direccion("Puerto Montt", "Calle", "1"));
        } catch (PersonaException e) {
            System.err.println("Nombre vacío: " + e.getMessage());
        }

        // Caso 2: Edad inválida
        try {
            new Persona("Pedro", -5, new Direccion("Puerto Montt", "Calle", "1"));
        } catch (PersonaException e) {
            System.err.println("Edad inválida: " + e.getMessage());
        }

        // Caso 3: Dirección nula
        try {
            new Persona("Carlos", 40, null);
        } catch (PersonaException e) {
            System.err.println("Dirección nula: " + e.getMessage());
        }

        // Caso 4: Cargo vacío en empleado
        try {
            Direccion dir = new Direccion("Puerto Montt", "Calle", "1");
            new Empleado("María", 30, dir, "", "Producción");
        } catch (PersonaException e) {
            System.err.println("Cargo vacío: " + e.getMessage());
        }

    }
}