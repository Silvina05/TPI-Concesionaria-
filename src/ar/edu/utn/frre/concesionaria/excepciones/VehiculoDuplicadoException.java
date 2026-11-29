package ar.edu.utn.frre.concesionaria.excepciones;

/**
 * Excepción Comprobada: VehiculoDuplicadoException
 * <p>
 * Se dispara cuando se intenta registrar un nuevo vehículo en el sistema cuya patente
 * o clave unívoca ya se encuentra presente en el inventario de la concesionaria.
 * </p>
 * 
 * <h3>Regla de Negocio:</h3>
 * <p>
 * En la concesionaria, la chapa patente representa el identificador único físico de cada rodado.
 * No se admiten dos unidades con la misma patente en el stock activo.
 * </p>
 * 
 * Cumple con el Eje Técnico N° 6: "Manejo de Excepciones".
 */
public class VehiculoDuplicadoException extends ConcesionariaException {

    /** Identificador de versión para serialización. */
    private static final long serialVersionUID = 1L;

    /**
     * Construye la excepción formateando automáticamente el mensaje de error con la patente duplicada.
     * 
     * @param patente Identificador de patente que causó la colisión.
     */
    public VehiculoDuplicadoException(String patente) {
        super("Ya existe un vehículo registrado con la patente / identificador: '" + patente + "'.");
    }
}
