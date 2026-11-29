package ar.edu.utn.frre.concesionaria.excepciones;

/**
 * Excepción Comprobada: VehiculoNoEncontradoException
 * <p>
 * Se dispara cuando se solicita una operación sobre un vehículo específico
 * (búsqueda, eliminación, visualización de ficha técnica o aplicación de descuento)
 * y la patente provista no coincide con ninguna unidad existente en el stock.
 * </p>
 * 
 * <h3>Regla de Negocio:</h3>
 * <p>
 * Informa con claridad a la capa de presentación que la unidad requerida no existe,
 * permitiendo al operador corregir la matrícula ingresada sin interrumpir el flujo del sistema.
 * </p>
 * 
 * Cumple con el Eje Técnico N° 6: "Manejo de Excepciones".
 */
public class VehiculoNoEncontradoException extends ConcesionariaException {

    /** Identificador de versión para serialización. */
    private static final long serialVersionUID = 1L;

    /**
     * Construye la excepción formateando automáticamente el mensaje con la patente no hallada.
     * 
     * @param patente Identificador de patente buscado sin éxito.
     */
    public VehiculoNoEncontradoException(String patente) {
        super("No se encontró ningún vehículo con la patente / identificador: '" + patente + "'.");
    }
}
