package ar.edu.utn.frre.concesionaria.excepciones;

/**
 * Excepción Base Comprobada (Checked Exception) del Sistema de Concesionaria.
 * <p>
 * Constituye la cúspide de la jerarquía de excepciones del dominio de negocio.
 * Todas las excepciones comerciales específicas (como {@link DatoInvalidoException},
 * {@link VehiculoDuplicadoException}, {@link VehiculoNoEncontradoException} y
 * {@link PersistenciaException}) heredan directa o indirectamente de esta clase.
 * </p>
 * 
 * <h3>Fundamentos Teóricos (Cátedra Programación II - java 3):</h3>
 * <ul>
 *   <li><b>Checked vs. Unchecked:</b> Al heredar de {@link java.lang.Exception} (y no de
 *       {@link java.lang.RuntimeException}), el compilador de Java exige explícitamente
 *       su captura mediante bloques {@code try-catch} o su propagación con la cláusula
 *       {@code throws} en la firma del método.</li>
 *   <li><b>Robustez de la Aplicación:</b> Obliga a que la capa de presentación capture
 *       los errores del negocio y muestre un mensaje amigable al usuario por consola,
 *       impidiendo que el programa termine abruptamente ante datos erróneos.</li>
 *   <li><b>Sobrecarga de Constructores:</b> Provee constructores con mensaje y con causa raíz
 *       (encadenamiento de excepciones) para preservar la trazabilidad original del error.</li>
 * </ul>
 * 
 * Cumple con el Eje Técnico N° 6: "Manejo de Excepciones".
 */
public class ConcesionariaException extends Exception {

    /** Identificador de versión para serialización de la excepción. */
    private static final long serialVersionUID = 1L;

    /**
     * Construye una excepción de concesionaria con un mensaje descriptivo del fallo.
     * 
     * @param mensaje Detalle explicativo legible del problema ocurrido.
     */
    public ConcesionariaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye una excepción de concesionaria envolviendo una causa raíz previa.
     * Permite el encadenamiento de excepciones (Exception Chaining).
     * 
     * @param mensaje Detalle explicativo de la situación anómala.
     * @param causa Excepción original de nivel inferior que originó el fallo.
     */
    public ConcesionariaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

    /* =========================================================================
     * Modificación:
     * Si el docente solicita: "Cree una nueva excepción personalizada del negocio
     * (por ejemplo: CapacidadExcedidaException, PrecioInvalidoException o CupoMaximoException)",
     * puedes descomentar una de las siguientes clases estáticas o crear una nueva clase:
     * ========================================================================= */

    // /**
    //  * Excepción lanzada cuando el stock alcanza el límite físico de almacenamiento.
    //  */
    // public static class CapacidadExcedidaException extends ConcesionariaException {
    //     private static final long serialVersionUID = 1L;
    //     public CapacidadExcedidaException(String mensaje) {
    //         super(mensaje);
    //     }
    // }

    // /**
    //  * Excepción lanzada cuando el valor económico ingresado viola topes comerciales.
    //  */
    // public static class PrecioInvalidoException extends DatoInvalidoException {
    //     private static final long serialVersionUID = 1L;
    //     public PrecioInvalidoException(String mensaje) {
    //         super(mensaje);
    //     }
    // }
}
