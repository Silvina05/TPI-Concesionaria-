package ar.edu.utn.frre.concesionaria.modelo;

/* Clase hija de Vehiculo (herencia): representa un automóvil.
Reutiliza todo lo de Vehiculo y agrega la cantidad de puertas y el tipo de carrocería.
Completa los métodos abstractos con sus propias reglas (polimorfismo).
Conceptos POO aplicados:
Herencia (extends):</b> Reutiliza todos los atributos y métodos base de {@link Vehiculo}
                   invocando a su constructor mediante {@code super(...)}.
Polimorfismo (Override):Sobrescribe la implementación de {@link #calcularImpuestoCategoria()}
                    fijando una alícuota del 12% sobre el precio base, y {@link #mostrarFichaTecnica()}
                    para dar formato a la ficha específica de un auto.
Encapsulamiento:Atributos privados con métodos de acceso y mutación.

¿Es un POJO o un JavaBean? Es tanto un POJO como un JavaBean:
 Es un POJO: Porque no hereda de clases complejas de ningún framework ni implementa
        APIs propietarias; es un objeto puro de Java SE.
 Es un JavaBean: Hereda la interfaz {@link java.io.Serializable} de {@link Vehiculo},
        posee un constructor público sin argumentos ({@code public Auto()}), mantiene sus atributos
        propios estrictamente privados ({@code cantidadPuertas}, {@code tipoCarroceria}) y expone
        métodos getters y setters públicos convencionales.
 Cumple con el Eje Técnico N° 4: "Herencia y Polimorfismo".*/
public class Auto extends Vehiculo {

    /** Identificador de versión para serialización. */
    private static final long serialVersionUID = 1L;

    // =========================================================================
    // ATRIBUTOS ESPECÍFICOS DE LA SUBCLASE
    // =========================================================================
    
    /** Número de puertas del automóvil (ej: 3, 4 o 5 puertas). */
    private Integer cantidadPuertas;
    
    // Tipo de carrocería (sedán, hatchback, SUV, etc.)
    private TipoCarroceria tipoCarroceria;

    /* =========================================================================
     * Modificación/ Ejemplo:agregar un atributo específico a Auto (por ejemplo: tieneAireAcondicionado,
     capacidadBaulLitros, o transmisionAutomatica), solo descomentar las líneas indicadas:
     ========================================================================= */
    // private Boolean tieneAireAcondicionado; // Descomentar en Modificación

    /*Constructor por defecto sin argumentos (JavaBean).
    Invoca al constructor de la superclase e inicializa los campos específicos con valores estándar*/
    public Auto() {
        super();
        this.setTipo(TipoVehiculo.AUTO);
        this.cantidadPuertas = 5;
        this.tipoCarroceria = TipoCarroceria.SEDAN;
        // this.tieneAireAcondicionado = true; // Descomentar en Modificación
    }

    /* Constructor con todos los datos.
    Los datos generales se pasan a Vehiculo con super(...) y los propios se guardan acá */
    public Auto(String patente, String marca, String modelo, Integer anio,
                String color, Double precioBase, CondicionVehiculo condicion,
                Integer kilometraje, Integer cantidadPuertas, TipoCarroceria tipoCarroceria
                /* , Boolean tieneAireAcondicionado */) { // Descomentar parámetro en Modificación
        super(patente, marca, modelo, anio, color, precioBase, condicion, kilometraje, TipoVehiculo.AUTO);
        this.cantidadPuertas = cantidadPuertas;
        this.tipoCarroceria = tipoCarroceria;
        // this.tieneAireAcondicionado = tieneAireAcondicionado; // Descomentar en Modificación
    }

    // =========================================================================
    // SOBREESCRITURA POLIMÓRFICA (EJE 4)
    // MÉTODOS QUE COMPLETAN LOS ABSTRACTOS DE VEHICULO
    // =========================================================================

     /*Calcula la alícuota impositiva y de patentamiento aplicable a automóviles:
       grava un 12% directo sobre el valor base de lista.
       @return Monto impositivo en pesos correspondiente al automóvil*/
    @Override
    public double calcularImpuestoCategoria() {
        // Los automóviles abonan un 12% de alícuota sobre el valor base
        return getPrecioBase() * 0.12;
    }

    /*Construye una ficha técnica multilínea formateada en texto con los detalles
      específicos de la unidad de tipo automóvil.
      @return Cadena formateada para su presentación en consola*/
    @Override
    public String mostrarFichaTecnica() {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("         FICHA TÉCNICA - AUTOMÓVIL      \n");
        sb.append("========================================\n");
        sb.append("Patente:         ").append(getPatente()).append("\n");
        sb.append("Marca y Modelo:  ").append(getMarca()).append(" ").append(getModelo()).append("\n");
        sb.append("Año:             ").append(getAnio()).append("\n");
        sb.append("Color:           ").append(getColor()).append("\n");
        sb.append("Condición:       ").append(getCondicion().getEtiqueta()).append("\n");
        sb.append("Kilometraje:     ").append(getKilometraje()).append(" km\n");
        sb.append("Carrocería:      ").append(tipoCarroceria != null ? tipoCarroceria.getNombre() : "N/D").append("\n");
        sb.append("Cant. Puertas:   ").append(cantidadPuertas).append("\n");
        // sb.append("Aire Acond.:     ").append(Boolean.TRUE.equals(tieneAireAcondicionado) ? "SÍ" : "NO").append("\n"); // Descomentar en Modificación
        sb.append("Precio Base:     $").append(getPrecioBase()).append("\n");
        sb.append("Arancel Cat.:    $").append(calcularImpuestoCategoria()).append("\n");
        sb.append("PRECIO FINAL:    $").append(calcularPrecioFinal()).append("\n");
        sb.append("========================================");
        return sb.toString();
    }

    /* Retorna la representación resumida del automóvil adicionando los campos particulares
      al formato provisto por la superclase.
      @return Cadena representativa del automóvil */
    @Override
    public String toString() {
        return super.toString() + " | Carrocería: " +
               (tipoCarroceria != null ? tipoCarroceria.getNombre() : "N/D") +
               " | Puertas: " + cantidadPuertas
               /* + (tieneAireAcondicionado != null ? " | Aire: " + (tieneAireAcondicionado ? "SÍ" : "NO") : "") */; // Descomentar en Modificación
    }

    // =========================================================================
    // GETTERS Y SETTERS (leer y modificar los atributos)
    // =========================================================================

    public Integer getCantidadPuertas() {
        return cantidadPuertas;
    }

    public void setCantidadPuertas(Integer cantidadPuertas) {
        this.cantidadPuertas = cantidadPuertas;
    }

    public TipoCarroceria getTipoCarroceria() {
        return tipoCarroceria;
    }

    public void setTipoCarroceria(TipoCarroceria tipoCarroceria) {
        this.tipoCarroceria = tipoCarroceria;
    }

    /* =========================================================================
     * Modificación: Getters y Setters del atributo nuevo en Auto (si es solicitado)
     * ========================================================================= */
    // public Boolean getTieneAireAcondicionado() {
    //     return tieneAireAcondicionado;
    // }
    //
    // public void setTieneAireAcondicionado(Boolean tieneAireAcondicionado) {
    //     this.tieneAireAcondicionado = tieneAireAcondicionado;
    // }
}
