package ar.edu.utn.frre.concesionaria.excepciones;

/**
 * Excepción Comprobada: DatoInvalidoException
 * <p>
 * Se dispara cuando los datos ingresados por el usuario o provistos a una entidad
 * no cumplen con las reglas de negocio establecidas en el dominio
 * (por ejemplo: precio base menor o igual a cero, año de fabricación fuera del rango
 * válido 1980-2027, patente con formato insuficiente o kilometraje incoherente con la condición).
 * </p>
 * 
 * <h3>Características:</h3>
 * <ul>
 *   <li>Hereda de {@link ConcesionariaException}, integrándose a la jerarquía checked del sistema.</li>
 *   <li>Permite separar las fallas de validación de negocio de los errores de persistencia o duplicación.</li>
 * </ul>
 * 
 * Cumple con el Eje Técnico N° 6: "Manejo de Excepciones".
 */
public class DatoInvalidoException extends ConcesionariaException {

    /** Identificador de versión para serialización. */
    private static final long serialVersionUID = 1L;

    /**
     * Construye una nueva excepción de dato inválido con el mensaje de error especificado.
     * 
     * @param mensaje Explicación del motivo por el cual el dato viola las reglas del negocio.
     */
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }

    /* =========================================================================
     * Modificación:
     * Si solicitan especializar esta excepción (por ejemplo: AnioInvalidoException),
     * solo descomentar el siguiente bloque:
     * ========================================================================= */
    // public static class AnioInvalidoException extends DatoInvalidoException {
    //     private static final long serialVersionUID = 1L;
    //     public AnioInvalidoException(int anio) {
    //         super("El año " + anio + " es inválido. Debe situarse entre 1980 y el año en curso.");
    //     }
    // }
}
