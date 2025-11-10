package model;

import model.Excepciones.PersonaException;

/**
 * Representa a cualquier persona vinculada a Salmontt.
 * Incluye nombre, edad y una dirección por composición.
 * Valida:
 * Nombre no vacío,  Edad entre 0 y 100 años y  Dirección no nula
 *
 * @author Benjamín Fernández-Niño
 * @version 1.0
 */
public class Persona {
    private String nombre;
    private int edad;
    private Direccion direccion;

    /**
     * Constructor completo con validación
     * @param nombre            nombre completo
     * @param edad              edad en años
     * @param direccion         Instancia válida
     * @throws PersonaException Excepcion por si un dato es inválido
     */
    public Persona(String nombre, int edad, Direccion direccion) throws PersonaException {
        setNombre(nombre);
        setEdad(edad);
        setDireccion(direccion);
    //Getters
    }
    public String getNombre() {
        return nombre;
    }
    public int getEdad() {
        return edad;
    }
    public Direccion getDireccion() {
        return direccion; }

    //Setters
    /**
     * Establece el nombre de forma obligatoria.
     * @param nombre de la persona
     * @throws PersonaException si esque esta vacío.
     */
    public void setNombre(String nombre) throws PersonaException {
      if (nombre == null || nombre.trim().isEmpty())
      throw new PersonaException("El nombre es obligatorio");
      this.nombre = nombre.trim();
    }

    /**
     * Establecer un rango de edad válido
     * @param edad en años
     * @throws PersonaException si esta fuera de rangos 0 - 100
     */
    public void setEdad(int edad) throws PersonaException {
        if (edad < 0 || edad > 100)
            throw new PersonaException("La edad debe estar entre 0 y 100 años");
        this.edad = edad;
    }

    /**
     * Asignar una dirección válida
     * @param direccion no nula
     * @throws PersonaException si es nula
     */
    public void setDireccion(Direccion direccion) throws PersonaException {
        if (direccion == null)
            throw new PersonaException("la direccion es obligatoria");
        this.direccion = direccion;
    }

    /**
     * Formato legible para consola
     * toString
     */
    @Override
    public String toString() {
    return "Nombre= " + nombre + ", Edad= " + edad + ", Dirección= " + direccion;
    }
}
