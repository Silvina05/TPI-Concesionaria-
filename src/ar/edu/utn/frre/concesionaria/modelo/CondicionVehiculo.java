package ar.edu.utn.frre.concesionaria.modelo;

/**
 * Enumerativo con Seguridad de Tipos: CondicionVehiculo
 * <p>
 * Define el estado de uso comercial de una unidad: si se trata de un vehículo
 * a estrenar sin rodaje (Nuevo / 0 Km) o de una unidad de reventa con rodaje previo (Usado).
 * </p>
 * <p>
 * Esta condición impacta directamente sobre las reglas de negocio de la concesionaria:
 * una unidad nueva no puede tener kilometraje mayor a cero y no sufre depreciaciones por uso;
 * mientras que una unidad usada exige registrar su kilometraje y aplica un factor de depreciación.
 * </p>
 * 
 * Cumple con el Eje Técnico N° 7: "Tipos Enumerativos (Enums)".
 */
public enum CondicionVehiculo {
    
    /** Unidad a estrenar sin rodaje previo (0 Km). */
    NUEVO("Nuevo (0 Km)"),
    
    /** Unidad con kilometraje previo acumulado. */
    USADO("Usado (con rodaje)");

    /** Etiqueta descriptiva para mostrar en interfaces y reportes. */
    private final String etiqueta;

    /**
     * Constructor privado del enum.
     * 
     * @param etiqueta Texto legible asociado a la condición.
     */
    CondicionVehiculo(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    /**
     * Retorna la etiqueta amigable de la condición.
     * 
     * @return Cadena con la descripción formal.
     */
    public String getEtiqueta() {
        return etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
