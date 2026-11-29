package ar.edu.utn.frre.concesionaria.modelo;

import java.io.Serializable;

/**
 * Clase Abstracta Base: Vehiculo
 * <p>
 * Representa la abstracción de máximo nivel de cualquier unidad comercializada
 * por la concesionaria. Como clase abstracta, no puede ser instanciada directamente;
 * en su lugar, define el molde conceptual, atributos comunes y el contrato
 * de métodos que deben cumplir todas las subclases concretas (Auto, Camioneta, Moto).
 * </p>
 * 
 * <h3>Principios de Programación Orientada a Objetos aplicados:</h3>
 * <ul>
 *   <li><b>Abstracción:</b> Modela únicamente las características y comportamientos
 *       relevantes para el dominio del negocio (marca, modelo, año, precio, etc.).</li>
 *   <li><b>Encapsulamiento (JavaBean / POJO):</b> Todos los atributos de estado son
 *       estrictamente {@code private}, garantizando que su acceso y mutación se realicen
 *       controladamente a través de métodos <i>getters</i> y <i>setters</i> públicos.</li>
 *   <li><b>Herencia y Polimorfismo:</b> Declara métodos abstractos ({@link #mostrarFichaTecnica()}
 *       y {@link #calcularImpuestoCategoria()}) cuya implementación es obligatoria
 *       y específica para cada subclase.</li>
 *   <li><b>Interfaces de Comportamiento:</b> Implementa {@link Vendible} para cálculos comerciales
 *       y {@link Comparable} para habilitar el ordenamiento natural en colecciones Java.</li>
 *   <li><b>Persistencia:</b> Implementa {@link Serializable} para permitir que el grafo
 *       completo del objeto sea serializado en disco mediante flujos de bytes.</li>
 * </ul>
 * 
 * <h3>Distinción Conceptual de la Cátedra: ¿Es un POJO o un JavaBean?</h3>
 * <p>
 * Esta clase califica formalmente como <b>AMBAS</b> cosas, cumpliendo con la regla fundamental:
 * <i>"Todo JavaBean es un POJO, pero no todo POJO es un JavaBean"</i>.
 * </p>
 * <ul>
 *   <li><b>¿Por qué es un POJO (Plain Old Java Object)?</b> Porque es un objeto Java plano,
 *       simple y autónomo, libre de acoplamientos a frameworks pesados o librerías externas
 *       (sin dependencias de Spring, Jakarta EE, EJB, etc.), utilizando exclusivamente Java SE estándar.</li>
 *   <li><b>¿Por qué es un JavaBean?</b> Porque cumple estrictamente los 4 requisitos mandatorios del estándar:
 *       <ol>
 *         <li><b>Implementa {@link java.io.Serializable}:</b> Habilita la persistencia y reconstrucción
 *             del objeto mediante flujos de bytes (Object Streams).</li>
 *         <li><b>Constructor público sin argumentos:</b> Posee {@code public Vehiculo()} para que
 *             los mecanismos de serialización y reflexión puedan instanciarlo dinámicamente.</li>
 *         <li><b>Atributos estrictamente privados:</b> Todos los campos de estado son {@code private}.</li>
 *         <li><b>Getters y Setters públicos con nomenclatura canónica:</b> Permiten el acceso y mutación
 *             controlada siguiendo la convención {@code getPropiedad()} y {@code setPropiedad()}.</li>
 *       </ol>
 *   </li>
 * </ul>
 * 
 * Cumple con los Ejes Técnicos N° 1, 3, 4, 5, 10 y 11 del programa de la cátedra.
 */
public abstract class Vehiculo implements Vendible, Comparable<Vehiculo>, Serializable {

    /** Identificador de versión para el control de serialización de la clase. */
    private static final long serialVersionUID = 1L;

    // =========================================================================
    // ATRIBUTOS PRIVADOS DE LA ENTIDAD (ENCAPSULAMIENTO POJO / JAVABEAN)
    // =========================================================================
    
    /** Identificador de dominio o chapa patente del vehículo (clave unívoca en el negocio). */
    private String patente;
    
    /** Fabricante o firma automotriz (ej: Toyota, Ford, Honda). */
    private String marca;
    
    /** Nombre comercial del modelo (ej: Corolla, Hilux, Civic). */
    private String modelo;
    
    /** Año de fabricación o modelo del vehículo. */
    private Integer anio;
    
    /** Color de la pintura o carrocería exterior. */
    private String color;
    
    /** Valor de lista base en pesos antes de impuestos, aranceles o descuentos. */
    private Double precioBase;
    
    /** Condición comercial de la unidad: NUEVO (0 Km) o USADO (con rodaje). */
    private CondicionVehiculo condicion;
    
    /** Kilometraje acumulado recorrido (estrictamente 0 para unidades nuevas). */
    private Integer kilometraje;
    
    /** Categoría clasificatoria del vehículo (AUTO, CAMIONETA, MOTO). */
    private TipoVehiculo tipo;

    /* =========================================================================
     * Modificación:
     * Si solicitan agregar un nuevo atributo general al vehículo (por ejemplo:
     * numeroChasis, tipoCombustible, o cantidadDuenios), solo descomentar las líneas
     * correspondientes indicadas abajo y en los métodos getter/setter.
     * ========================================================================= */
    // private String numeroChasis; // Descomentar si piden nuevo atributo general

    /**
     * Constructor por defecto sin argumentos.
     * Requisito mandatorio del estándar JavaBean para serialización y frameworks de mapeo.
     * Inicializa los atributos con valores predeterminados seguros para evitar referencias nulas.
     */
    public Vehiculo() {
        this.patente = "";
        this.marca = "";
        this.modelo = "";
        this.anio = 2024;
        this.color = "Blanco";
        this.precioBase = 0.0;
        this.condicion = CondicionVehiculo.NUEVO;
        this.kilometraje = 0;
        // this.numeroChasis = "CH-000000"; // Descomentar en Modificación
    }

    /**
     * Constructor parametrizado principal con los datos base de cualquier vehículo.
     * Aplica sanitización de datos (eliminación de espacios en blanco superfluos y
     * normalización de la patente a mayúsculas).
     * 
     * @param patente Identificador alfanumérico unívoco del vehículo.
     * @param marca Fabricante o marca automotriz.
     * @param modelo Denominación del modelo.
     * @param anio Año de fabricación.
     * @param color Color de la carrocería.
     * @param precioBase Valor comercial de lista base.
     * @param condicion Condición de la unidad (NUEVO o USADO).
     * @param kilometraje Kilómetros acumulados (0 si es unidad nueva).
     * @param tipo Tipo de vehículo (AUTO, CAMIONETA o MOTO).
     */
    public Vehiculo(String patente, String marca, String modelo, Integer anio,
                    String color, Double precioBase, CondicionVehiculo condicion,
                    Integer kilometraje, TipoVehiculo tipo
                    /* , String numeroChasis */) { // Descomentar parámetro en Modificación
        this.patente = (patente != null) ? patente.trim().toUpperCase() : "";
        this.marca = (marca != null) ? marca.trim() : "";
        this.modelo = (modelo != null) ? modelo.trim() : "";
        this.anio = anio;
        this.color = (color != null) ? color.trim() : "";
        this.precioBase = precioBase;
        this.condicion = condicion;
        this.kilometraje = (condicion == CondicionVehiculo.NUEVO) ? 0 : kilometraje;
        this.tipo = tipo;
        // this.numeroChasis = numeroChasis; // Descomentar en Modificación
    }

    // =========================================================================
    // MÉTODOS ABSTRACTOS POLIMÓRFICOS (EJE 4)
    // =========================================================================

    /**
     * Genera una descripción detallada multilínea con las características
     * técnicas específicas de cada subtipo de vehículo.
     * <p>
     * Al ser un método abstracto, delega su implementación obligatoria en las
     * clases hijas (Auto, Camioneta, Moto), permitiendo invocarlo de forma polimórfica
     * sobre cualquier referencia de tipo {@link Vehiculo}.
     * </p>
     * 
     * @return Cadena formateada para ser impresa en consola.
     */
    public abstract String mostrarFichaTecnica();

    /**
     * Calcula el impuesto, arancel de transferencia o costo de flete según
     * la categoría específica del vehículo.
     * <p>
     * Cada subclase define su alícuota o regla de cálculo propia (Polimorfismo).
     * </p>
     * 
     * @return Monto adicional en pesos que debe sumarse al precio de venta.
     */
    public abstract double calcularImpuestoCategoria();

    // =========================================================================
    // IMPLEMENTACIÓN DE LA INTERFAZ VENDIBLE (EJE 5)
    // =========================================================================

    /**
     * Calcula el precio final de venta al público en base a la fórmula de negocio:
     * <pre>
     * Precio Final = (Precio Base - Depreciación por uso) + Impuesto de Categoría
     * </pre>
     * Si la unidad es USADA, se aplica una depreciación proporcional al kilometraje
     * (con un tope máximo del 30% del valor base).
     * 
     * @return Monto final en pesos liquidado para la venta.
     */
    @Override
    public double calcularPrecioFinal() {
        double subtotal = this.precioBase;

        // Si es usado, se aplica una depreciación leve según su kilometraje
        if (this.condicion == CondicionVehiculo.USADO && this.kilometraje != null && this.kilometraje > 0) {
            double factorDepreciacion = Math.min(0.30, (this.kilometraje / 10000.0) * 0.02);
            subtotal = subtotal * (1.0 - factorDepreciacion);
        }

        // Se le adiciona el impuesto o arancel de la categoría específica
        double arancel = calcularImpuestoCategoria();
        return subtotal + arancel;
    }

    /**
     * Aplica una deducción porcentual comercial directa sobre el precio base de la unidad.
     * 
     * @param porcentaje Valor numérico porcentual entre 1 y 100 a descontar.
     */
    @Override
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            double rebaja = this.precioBase * (porcentaje / 100.0);
            this.precioBase = this.precioBase - rebaja;
        }
    }

    /**
     * Retorna el precio base de lista del vehículo.
     * Si la referencia fuere nula, devuelve 0.0 para proteger el cálculo.
     * 
     * @return Valor del precio base.
     */
    @Override
    public double getPrecioBase() {
        return (this.precioBase != null) ? this.precioBase : 0.0;
    }

    // =========================================================================
    // ORDENAMIENTO NATURAL CON COMPARABLE (EJE 10)
    // =========================================================================

    /**
     * Define el criterio de ordenamiento natural por defecto para objetos Vehiculo:
     * compara ascendentemente (de menor a mayor) por el atributo {@code precioBase}.
     * <p>
     * Sigue la convención del contrato {@link Comparable#compareTo(Object)} de Java:
     * <ul>
     *   <li>Retorna un valor negativo si {@code this} es menor que {@code otro}.</li>
     *   <li>Retorna cero si ambos tienen idéntico precio base.</li>
     *   <li>Retorna un valor positivo si {@code this} es mayor que {@code otro}.</li>
     * </ul>
     * </p>
     * 
     * @param otro Instancia de Vehiculo contra la cual comparar.
     * @return Entero con el resultado de la comparación (-1, 0, 1).
     */
    @Override
    public int compareTo(Vehiculo otro) {
        if (otro == null) {
            return 1;
        }
        // Comparación natural según java 5: negativo si menor, positivo si mayor, cero si igual
        if (this.precioBase < otro.precioBase) {
            return -1;
        } else if (this.precioBase > otro.precioBase) {
            return 1;
        } else {
            return 0;
        }
    }

    // =========================================================================
    // CONTRATO EQUALS Y HASHCODE (EJE 10 - java 5, páginas 6 y 13)
    // =========================================================================

    /**
     * Evalúa la igualdad lógica de dos vehículos en base a su identidad de negocio:
     * dos vehículos son equivalentes si y sólo si comparten la misma patente (ignorando mayúsculas).
     * 
     * @param obj Objeto a comparar contra la instancia actual.
     * @return {@code true} si representan el mismo vehículo por patente, {@code false} en caso contrario.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Vehiculo) {
            Vehiculo otro = (Vehiculo) obj;
            if (this.patente != null && otro.patente != null) {
                return this.patente.equalsIgnoreCase(otro.patente);
            }
        }
        return false;
    }

    /**
     * Genera el código hash coherente con el método {@link #equals(Object)}.
     * Al basar la igualdad únicamente en la patente, el hash code se calcula
     * exclusivamente a partir del String de la patente en mayúsculas, garantizando
     * que vehículos iguales compartan exactamente el mismo bucket en un {@link java.util.HashMap}.
     * 
     * @return Código hash entero de la patente.
     */
    @Override
    public int hashCode() {
        return (patente != null) ? patente.toUpperCase().hashCode() : 0;
    }

    /**
     * Representación textual compacta en una sola línea del estado del vehículo.
     * Utilizada principalmente para listados resumidos en consola.
     * 
     * @return Cadena descriptiva con los datos esenciales de la unidad.
     */
    @Override
    public String toString() {
        return "[" + (tipo != null ? tipo.name() : "VEHICULO") + "] " +
               marca + " " + modelo + " (" + anio + ") - Color: " + color +
               " | Condición: " + (condicion != null ? condicion.getEtiqueta() : "N/D") +
               " | Km: " + kilometraje + " | Base: $" + precioBase +
               " | Final: $" + calcularPrecioFinal() + " | Patente: " + patente
               /* + (numeroChasis != null ? " | Chasis: " + numeroChasis : "") */; // Descomentar en Modificación
    }

    // =========================================================================
    // GETTERS Y SETTERS (ENCAPSULAMIENTO JAVABEAN)
    // =========================================================================

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = (patente != null) ? patente.trim().toUpperCase() : "";
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPrecioBase(Double precioBase) {
        this.precioBase = precioBase;
    }

    public CondicionVehiculo getCondicion() {
        return condicion;
    }

    public void setCondicion(CondicionVehiculo condicion) {
        this.condicion = condicion;
        if (condicion == CondicionVehiculo.NUEVO) {
            this.kilometraje = 0;
        }
    }

    public Integer getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(Integer kilometraje) {
        this.kilometraje = kilometraje;
    }

    public TipoVehiculo getTipo() {
        return tipo;
    }

    public void setTipo(TipoVehiculo tipo) {
        this.tipo = tipo;
    }

    /* =========================================================================
     * Modificación: Getters y Setters del atributo nuevo general (si es solicitado)
     * ========================================================================= */
    // public String getNumeroChasis() {
    //     return numeroChasis;
    // }
    //
    // public void setNumeroChasis(String numeroChasis) {
    //     this.numeroChasis = numeroChasis;
    // }
}
