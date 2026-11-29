package ar.edu.utn.frre.concesionaria.servicio;

import ar.edu.utn.frre.concesionaria.modelo.Vehiculo;
import java.util.Comparator;

/**
 * Colección de Clases Comparadoras Personalizadas para la Entidad {@link Vehiculo}.
 * <p>
 * Demuestra la utilización de la interfaz estándar {@link java.util.Comparator}
 * en conjunto con el algoritmo de ordenamiento {@link java.util.Collections#sort(java.util.List, java.util.Comparator)}.
 * Permite ordenar la colección de vehículos bajo múltiples criterios dinámicos y alternativos
 * al ordenamiento natural provisto por {@link java.lang.Comparable}.
 * </p>
 * 
 * <h3>Fundamentos Teóricos (Cátedra Programación II - java 5):</h3>
 * <ul>
 *   <li><b>Comparable vs. Comparator:</b> {@code Comparable} define el orden natural intrínseco
 *       de una clase (en nuestro caso, por precio base ascendente). Por el contrario, {@code Comparator}
 *       permite definir órdenes externos arbitrarios (por marca y modelo, por año descendente,
 *       por kilometraje, por color, etc.) sin alterar la clase original.</li>
 *   <li><b>Clases Internas Estáticas (Static Nested Classes):</b> Se agrupan los distintos comparadores
 *       como clases estáticas anidadas dentro de esta clase utilitaria, logrando alta cohesión
 *       y organización limpia del código.</li>
 *   <li><b>Manejo Seguro de Nulos:</b> Cada comparador contempla la posibilidad de elementos nulos
 *       para prevenir excepciones {@link NullPointerException} durante el proceso de ordenación.</li>
 * </ul>
 * 
 * Cumple con el Eje Técnico N° 10: "Colecciones & Sobreescritura de Métodos"
 * y el material oficial de la cátedra (java 5: "La interface Comparator").
 */
public final class ComparadoresVehiculo {

    /**
     * Constructor privado para prevenir instanciaciones directas de esta clase puramente utilitaria.
     */
    private ComparadoresVehiculo() { }

    /**
     * Comparador de doble criterio:
     * 1. Ordena alfabéticamente por Marca (ignorando diferencias de mayúsculas/minúsculas).
     * 2. Si la Marca coincide, desempata ordenando alfabéticamente por Modelo.
     */
    public static class PorMarcaYModelo implements Comparator<Vehiculo> {
        @Override
        public int compare(Vehiculo v1, Vehiculo v2) {
            if (v1 == null && v2 == null) return 0;
            if (v1 == null) return 1;
            if (v2 == null) return -1;

            int cmpMarca = v1.getMarca().compareToIgnoreCase(v2.getMarca());
            if (cmpMarca != 0) {
                return cmpMarca;
            }
            return v1.getModelo().compareToIgnoreCase(v2.getModelo());
        }
    }

    /**
     * Comparador cronológico descendente:
     * Ordena de mayor a menor según el Año de fabricación (las unidades más nuevas primero).
     */
    public static class PorAnioDescendente implements Comparator<Vehiculo> {
        @Override
        public int compare(Vehiculo v1, Vehiculo v2) {
            if (v1 == null || v2 == null) return 0;
            // Para orden descendente: v2 compara contra v1
            return v2.getAnio().compareTo(v1.getAnio());
        }
    }

    /**
     * Comparador por kilometraje ascendente:
     * Ordena de menor a mayor por la cantidad de kilómetros acumulados (unidades con menor rodaje primero).
     */
    public static class PorKilometrajeAscendente implements Comparator<Vehiculo> {
        @Override
        public int compare(Vehiculo v1, Vehiculo v2) {
            if (v1 == null || v2 == null) return 0;
            return v1.getKilometraje().compareTo(v2.getKilometraje());
        }
    }

    /* =========================================================================
     * Modificación:
     * Si solicitan agregar un nuevo criterio de ordenamiento (por ejemplo:
     * ordenar por Color alfabéticamente, o por Precio Final descendente),
     * solo descomentar el comparador correspondiente:
     * ========================================================================= */

    // /**
    //  * Ordena alfabéticamente por Color de la carrocería.
    //  */
    // public static class PorColor implements Comparator<Vehiculo> {
    //     @Override
    //     public int compare(Vehiculo v1, Vehiculo v2) {
    //         if (v1 == null && v2 == null) return 0;
    //         if (v1 == null) return 1;
    //         if (v2 == null) return -1;
    //         return v1.getColor().compareToIgnoreCase(v2.getColor());
    //     }
    // }

    // /**
    //  * Ordena descendentemente por Precio Final liquidado de venta.
    //  */
    // public static class PorPrecioFinalDescendente implements Comparator<Vehiculo> {
    //     @Override
    //     public int compare(Vehiculo v1, Vehiculo v2) {
    //         if (v1 == null || v2 == null) return 0;
    //         Double p1 = v1.calcularPrecioFinal();
    //         Double p2 = v2.calcularPrecioFinal();
    //         return p2.compareTo(p1);
    //     }
    // }
}
