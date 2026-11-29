package ar.edu.utn.frre.concesionaria.modelo;

/**
 * Enumerativo con Seguridad de Tipos: TipoCarroceria
 * <p>
 * Representa la tipología estructural y de diseño exterior de la carrocería
 * de automóviles y camionetas.
 * </p>
 * 
 * Cumple con el Eje Técnico N° 7: "Tipos Enumerativos (Enums)".
 */
public enum TipoCarroceria {
    
    /** Vehículo de tres volúmenes con baúl separado del habitáculo. */
    SEDAN("Sedán"),
    
    /** Vehículo de dos volúmenes con portón trasero integrado. */
    HATCHBACK("Hatchback"),
    
    /** Vehículo utilitario deportivo con mayor despeje del suelo. */
    SUV("SUV / Crossover"),
    
    /** Vehículo con plataforma o caja de carga abierta. */
    PICKUP("Pick-up"),
    
    /** Vehículo deportivo o de dos puertas con techo rígido bajo. */
    COUPE("Coupé");

    /** Denominación formal del tipo de carrocería. */
    private final String nombre;

    /**
     * Constructor del enum para almacenar el nombre descriptivo.
     * 
     * @param nombre Nombre formal legible.
     */
    TipoCarroceria(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Retorna el nombre descriptivo de la carrocería.
     * 
     * @return Nombre legible de la carrocería.
     */
    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
