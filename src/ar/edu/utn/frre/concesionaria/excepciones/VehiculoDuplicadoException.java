package ar.edu.utn.frre.concesionaria.excepciones;

/* Se lanza al registrar un vehículo cuya patente ya existe.
 En la concesionaria, la chapa patente representa el identificador único físico de cada rodado.
 No se admiten dos unidades con la misma patente en el stock activo.
 Cumple con el Eje Técnico N° 6: "Manejo de Excepciones" */
public class VehiculoDuplicadoException extends ConcesionariaException {

    /** Identificador de versión para serialización (lo usa Java al guardar y leer el archivo) */
    private static final long serialVersionUID = 1L;

    //// Arma el mensaje automáticamente con la patente repetida
    public VehiculoDuplicadoException(String patente) {
        super("Ya existe un vehículo registrado con la patente / identificador: '" + patente + "'.");
    }
}
