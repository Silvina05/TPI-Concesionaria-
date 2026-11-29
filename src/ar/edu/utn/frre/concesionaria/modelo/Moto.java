package ar.edu.utn.frre.concesionaria.modelo;

/**
 * Entidad Concreta: Moto (Motocicleta)
 * <p>
 * Representa una especialización de la clase abstracta {@link Vehiculo}.
 * Modela el segmento de vehículos de dos ruedas motorizados, incorporando atributos
 * específicos como la cilindrada del motor en centímetros cúbicos (cc) y el estilo
 * de moto (Deportiva, Scooter, Custom, Enduro, Naked) a través del enum {@link EstiloMoto}.
 * </p>
 * 
 * <h3>Conceptos POO aplicados:</h3>
 * <ul>
 *   <li><b>Herencia (extends):</b> Especializa la clase base {@link Vehiculo}
 *       reutilizando la identidad, marca, modelo y precio.</li>
 *   <li><b>Polimorfismo (Override):</b> Sobrescribe {@link #calcularImpuestoCategoria()}
 *       con una alícuota progresiva en función de la cilindrada (5% hasta 250cc, 9% en alta cilindrada)
 *       y {@link #mostrarFichaTecnica()} con los datos del motovehículo.</li>
 *   <li><b>Encapsulamiento:</b> Métodos accesores y mutadores para atributos propios.</li>
 * </ul>
 * 
 * <h3>Distinción Conceptual: ¿Es un POJO o un JavaBean?</h3>
 * <p>
 * <b>Es tanto un POJO como un JavaBean:</b>
 * </p>
 * <ul>
 *   <li><b>Es un POJO:</b> Es un objeto ordinario de Java (Plain Old Java Object) sin acoplamientos ajenos a Java SE.</li>
 *   <li><b>Es un JavaBean:</b> Hereda {@link java.io.Serializable}, posee un constructor público sin argumentos ({@code public Moto()}),
 *       encapsula sus atributos en forma estrictamente privada ({@code cilindradaCc}, {@code estiloMoto}) y expone
 *       métodos públicos getters y setters.</li>
 * </ul>
 * 
 * Cumple con el Eje Técnico N° 4: "Herencia y Polimorfismo".
 */
public class Moto extends Vehiculo {

    /** Identificador de versión para serialización. */
    private static final long serialVersionUID = 1L;

    // =========================================================================
    // ATRIBUTOS ESPECÍFICOS DE LA SUBCLASE
    // =========================================================================
    
    /** Volumen de desplazamiento de los pistones en centímetros cúbicos (cc). */
    private Integer cilindradaCc;
    
    /** Categoría estética y funcional de la moto definida por el enum {@link EstiloMoto}. */
    private EstiloMoto estiloMoto;

    /* =========================================================================
     * Modificación:
     * Si solicitan agregar un atributo específico a Moto (por ejemplo: incluyeCasco,
     * capacidadTanqueLitros, o tipoArranque), solo descomentar las líneas indicadas:
     * ========================================================================= */
    // private Boolean incluyeCasco; // Descomentar en Modificación

    /**
     * Constructor por defecto sin argumentos (JavaBean).
     * Setea el tipo de vehículo en MOTO e inicializa con valores estándar.
     */
    public Moto() {
        super();
        this.setTipo(TipoVehiculo.MOTO);
        this.cilindradaCc = 150;
        this.estiloMoto = EstiloMoto.NAKED;
        // this.incluyeCasco = true; // Descomentar en Modificación
    }

    /**
     * Constructor completo parametrizado.
     * 
     * @param patente Identificador de matrícula de la moto.
     * @param marca Fabricante o marca.
     * @param modelo Nombre comercial del modelo.
     * @param anio Año de fabricación.
     * @param color Color del rodado.
     * @param precioBase Valor base de lista.
     * @param condicion NUEVO o USADO.
     * @param kilometraje Rodaje en kilómetros.
     * @param cilindradaCc Desplazamiento del motor en centímetros cúbicos.
     * @param estiloMoto Estilo de diseño de la moto.
     */
    public Moto(String patente, String marca, String modelo, Integer anio,
                String color, Double precioBase, CondicionVehiculo condicion,
                Integer kilometraje, Integer cilindradaCc, EstiloMoto estiloMoto
                /* , Boolean incluyeCasco */) { // Descomentar parámetro en Modificación
        super(patente, marca, modelo, anio, color, precioBase, condicion, kilometraje, TipoVehiculo.MOTO);
        this.cilindradaCc = cilindradaCc;
        this.estiloMoto = estiloMoto;
        // this.incluyeCasco = incluyeCasco; // Descomentar en Modificación
    }

    // =========================================================================
    // SOBREESCRITURA POLIMÓRFICA (EJE 4)
    // =========================================================================

    /**
     * Calcula la alícuota aplicable a motovehículos:
     * - Cilindrada menor o igual a 250cc: alícuota reducida del 5% sobre el precio base.
     * - Cilindrada superior a 250cc (alta cilindrada): alícuota del 9% sobre el precio base.
     * 
     * @return Importe en pesos del impuesto / arancel de categoría.
     */
    @Override
    public double calcularImpuestoCategoria() {
        // Alícuota escalonada según cilindrada:
        // Hasta 250cc abona un arancel promocional del 5%, superiores abonan 9%
        if (cilindradaCc != null && cilindradaCc > 250) {
            return getPrecioBase() * 0.09;
        }
        return getPrecioBase() * 0.05;
    }

    /**
     * Construye una ficha técnica multilínea con los datos particulares de la moto.
     * 
     * @return Cadena formateada para su impresión en pantalla.
     */
    @Override
    public String mostrarFichaTecnica() {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("       FICHA TÉCNICA - MOTOCICLETA      \n");
        sb.append("========================================\n");
        sb.append("Patente:         ").append(getPatente()).append("\n");
        sb.append("Marca y Modelo:  ").append(getMarca()).append(" ").append(getModelo()).append("\n");
        sb.append("Año:             ").append(getAnio()).append("\n");
        sb.append("Color:           ").append(getColor()).append("\n");
        sb.append("Condición:       ").append(getCondicion().getEtiqueta()).append("\n");
        sb.append("Kilometraje:     ").append(getKilometraje()).append(" km\n");
        sb.append("Cilindrada:      ").append(cilindradaCc).append(" cc\n");
        sb.append("Estilo:          ").append(estiloMoto != null ? estiloMoto.getEstilo() : "N/D").append("\n");
        // sb.append("Incluye Casco:   ").append(Boolean.TRUE.equals(incluyeCasco) ? "SÍ" : "NO").append("\n"); // Descomentar en Modificación
        sb.append("Precio Base:     $").append(getPrecioBase()).append("\n");
        sb.append("Arancel Cat.:    $").append(calcularImpuestoCategoria()).append("\n");
        sb.append("PRECIO FINAL:    $").append(calcularPrecioFinal()).append("\n");
        sb.append("========================================");
        return sb.toString();
    }

    /**
     * Representación textual de la moto complementada con cilindrada y estilo.
     * 
     * @return Cadena informativa de la motocicleta.
     */
    @Override
    public String toString() {
        return super.toString() + " | Cilindrada: " + cilindradaCc + " cc | Estilo: " +
               (estiloMoto != null ? estiloMoto.getEstilo() : "N/D")
               /* + (incluyeCasco != null ? " | Casco: " + (incluyeCasco ? "SÍ" : "NO") : "") */; // Descomentar en Modificación
    }

    // =========================================================================
    // GETTERS Y SETTERS
    // =========================================================================

    public Integer getCilindradaCc() {
        return cilindradaCc;
    }

    public void setCilindradaCc(Integer cilindradaCc) {
        this.cilindradaCc = cilindradaCc;
    }

    public EstiloMoto getEstiloMoto() {
        return estiloMoto;
    }

    public void setEstiloMoto(EstiloMoto estiloMoto) {
        this.estiloMoto = estiloMoto;
    }

    /* =========================================================================
     * Modificación: Getters y Setters del atributo nuevo en Moto (si es solicitado)
     * ========================================================================= */
    // public Boolean getIncluyeCasco() {
    //     return incluyeCasco;
    // }
    //
    // public void setIncluyeCasco(Boolean incluyeCasco) {
    //     this.incluyeCasco = incluyeCasco;
    // }
}
