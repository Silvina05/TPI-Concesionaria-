package ar.edu.utn.frre.concesionaria.modelo;

/* Interfaz de Comportamiento: Vendible
 Define el contrato o protocolo comercial que debe implementar cualquier elemento o bien
 susceptible de ser vendido dentro del sistema de la concesionaria. 

 Principios y Objetivos Técnicos:
  Desacoplamiento:Permite tratar a cualquier bien comercializable de manera
        uniforme a través de una referencia a la interfaz, sin importar la jerarquía de herencia
        concreta a la que pertenezca.
 Cálculo de Precios y Reglas de Negocio:Estandariza la obtención del precio
        base de lista, la aplicación de descuentos promocionales y el cálculo del precio
        final liquidado (incluyendo alícuotas o impuestos correspondientes).
 Cumple con el Eje Técnico N° 5 de la cátedra: "Interfaces de Comportamiento".*/
public interface Vendible {

    // Calcula el precio final de venta.
    double calcularPrecioFinal();

     // Aplica un descuento en porcentaje.
    void aplicarDescuento(double porcentaje);

   // Devuelve el precio base (de lista).
    double getPrecioBase();
}
