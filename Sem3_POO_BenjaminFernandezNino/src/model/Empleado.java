package model;

import model.Excepciones.PersonaException;

/**
 * Representa a un empleado de Salmontt.
 * Extiende a la clase Persona agregando cargo y departamento.
 *
 * @author Benjamín Fernández-Niño
 * @version 1.0
 */
public class Empleado extends Persona {
    private String cargo;
    private String departamento;

    /**
     * Crea un empleado con todos sus datos
     *
     * @param nombre            Nombre completo
     * @param edad              Edad
     * @param direccion         Direccion real
     * @param cargo             Puesto de trabajo
     * @param departamento      Area de la empresa
     * @throws PersonaException Si algún dato es inválido
     */
    public Empleado(String nombre, int edad, Direccion direccion, String cargo, String departamento) throws PersonaException {
        super(nombre, edad, direccion);  //super se usa en herencia, llama al constructor de la clase padre
        setCargo(cargo);
        setDepartamento(departamento);
    }

    //Getters

    /**@return  el cargo del empleado */
    public String getCargo() {
        return cargo;
    }

    /** @return el departamento del empleado */
    public String getDepartamento() {
        return departamento;
    }

    // Setters con validación

    /**
     * Establece el cargo del empleado
     * @param cargo nombre del cargo
     * @throws PersonaException si está vacio.
     */
    public void setCargo(String cargo) throws PersonaException {
        if (cargo == null || cargo.trim().isEmpty())
            throw new PersonaException("El Cargo es obligatorio");
        this.cargo = cargo.trim();
    }

    /**
     * Establece el departamento del empleado
     * @param departamento área de trabajo
     * @throws PersonaException si está vacío
     */
    public void setDepartamento(String departamento) throws PersonaException {
        if (departamento == null || departamento.trim().isEmpty())
            throw new PersonaException("El Departamento es obligatorio");
        this.departamento = departamento.trim();
    }

    /**
     * Muestra todos los datos del empleado.
     */
    @Override
    public String toString() {
    return "Nombre= " + getNombre() + ", Edad= " + getEdad() + ", Dirección= " + getDireccion() +
    ", Cargo= " + cargo + ", Departamento= " + departamento + ".";
    }
}