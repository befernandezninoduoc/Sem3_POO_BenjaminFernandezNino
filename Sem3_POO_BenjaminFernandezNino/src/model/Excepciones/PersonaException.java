package model.Excepciones;
/**
 * Excepción personalizada para errores de validación en el dominio de personas.
 * Se lanza cuando los datos no cumplen con las reglas de negocio de Salmontt.
 *
 * @author Benjamín Fernández-Niño
 * @version 1.0
 */
public class PersonaException extends Exception {
    /**
     * Es una nueva excepción con el mensaje especificado.
     * @param message el detalle del error
     */
    public PersonaException(String message) {
        super(message);
    }
}
