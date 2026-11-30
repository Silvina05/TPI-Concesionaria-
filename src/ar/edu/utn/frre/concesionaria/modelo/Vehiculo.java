package ar.edu.utn.frre.concesionaria.modelo;

import java.io.Serializable;

/*Clase base (abstracta) de todos los vehículos. No se puede hacer new Vehiculo().
 Guarda los datos comunes: patente, marca, modelo, año, color, precio, condición y km.
Sus hijas son Auto, Camioneta y Moto: cada una agrega lo suyo.
 Implementa 3 interfaces:
   - Vendible: para calcular el precio final y aplicar descuentos
   - Comparable: para poder ordenar los vehículos (por precio base)
   - Serializable: para poder guardarlos en el archivo
Es POJO (Java simple, sin librerías externas) y también JavaBean
(Serializable + constructor vacío + atributos privados + getters y setters).


 Principios de Programación Orientada a Objetos aplicados:
 Abstracción:Modela únicamente las características y comportamientos
        relevantes para el dominio del negocio (marca, modelo, año, precio, etc.).
Encapsulamiento (JavaBean / POJO):Todos los atributos de estado son
        estrictamente {@code private}, garantizando que su acceso y mutación se realicen
        controladamente a través de métodos getters y setters públicos.
Herencia y Polimorfismo: Declara métodos abstractos ({@link #mostrarFichaTecnica()}
        y {@link #calcularImpuestoCategoria()}) cuya implementación es obligatoria
        y específica para cada subclase.
Interfaces de Comportamiento:</b> Implementa {@link Vendible} para cálculos comerciales
        y {@link Comparable} para habilitar el ordenamiento natural en colecciones Java.
Persistencia:Implementa {@link Serializable} para permitir que el grafo
        completo del objeto sea serializado en disco mediante flujos de bytes.

 ¿Es un POJO o un JavaBean?</h3> Esta clase califica formalmente como AMBAS cosas, cumpliendo con la regla fundamental:
 "Todo JavaBean es un POJO, pero no todo POJO es un JavaBean"
¿Por qué es un POJO (Plain Old Java Object)? Porque es un objeto Java plano,
       simple y autónomo, libre de acoplamientos a frameworks pesados o librerías externas
        (sin dependencias de Spring, Jakarta EE, EJB, etc.), utilizando exclusivamente Java SE estándar.
¿Por qué es un JavaBean?Porque cumple estrictamente los 4 requisitos mandatorios del estándar:
 Implementa {@link java.io.Serializable}:Habilita la persistencia y reconstrucción
              del objeto mediante flujos de bytes (Object Streams).
Constructor público sin argumentos:Posee {@code public Vehiculo()} para que
          los mecanismos de serialización y reflexión puedan instanciarlo dinámicamente.
Atributos estrictamente privados:Todos los campos de estado son {@code private}.
Getters y Setters públicos con nomenclatura canónica:Permiten el acceso y mutación
              controlada siguiendo la convención {@code getPropiedad()} y {@code setPropiedad()}.
 Cumple con los Ejes Técnicos N° 1, 3, 4, 5, 10 y 11 del programa de la cátedra.  */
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
     * Modificación/ ejemplo: agregar un nuevo atributo general al vehículo (por ejemplo:
      numeroChasis, tipoCombustible, o cantidadDuenios), solo descomentar las líneas
      correspondientes indicadas abajo y en los métodos getter/setter.
     ========================================================================= */
    // private String numeroChasis; // Descomentar si piden nuevo atributo general

    
    /* Constructor por defecto sin argumentos.
     Requisito mandatorio del estándar JavaBean para serialización y frameworks de mapeo.
     Inicializa los atributos con valores predeterminados seguros para evitar referencias nulas. */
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

    
  // Constructor con todos los datos.
 // Limpia los textos (trim), pone la patente en mayúsculas y, si es nuevo, deja el km en 0.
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
    // MÉTODOS ABSTRACTOS POLIMÓRFICOS (los completa cada clase hija) (EJE 4)
    // =========================================================================

   // Método abstracto: devuelve la ficha técnica en texto.
    // Cada clase hija lo escribe a su manera (polimorfismo).
    public abstract String mostrarFichaTecnica();

    
    // Método abstracto: devuelve el impuesto del vehículo.
    // Cada clase hija usa su propio porcentaje (polimorfismo).
    public abstract double calcularImpuestoCategoria();

    // =========================================================================
    // IMPLEMENTACIÓN DE LA INTERFAZ VENDIBLE (EJE 5)
    // =========================================================================
    
      // Precio final = precio base (menos desgaste si es usado) + impuesto de la categoría.
      // El desgaste es 2% cada 10.000 km, con un máximo del 30%.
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

    
     // Baja el precio base según el porcentaje (solo si está entre 1 y 100).
    @Override
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            double rebaja = this.precioBase * (porcentaje / 100.0);
            this.precioBase = this.precioBase - rebaja;
        }
    }

    
   // Devuelve el precio base (si es null devuelve 0 para evitar errores).
    @Override
    public double getPrecioBase() {
        return (this.precioBase != null) ? this.precioBase : 0.0;
    }

    // =========================================================================
    // ORDENAMIENTO NATURAL CON COMPARABLE (EJE 10)
    // =========================================================================

    // Define cómo se ordenan los vehículos por defecto: de menor a mayor precio base.
    // Devuelve negativo si es menor, positivo si es mayor y 0 si son iguales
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

    
    // Dos vehículos son iguales si tienen la misma patente (sin importar mayúsculas o minúsculas).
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

    // Se calcula con la patente, para que sea coherente con equals.
    @Override
    public int hashCode() {
        return (patente != null) ? patente.toUpperCase().hashCode() : 0;
    }

    
    // Devuelve una línea de texto con los datos principales (se usa en los listados).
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
    // GETTERS Y SETTERS(leer y modificar los atributos) (ENCAPSULAMIENTO JAVABEAN)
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
