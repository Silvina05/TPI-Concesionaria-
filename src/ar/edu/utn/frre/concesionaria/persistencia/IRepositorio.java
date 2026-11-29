package ar.edu.utn.frre.concesionaria.persistencia;

import ar.edu.utn.frre.concesionaria.excepciones.PersistenciaException;
import java.util.List;

/**
 * Interfaz Genérica del Patrón Repositorio: IRepositorio&lt;T&gt;
 * <p>
 * Define el contrato abstracto de persistencia y acceso a datos para cualquier
 * entidad administrada por el sistema, empleando tipado paramétrico genérico (&lt;T&gt;).
 * </p>
 * 
 * <h3>Beneficios de Diseño Arquitectónico:</h3>
 * <ul>
 *   <li><b>Inversión de Dependencias (DIP) y Desacoplamiento:</b> La capa de negocio
 *       ({@code ConcesionariaServicio}) no depende de los detalles concretos de cómo o dónde
 *       se guardan los datos (archivo binario, base de datos SQL o memoria), sino únicamente
 *       de esta abstracción.</li>
 *   <li><b>Genéricos (Generics):</b> Provee seguridad de tipos en tiempo de compilación,
 *       eliminando castings manuales inseguros al recuperar o persistir entidades.</li>
 *   <li><b>Facilidad de Intercambio:</b> Permite sustituir la implementación basada en archivos
 *       por una basada en JDBC/SQL sin modificar una sola línea de la capa de servicio.</li>
 * </ul>
 * 
 * Cumple con los Ejes Técnicos N° 2 ("Arquitectura en Capas: Diseño vs. Negocio")
 * y N° 12 ("Uso de Genéricos - Generics").
 * 
 * @param <T> Tipo de entidad de dominio gestionada por el repositorio (ej: {@code Vehiculo}).
 */
public interface IRepositorio<T> {

    /**
     * Guarda o actualiza una entidad individual en el medio de almacenamiento permanente.
     * Si la entidad ya existe (evaluado por su método {@code equals}), actualiza su estado;
     * de lo contrario, la incorpora.
     * 
     * @param entidad Objeto a almacenar.
     * @throws PersistenciaException Si ocurre una falla en el medio físico de almacenamiento.
     */
    void guardar(T entidad) throws PersistenciaException;

    /**
     * Elimina una entidad del medio de persistencia a partir de su clave unívoca.
     * 
     * @param id Clave identificatoria de la entidad a eliminar (ej: patente).
     * @throws PersistenciaException Si ocurre un fallo durante la operación de I/O.
     */
    void eliminar(String id) throws PersistenciaException;

    /**
     * Sobrescribe el almacenamiento completo con la lista de entidades provista.
     * 
     * @param lista Colección completa de elementos a persistir.
     * @throws PersistenciaException Si se produce un error durante la escritura en el soporte.
     */
    void guardarTodos(List<T> lista) throws PersistenciaException;

    /**
     * Recupera y carga la totalidad de las entidades almacenadas en el medio físico.
     * 
     * @return Lista con los objetos reconstituidos en memoria.
     * @throws PersistenciaException Si el archivo no existe, está corrupto o la clase no puede deserializarse.
     */
    List<T> cargarTodos() throws PersistenciaException;
}
