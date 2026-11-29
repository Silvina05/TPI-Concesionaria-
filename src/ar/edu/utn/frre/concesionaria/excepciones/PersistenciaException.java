package ar.edu.utn.frre.concesionaria.excepciones;

/* Se lanza cuando falla algo al leer o guardar el archivo.
Cumple con los Ejes Técnicos N° 6 ("Manejo de Excepciones") y N° 11 ("Persistencia de Datos").*/
public class PersistenciaException extends ConcesionariaException {

    /** Identificador de versión para serialización (lo usa Java al guardar y leer el archivo). */
    private static final long serialVersionUID = 1L;

    /* Construye una excepción de persistencia indicando el error descriptivo.*/
    public PersistenciaException(String mensaje) {
        super(mensaje);
    }

    /* Construye una excepción de persistencia con un mensaje explicativo y la causa original del error */
    public PersistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
