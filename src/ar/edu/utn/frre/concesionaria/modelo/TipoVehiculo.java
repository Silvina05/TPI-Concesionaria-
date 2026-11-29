package ar.edu.utn.frre.concesionaria.modelo;

/**
 * Enumerativo con Seguridad de Tipos (Type-Safe Enum): TipoVehiculo
 * <p>
 * Representa las grandes categorías de vehículos comercializados por la concesionaria.
 * Evita el uso de cadenas "mágicas" o constantes enteras arbitrarias propensas a errores,
 * asegurando validación en tiempo de compilación.
 * </p>
 * 
 * Cumple con el Eje Técnico N° 7: "Tipos Enumerativos (Enums)".
 */
public enum TipoVehiculo {
    
    /** Segmento de vehículos de paseo particulares. */
    AUTO("Automóvil"),
    
    /** Segmento de vehículos utilitarios, pick-ups y transporte ligero. */
    CAMIONETA("Camioneta / Utilitario"),
    
    /** Segmento de motovehículos y unidades de dos ruedas. */
    MOTO("Motocicleta");

    /** Descripción legible amigable para su visualización al usuario. */
    private final String descripcion;

    /**
     * Constructor privado del enum para asociar la etiqueta descriptiva.
     * 
     * @param descripcion Nombre legible del tipo de vehículo.
     */
    TipoVehiculo(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la descripción legible del tipo de vehículo.
     * 
     * @return Cadena descriptiva asociada.
     */
    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
