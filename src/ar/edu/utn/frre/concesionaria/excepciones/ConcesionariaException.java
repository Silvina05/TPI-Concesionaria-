package ar.edu.utn.frre.concesionaria.excepciones;

/*Excepción base del sistema. Todas las excepciones propias heredan de esta,
así se pueden atrapar todas juntas con un solo catch.
Hereda de Exception: es "checked", Java obliga a manejarla (try-catch o throws).
Cumple con el Eje Técnico N° 6: "Manejo de Excepciones" */
 
public class ConcesionariaException extends Exception {

    //Identificador de versión para serialización de la excepción (lo usa Java al guardar y leer el archivo)
    private static final long serialVersionUID = 1L;

    //Construye una excepción de concesionaria con un mensaje descriptivo del fallo.
    public ConcesionariaException(String mensaje) {
        super(mensaje);
    }

    //Construye una excepción de concesionaria envolviendo una causa raíz previa.
    //Permite el encadenamiento de excepciones (Exception Chaining).
    public ConcesionariaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

    /* =========================================================================
     * Modificación :"Cree una nueva excepción personalizada del negocio
     * (por ejemplo: CapacidadExcedidaException, PrecioInvalidoException o CupoMaximoException)"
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
