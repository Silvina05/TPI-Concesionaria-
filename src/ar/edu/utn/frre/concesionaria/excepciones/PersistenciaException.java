package ar.edu.utn.frre.concesionaria.excepciones;

/**
 * Excepción Comprobada: PersistenciaException
 * <p>
 * Señala anomalías críticas ocurridas durante las operaciones de lectura o escritura
 * en el soporte físico de almacenamiento (archivos binarios en disco con Serialización).
 * </p>
 * 
 * <h3>Características y Manejo:</h3>
 * <ul>
 *   <li>Encapsula excepciones de bajo nivel de la biblioteca de I/O de Java (como {@link java.io.IOException}
 *       o {@link java.lang.ClassNotFoundException}), evitando que detalles técnicos de bajo nivel
 *       se filtren a las capas superiores.</li>
 *   <li>Utiliza el patrón de encadenamiento de excepciones (Exception Wrapping) almacenando
 *       la excepción causante original para facilitar diagnósticos y depuración.</li>
 * </ul>
 * 
 * Cumple con los Ejes Técnicos N° 6 ("Manejo de Excepciones") y N° 11 ("Persistencia de Datos").
 */
public class PersistenciaException extends ConcesionariaException {

    /** Identificador de versión para serialización. */
    private static final long serialVersionUID = 1L;

    /**
     * Construye una excepción de persistencia indicando el error descriptivo.
     * 
     * @param mensaje Detalle del fallo en la persistencia.
     */
    public PersistenciaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye una excepción de persistencia con un mensaje explicativo y la causa original de I/O.
     * 
     * @param mensaje Explicación del fallo.
     * @param causa Excepción original capturada (ej: IOException).
     */
    public PersistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
