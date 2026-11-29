package ar.edu.utn.frre.concesionaria.excepciones;

/* Se lanza cuando un dato ingresado no es válido
(patente corta, año fuera de rango, precio negativo, etc.)
 Cumple con el Eje Técnico N° 6: "Manejo de Excepciones". */

public class DatoInvalidoException extends ConcesionariaException {

    /* Identificador de versión para serialización (lo usa Java al guardar y leer el archivo) */
    private static final long serialVersionUID = 1L;

    /* Construye una nueva excepción de dato inválido con el mensaje de error especificado. */
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }

    /* =========================================================================
     * Modificación: una excepción más específica ( (por ejemplo: AnioInvalidoException)
     * ========================================================================= */
    // public static class AnioInvalidoException extends DatoInvalidoException {
    //     private static final long serialVersionUID = 1L;
    //     public AnioInvalidoException(int anio) {
    //         super("El año " + anio + " es inválido. Debe situarse entre 1980 y el año en curso.");
    //     }
    // }
}
