package ar.edu.utn.frre.concesionaria.modelo;

/**
 * Enumerativo con Seguridad de Tipos: EstiloMoto
 * <p>
 * Clasifica los distintos formatos y estilos de diseño de las motocicletas
 * comercializadas en el inventario.
 * </p>
 * 
 * Cumple con el Eje Técnico N° 7: "Tipos Enumerativos (Enums)".
 */
public enum EstiloMoto {
    
    /** Motocicletas de altas prestaciones aerodinámicas y velocidad. */
    DEPORTIVA("Deportiva / Sport"),
    
    /** Motocicletas de paseo con posición relajada y horquilla lanzada. */
    CUSTOM("Custom / Chopper"),
    
    /** Motocicletas urbanas con plataforma de apoyo para pies y transmisión automática. */
    SCOOTER("Scooter"),
    
    /** Motocicletas preparadas para caminos no pavimentados y todo terreno. */
    ENDURO("Enduro / Cross"),
    
    /** Motocicletas de diseño descubierto para uso diario en ciudad. */
    NAKED("Naked / Urbana");

    /** Denominación formal del estilo. */
    private final String estilo;

    /**
     * Constructor del enum para almacenar el estilo de moto.
     * 
     * @param estilo Nombre legible del estilo.
     */
    EstiloMoto(String estilo) {
        this.estilo = estilo;
    }

    /**
     * Retorna el nombre legible del estilo de la motocicleta.
     * 
     * @return Nombre formal del estilo.
     */
    public String getEstilo() {
        return estilo;
    }

    @Override
    public String toString() {
        return estilo;
    }
}
