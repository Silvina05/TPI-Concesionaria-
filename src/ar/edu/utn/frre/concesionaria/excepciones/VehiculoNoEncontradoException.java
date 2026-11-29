package ar.edu.utn.frre.concesionaria.excepciones;

/* Se dispara cuando se solicita una operación sobre un vehículo específico
 (búsqueda, eliminación, visualización de ficha técnica o aplicación de descuento)
  y la patente provista no coincide con ninguna unidad existente en el stock.

Regla de Negocio: Informa con claridad a la capa de presentación que la unidad requerida no existe,
 permitiendo al operador corregir la matrícula ingresada sin interrumpir el flujo del sistema.
 Cumple con el Eje Técnico N° 6: "Manejo de Excepciones" */
public class VehiculoNoEncontradoException extends ConcesionariaException {

    /** Identificador de versión para serialización (lo usa Java al guardar y leer el archivo) */
    private static final long serialVersionUID = 1L;

    // Arma el mensaje automáticamente con la patente buscada.
    public VehiculoNoEncontradoException(String patente) {
        super("No se encontró ningún vehículo con la patente / identificador: '" + patente + "'.");
    }
}
