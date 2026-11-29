package ar.edu.utn.frre.concesionaria.modelo;

/**
 * Interfaz de Comportamiento: Vendible
 * <p>
 * Define el contrato o protocolo comercial que debe implementar cualquier elemento o bien
 * susceptible de ser vendido dentro del sistema de la concesionaria.
 * </p>
 * 
 * <h3>Principios y Objetivos Técnicos:</h3>
 * <ul>
 *   <li><b>Desacoplamiento:</b> Permite tratar a cualquier bien comercializable de manera
 *       uniforme a través de una referencia a la interfaz, sin importar la jerarquía de herencia
 *       concreta a la que pertenezca.</li>
 *   <li><b>Cálculo de Precios y Reglas de Negocio:</b> Estandariza la obtención del precio
 *       base de lista, la aplicación de descuentos promocionales y el cálculo del precio
 *       final liquidado (incluyendo alícuotas o impuestos correspondientes).</li>
 * </ul>
 * 
 * Cumple con el Eje Técnico N° 5 de la cátedra: "Interfaces de Comportamiento".
 */
public interface Vendible {

    /**
     * Calcula el precio final de venta al público en moneda de curso legal,
     * incorporando las particularidades de la categoría (alícuotas impositivas, aranceles)
     * y las bonificaciones o depreciaciones según el estado de uso de la unidad.
     * 
     * @return Importe final de venta liquidado.
     */
    double calcularPrecioFinal();

    /**
     * Aplica un porcentaje de descuento comercial directo sobre el precio base de la unidad.
     * 
     * @param porcentaje Valor porcentual entre 1 y 100 a deducir del precio base.
     */
    void aplicarDescuento(double porcentaje);

    /**
     * Obtiene el valor base de lista del bien comercializable.
     * 
     * @return Precio base numérico de lista.
     */
    double getPrecioBase();
}
