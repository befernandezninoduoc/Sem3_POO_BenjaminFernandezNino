package model;

import model.Excepciones.PersonaException;

/**
 * Se representa la dirección física de una persona en el sistema Salmontt.
 * Forma parte de una relación de composición con Persona.
 *
 * También se Valida que ciudad, calle y numeración no sean vacíos ni nulos.
 * Encapsulamiento
 * @author Benjamín Fernández-Niño
 * @version 1.0
 */
public class Direccion {
    private String ciudad;
    private String calle;
    private String numeracion;

    public Direccion(String ciudad, String calle, String numeracion) throws PersonaException {
        setCiudad(ciudad);
        setCalle(calle);
        setNumeracion(numeracion);
    }
    //Getters

    /**
     * Obtener la dirrecion
     * @return ciudad, calle y numeración
     */
    public String getCiudad() {
        return ciudad;}
    public String getCalle() {
        return calle;}
    public String getPais() {
        return numeracion;
    }

    //Setters con validación

    /**
     * Establece la ciudad, calle y numeración
     * @param ciudad, calle y numeración
     * @throws PersonaException si esque esta vacío alguno de los trés
     */
    public void setCiudad(String ciudad) throws PersonaException {
        if (ciudad == null || ciudad.trim().isEmpty())
            throw new PersonaException("Debe ingresar la ciudad");
        this.ciudad = ciudad.trim();
    }
    public void setCalle(String calle) throws PersonaException {
        if (calle == null || calle.trim().isEmpty())
            throw new PersonaException("Debe ingresar la calle");
        this.calle = calle.trim();
    }
    public void setNumeracion(String numeracion) throws PersonaException {
        if (numeracion == null || numeracion.trim().isEmpty())
            throw new PersonaException("Debe ingresar la numeración");
        this.numeracion = numeracion.trim();
    }

    /**
     * Representación legible de la dirección
     * @return ciudad, calle y numeración
     */
    @Override
    public String toString() {
        return ciudad + ", " + calle + " " + numeracion;
    }
}
