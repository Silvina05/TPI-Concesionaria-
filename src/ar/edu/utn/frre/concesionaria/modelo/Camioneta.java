package ar.edu.utn.frre.concesionaria.modelo;

/*Clase hija de Vehiculo (herencia): representa una camioneta.
Reutiliza todo lo de Vehiculo y agrega la capacidad de carga y si es 4x4.
Completa los métodos abstractos con sus propias reglas (polimorfismo).

Conceptos POO aplicados:
 Herencia (extends):Hereda el estado general del vehículo y delega
     en {@code super(...)} la inicialización de atributos comunes.
Polimorfismo (Override):Implementa {@link #calcularImpuestoCategoria()}
     estableciendo un arancel promocional del 8% (por ser vehículo productivo/comercial)
     más un adicional fijo de verificación si cuenta con tracción integral 4x4.
Encapsulamiento: Métodos accesores y mutadores para los atributos propios.

 ¿Es un POJO o un JavaBean?Es tanto un POJO como un JavaBean:
Es un POJO: Objeto Java sin dependencias de frameworks externos.
Es un JavaBean:Cumple la especificación JavaBean al ser serializable (heredado de {@link Vehiculo}),
        poseer constructor por defecto {@code public Camioneta()}, atributos privados ({@code capacidadCargaKg}, {@code es4x4})
        y métodos getters y setters públicos.

Cumple con el Eje Técnico N° 4: "Herencia y Polimorfismo".*/
public class Camioneta extends Vehiculo {

    /** Identificador de versión para serialización. */
    private static final long serialVersionUID = 1L;

    // =========================================================================
    // ATRIBUTOS ESPECÍFICOS DE LA SUBCLASE
    // =========================================================================
    
    /** Capacidad máxima admisible de carga en la caja/plataforma expresada en kilogramos. */
    private Double capacidadCargaKg;
    
    /** Indica si la unidad cuenta con tracción en las cuatro ruedas (4x4) o simple (4x2). */
    // true si tiene tracción 4x4, false si es simple (4x2).
    private Boolean es4x4;

    /* =========================================================================
     * Modificación/ejemplo: agregar un atributo específico a Camioneta (por ejemplo: tieneGanchoRemolque,
     tipoCabina (Simple/Doble), o potenciaHp), solo descomentar las líneas indicadas:
     ========================================================================= */
    // private Boolean tieneGanchoRemolque; // Descomentar en Modificación

    
    /* Constructor por defecto sin argumentos (JavaBean).
     Setea el tipo de vehículo en CAMIONETA y asigna valores estándar por defecto.*/
    public Camioneta() {
        super();
        this.setTipo(TipoVehiculo.CAMIONETA);
        this.capacidadCargaKg = 1000.0;
        this.es4x4 = false;
        // this.tieneGanchoRemolque = false; // Descomentar en Modificación
    }

    /*Constructor con todos los datos.
   Los datos generales se pasan a Vehiculo con super(...) y los propios se guardan acá. */
    public Camioneta(String patente, String marca, String modelo, Integer anio,
                     String color, Double precioBase, CondicionVehiculo condicion,
                     Integer kilometraje, Double capacidadCargaKg, Boolean es4x4
                     /* , Boolean tieneGanchoRemolque */) { // Descomentar parámetro en Modificación
        super(patente, marca, modelo, anio, color, precioBase, condicion, kilometraje, TipoVehiculo.CAMIONETA);
        this.capacidadCargaKg = capacidadCargaKg;
        this.es4x4 = es4x4;
        // this.tieneGanchoRemolque = tieneGanchoRemolque; // Descomentar en Modificación
    }

    // =========================================================================
    // SOBREESCRITURA POLIMÓRFICA (EJE 4)
    //MÉTODOS QUE COMPLETAN LOS ABSTRACTOS DE VEHICULO 
    // =========================================================================

    // Impuesto de una camioneta: 8% del precio base, más $50.000 fijos si es 4x4.
    @Override
    public double calcularImpuestoCategoria() {
        // Las camionetas tienen un arancel reducido del 8% por considerarse vehículo productivo
        double arancel = getPrecioBase() * 0.08;
        // Si cuenta con tracción integral 4x4, se añade un plus de certificación mecánica
        if (Boolean.TRUE.equals(this.es4x4)) {
            arancel += 50000.0;
        }
        return arancel;
    }

    /*Construye una ficha técnica formateada con los datos específicos de camioneta.
      @return Cadena formateada para su impresión en pantalla */
    @Override
    public String mostrarFichaTecnica() {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("        FICHA TÉCNICA - CAMIONETA       \n");
        sb.append("========================================\n");
        sb.append("Patente:         ").append(getPatente()).append("\n");
        sb.append("Marca y Modelo:  ").append(getMarca()).append(" ").append(getModelo()).append("\n");
        sb.append("Año:             ").append(getAnio()).append("\n");
        sb.append("Color:           ").append(getColor()).append("\n");
        sb.append("Condición:       ").append(getCondicion().getEtiqueta()).append("\n");
        sb.append("Kilometraje:     ").append(getKilometraje()).append(" km\n");
        sb.append("Cap. Carga:      ").append(capacidadCargaKg != null ? capacidadCargaKg : 0.0).append(" kg\n");
        sb.append("Tracción:        ").append(Boolean.TRUE.equals(es4x4) ? "Tracción 4x4 Integral" : "Tracción Simple 4x2").append("\n");
        // sb.append("Gancho Remolque: ").append(Boolean.TRUE.equals(tieneGanchoRemolque) ? "SÍ" : "NO").append("\n"); // Descomentar en Modificación
        sb.append("Precio Base:     $").append(getPrecioBase()).append("\n");
        sb.append("Arancel Cat.:    $").append(calcularImpuestoCategoria()).append("\n");
        sb.append("PRECIO FINAL:    $").append(calcularPrecioFinal()).append("\n");
        sb.append("========================================");
        return sb.toString();
    }

     /* Representación textual de la camioneta complementada con carga y tracción.
         @return Cadena informativa del utilitario.*/
    @Override
    public String toString() {
        return super.toString() + " | Carga: " + capacidadCargaKg + " kg | 4x4: " +
               (Boolean.TRUE.equals(es4x4) ? "SÍ" : "NO")
               /* + (tieneGanchoRemolque != null ? " | Gancho: " + (tieneGanchoRemolque ? "SÍ" : "NO") : "") */; // Descomentar en Modificación
    }

    // =========================================================================
    // GETTERS Y SETTERS (leer y modificar los atributos)
    // =========================================================================

    public Double getCapacidadCargaKg() {
        return capacidadCargaKg;
    }

    public void setCapacidadCargaKg(Double capacidadCargaKg) {
        this.capacidadCargaKg = capacidadCargaKg;
    }

    public Boolean getEs4x4() {
        return es4x4;
    }

    public void setEs4x4(Boolean es4x4) {
        this.es4x4 = es4x4;
    }

    /* =========================================================================
     * Modificación: Getters y Setters del atributo nuevo en Camioneta (si es solicitado)
     * ========================================================================= */
    // public Boolean getTieneGanchoRemolque() {
    //     return tieneGanchoRemolque;
    // }
    //
    // public void setTieneGanchoRemolque(Boolean tieneGanchoRemolque) {
    //     this.tieneGanchoRemolque = tieneGanchoRemolque;
    // }
}
