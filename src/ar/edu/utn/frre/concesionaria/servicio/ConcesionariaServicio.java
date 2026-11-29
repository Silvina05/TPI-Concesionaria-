package ar.edu.utn.frre.concesionaria.servicio;

import ar.edu.utn.frre.concesionaria.excepciones.*;
import ar.edu.utn.frre.concesionaria.modelo.CondicionVehiculo;
import ar.edu.utn.frre.concesionaria.modelo.TipoVehiculo;
import ar.edu.utn.frre.concesionaria.modelo.Vehiculo;
import ar.edu.utn.frre.concesionaria.persistencia.IRepositorio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Capa de Lógica de Negocio y Servicio: ConcesionariaServicio
 * <p>
 * Centraliza y coordina todas las reglas comerciales, validaciones de dominio,
 * cálculos de inventario y administración del catálogo de vehículos.
 * </p>
 * 
 * <h3>Principios Arquitectónicos y Estructuras de Datos:</h3>
 * <ul>
 *   <li><b>Separación de Responsabilidades (Diseño vs. Negocio):</b> No contiene ninguna
 *       sentencia de entrada/salida por consola ({@code Scanner}, {@code System.out.println}),
 *       garantizando total independencia respecto a la interfaz de usuario.</li>
 *   <li><b>Inyección de Dependencias:</b> Recibe la interfaz genérica {@link IRepositorio}
 *       en su constructor, desacoplándose del soporte físico de almacenamiento.</li>
 *   <li><b>Arquitectura Dual de Colecciones Java (Eje 10):</b>
 *       <ol>
 *         <li><b>{@link java.util.ArrayList}:</b> Mantiene el orden de los elementos,
 *             permite iteraciones ordenadas y habilita ordenamientos dinámicos mediante
 *             {@link java.util.Collections#sort(List)} y {@link java.util.Collections#sort(List, Comparator)}.</li>
 *         <li><b>{@link java.util.HashMap}:</b> Indexa cada vehículo por su clave única (Patente en mayúsculas),
 *             permitiendo búsquedas y validaciones de existencia en tiempo constante <i>O(1)</i>.</li>
 *       </ol>
 *   </li>
 * </ul>
 * 
 * <h3>Distinción Conceptual: ¿Es un POJO o un JavaBean?</h3>
 * <p>
 * <b>Es un POJO, pero NO es un JavaBean:</b>
 * </p>
 * <ul>
 *   <li><b>¿Por qué es un POJO (Plain Old Java Object)?</b> Porque es un objeto Java simple y ordinario,
 *       sin dependencias de librerías externas o anotaciones de frameworks como Spring (@Service) o EJB (@Stateless).
 *       Toda la lógica está escrita en Java estándar.</li>
 *   <li><b>¿Por qué NO es un JavaBean?</b>
 *       <ol>
 *         <li><b>No posee constructor vacío por defecto:</b> Requiere obligatoriamente un parámetro
 *             ({@link IRepositorio}) en su constructor para garantizar la Inyección de Dependencias
 *             y asegurar que el servicio nunca quede en un estado incompleto o nulo.</li>
 *         <li><b>No implementa {@link java.io.Serializable}:</b> Las clases de servicio y lógica de negocio
 *             no representan datos transportables ni entidades serializables, sino componentes de procesamiento.</li>
 *         <li><b>No expone getters/setters para sus campos internos:</b> La lista de stock y el mapa indexado
 *             están celosamente protegidos dentro del servicio; no se proveen setters que permitan reemplazarlos desde afuera,
 *             garantizando la integridad de las reglas del negocio.</li>
 *       </ol>
 *   </li>
 * </ul>
 * 
 * Cumple con los Ejes Técnicos N° 2 ("Diseño vs. Negocio"), N° 6 ("Manejo de Excepciones")
 * y N° 10 ("Colecciones & Sobreescritura de Métodos").
 */
public class ConcesionariaServicio {

    /** Repositorio de persistencia inyectado. */
    private final IRepositorio<Vehiculo> repositorio;
    
    /** Colección secuencial para listados, filtros y ordenamientos. */
    private final List<Vehiculo> listaStock;
    
    /** Índice asociativo clave-valor (Patente -> Vehiculo) para búsquedas instantáneas O(1). */
    private final Map<String, Vehiculo> indiceStock;

    /**
     * Constructor principal con inyección de dependencias del repositorio.
     * Carga el stock persistido inicialmente y sincroniza ambas colecciones en memoria.
     * 
     * @param repositorio Soporte de almacenamiento que implementa {@link IRepositorio}.
     * @throws PersistenciaException Si ocurre una falla crítica al leer los datos iniciales.
     */
    public ConcesionariaServicio(IRepositorio<Vehiculo> repositorio) throws PersistenciaException {
        if (repositorio == null) {
            throw new IllegalArgumentException("El repositorio de persistencia no puede ser nulo.");
        }
        this.repositorio = repositorio;
        this.listaStock = new ArrayList<Vehiculo>();
        this.indiceStock = new HashMap<String, Vehiculo>();

        // Cargar datos persistidos y sincronizar el HashMap
        recargarDesdeRepositorio();
    }

    /**
     * Vuelve a consultar el medio de almacenamiento permanente y reconstruye
     * sincronizadamente tanto la Lista como el HashMap en memoria.
     * 
     * @throws PersistenciaException Si se produce un error durante la lectura física.
     */
    public void recargarDesdeRepositorio() throws PersistenciaException {
        this.listaStock.clear();
        this.indiceStock.clear();

        List<Vehiculo> cargados = this.repositorio.cargarTodos();
        for (Vehiculo v : cargados) {
            this.listaStock.add(v);
            this.indiceStock.put(v.getPatente().toUpperCase(), v);
        }
    }

    // =========================================================================
    // REGLAS DE NEGOCIO Y VALIDACIONES (EJE 6)
    // =========================================================================

    /* =========================================================================
     * Modificación:
     * Si solicitan agregar una nueva validación o lanzar una nueva excepción
     * (por ejemplo: no admitir vehículos anteriores al año 2005, o precio máximo tope),
     * solo descomentar las líneas correspondientes dentro del método validarDatosVehiculo:
     * ========================================================================= */

    /**
     * Valida de forma rigurosa la consistencia de los datos del vehículo antes de admitir
     * su incorporación al inventario.
     * 
     * @param v Instancia de vehículo a auditar.
     * @throws DatoInvalidoException Si cualquiera de los campos viola las restricciones comerciales.
     */
    private void validarDatosVehiculo(Vehiculo v) throws DatoInvalidoException {
        if (v == null) {
            throw new DatoInvalidoException("El vehículo a registrar no puede ser nulo.");
        }
        if (v.getPatente() == null || v.getPatente().trim().length() < 6) {
            throw new DatoInvalidoException("La patente '" + v.getPatente() + "' es inválida (debe contener al menos 6 caracteres alfanuméricos).");
        }
        if (v.getMarca() == null || v.getMarca().trim().isEmpty()) {
            throw new DatoInvalidoException("La marca del vehículo no puede estar vacía.");
        }
        if (v.getModelo() == null || v.getModelo().trim().isEmpty()) {
            throw new DatoInvalidoException("El modelo del vehículo no puede estar vacío.");
        }
        if (v.getAnio() == null || v.getAnio() < 1980 || v.getAnio() > 2027) {
            throw new DatoInvalidoException("El año de fabricación (" + v.getAnio() + ") está fuera del rango permitido (1980 - 2027).");
        }
        if (v.getPrecioBase() <= 0) {
            throw new DatoInvalidoException("El precio base de lista ($" + v.getPrecioBase() + ") debe ser estrictamente positivo.");
        }
        if (v.getCondicion() == null) {
            throw new DatoInvalidoException("Debe especificar la condición del vehículo (NUEVO o USADO).");
        }
        if (v.getCondicion() == CondicionVehiculo.NUEVO && v.getKilometraje() != null && v.getKilometraje() > 0) {
            throw new DatoInvalidoException("Una unidad Nueva (0 Km) no puede tener kilometraje registrado (" + v.getKilometraje() + " km).");
        }
        if (v.getCondicion() == CondicionVehiculo.USADO && (v.getKilometraje() == null || v.getKilometraje() <= 0)) {
            throw new DatoInvalidoException("Una unidad Usada debe tener un kilometraje mayor a 0.");
        }

        // =====================================================================
        // Modificación: Reglas adicionales de validación (descomentar si se solicitan)
        // =====================================================================
        // if (v.getAnio() < 2005) {
        //     throw new DatoInvalidoException("La concesionaria no admite unidades anteriores al año 2005.");
        // }
        // if (v.getPrecioBase() > 150000000.0) {
        //     throw new DatoInvalidoException("El precio base ($" + v.getPrecioBase() + ") excede el tope asegurado ($150.000.000).");
        // }
    }

    /**
     * Registra un nuevo vehículo en el inventario garantizando unicidad de patente
     * y coherencia de datos. Si supera las validaciones, se añade a ambas colecciones
     * y se persiste en disco.
     * 
     * @param vehiculo Unidad a registrar.
     * @throws ConcesionariaException Si los datos son inválidos o la patente ya existe.
     */
    public void registrarVehiculo(Vehiculo vehiculo) throws ConcesionariaException {
        validarDatosVehiculo(vehiculo);

        String clavePatente = vehiculo.getPatente().toUpperCase();
        if (this.indiceStock.containsKey(clavePatente)) {
            throw new VehiculoDuplicadoException(clavePatente);
        }

        // Agregar en ambas estructuras de colección
        this.listaStock.add(vehiculo);
        this.indiceStock.put(clavePatente, vehiculo);

        // Persistir en archivo
        this.repositorio.guardar(vehiculo);
    }

    /**
     * Localiza un vehículo de forma inmediata a través del mapa indexado O(1) por patente.
     * 
     * @param patente Matrícula a consultar.
     * @return El vehículo localizado.
     * @throws VehiculoNoEncontradoException Si no existe ninguna unidad con esa patente.
     */
    public Vehiculo buscarPorPatente(String patente) throws VehiculoNoEncontradoException {
        if (patente == null || patente.trim().isEmpty()) {
            throw new VehiculoNoEncontradoException("VACÍA");
        }
        Vehiculo encontrado = this.indiceStock.get(patente.trim().toUpperCase());
        if (encontrado == null) {
            throw new VehiculoNoEncontradoException(patente.trim().toUpperCase());
        }
        return encontrado;
    }

    /**
     * Da de baja un vehículo del stock tanto en las colecciones en memoria como en el almacenamiento físico.
     * 
     * @param patente Matrícula del vehículo a eliminar.
     * @throws ConcesionariaException Si el vehículo no existe o falla la persistencia.
     */
    public void eliminarVehiculo(String patente) throws ConcesionariaException {
        Vehiculo v = buscarPorPatente(patente);
        this.indiceStock.remove(v.getPatente().toUpperCase());
        this.listaStock.remove(v);
        this.repositorio.eliminar(v.getPatente());
    }

    /**
     * Retorna una copia superficial (defensive copy) de la lista completa de stock
     * para preservar la encapsulación de la lista interna.
     * 
     * @return Nueva lista con los vehículos disponibles.
     */
    public List<Vehiculo> obtenerTodos() {
        return new ArrayList<Vehiculo>(this.listaStock);
    }

    /**
     * Retorna el número total de vehículos actualmente en inventario.
     * 
     * @return Cantidad de unidades en existencia.
     */
    public int getCantidadTotal() {
        return this.listaStock.size();
    }

    // =========================================================================
    // FILTRADOS DE COLECCIONES (EJE 10)
    // =========================================================================

    /* =========================================================================
     * Modificación:
     * Si solicitan modificar o agregar un nuevo método de filtrado
     * (por ejemplo: filtrar por Color, o filtrar por Rango de Años),
     * solo descomentar los métodos indicados a continuación:
     * ========================================================================= */

    // /**
    //  * Filtra unidades coincidentes con un color específico de carrocería.
    //  * 
    //  * @param colorBuscado Color a localizar (no sensible a mayúsculas).
    //  * @return Lista con los vehículos del color indicado.
    //  */
    // public List<Vehiculo> filtrarPorColor(String colorBuscado) {
    //     List<Vehiculo> filtrados = new ArrayList<Vehiculo>();
    //     if (colorBuscado == null || colorBuscado.trim().isEmpty()) return filtrados;
    //     for (Vehiculo v : this.listaStock) {
    //         if (v.getColor().equalsIgnoreCase(colorBuscado.trim())) {
    //             filtrados.add(v);
    //         }
    //     }
    //     return filtrados;
    // }

    // /**
    //  * Filtra unidades cuyo año de fabricación se encuentre dentro del rango especificado.
    //  * 
    //  * @param anioDesde Año inicial inclusivo.
    //  * @param anioHasta Año final inclusivo.
    //  * @return Lista con los vehículos comprendidos en el período.
    //  */
    // public List<Vehiculo> filtrarPorRangoAnio(int anioDesde, int anioHasta) {
    //     List<Vehiculo> filtrados = new ArrayList<Vehiculo>();
    //     for (Vehiculo v : this.listaStock) {
    //         if (v.getAnio() >= anioDesde && v.getAnio() <= anioHasta) {
    //             filtrados.add(v);
    //         }
    //     }
    //     return filtrados;
    // }

    /**
     * Filtra el stock por tipo de vehículo (AUTO, CAMIONETA, MOTO).
     * 
     * @param tipo Categoría buscada.
     * @return Lista con los vehículos coincidentes.
     */
    public List<Vehiculo> filtrarPorTipo(TipoVehiculo tipo) {
        List<Vehiculo> filtrados = new ArrayList<Vehiculo>();
        if (tipo == null) return filtrados;

        for (Vehiculo v : this.listaStock) {
            if (v.getTipo() == tipo) {
                filtrados.add(v);
            }
        }
        return filtrados;
    }

    /**
     * Filtra el catálogo por condición comercial de la unidad (NUEVO o USADO).
     * 
     * @param condicion Condición requerida.
     * @return Lista de vehículos que cumplen con la condición.
     */
    public List<Vehiculo> filtrarPorCondicion(CondicionVehiculo condicion) {
        List<Vehiculo> filtrados = new ArrayList<Vehiculo>();
        if (condicion == null) return filtrados;

        for (Vehiculo v : this.listaStock) {
            if (v.getCondicion() == condicion) {
                filtrados.add(v);
            }
        }
        return filtrados;
    }

    /**
     * Filtra vehículos cuyo precio final de venta se sitúe dentro de un rango cerrado [min, max].
     * 
     * @param precioMinimo Límite inferior de precio final.
     * @param precioMaximo Límite superior de precio final.
     * @return Lista de unidades dentro del margen presupuestario.
     */
    public List<Vehiculo> filtrarPorRangoPrecio(double precioMinimo, double precioMaximo) {
        List<Vehiculo> filtrados = new ArrayList<Vehiculo>();
        for (Vehiculo v : this.listaStock) {
            double finalVenta = v.calcularPrecioFinal();
            if (finalVenta >= precioMinimo && finalVenta <= precioMaximo) {
                filtrados.add(v);
            }
        }
        return filtrados;
    }

    /**
     * Filtra vehículos por coincidencia parcial en el texto de la Marca (búsqueda no sensible a mayúsculas).
     * 
     * @param textoMarca Cadena o fragmento del fabricante a buscar.
     * @return Lista con los vehículos cuya marca contiene el texto indicado.
     */
    public List<Vehiculo> filtrarPorMarca(String textoMarca) {
        List<Vehiculo> filtrados = new ArrayList<Vehiculo>();
        if (textoMarca == null || textoMarca.trim().isEmpty()) return filtrados;

        String busqueda = textoMarca.trim().toLowerCase();
        for (Vehiculo v : this.listaStock) {
            if (v.getMarca().toLowerCase().contains(busqueda)) {
                filtrados.add(v);
            }
        }
        return filtrados;
    }

    // =========================================================================
    // ORDENAMIENTOS DE COLECCIONES (EJE 10)
    // =========================================================================

    /**
     * Ordena la lista de vehículos según su orden natural implementado
     * a través de {@link Comparable} (de menor a mayor por Precio Base de lista).
     */
    public void ordenarPorPrecioNatural() {
        Collections.sort(this.listaStock);
    }

    /**
     * Ordena dinámicamente la lista de vehículos aplicando un comparador específico.
     * 
     * @param comparador Instancia que implementa {@link Comparator}.
     */
    public void ordenarPorCriterio(Comparator<Vehiculo> comparador) {
        if (comparador != null) {
            Collections.sort(this.listaStock, comparador);
        }
    }

    // =========================================================================
    // OPERACIONES COMERCIALES Y ESTADÍSTICAS
    // =========================================================================

    /**
     * Aplica un descuento porcentual a un vehículo individual y persiste la actualización en disco.
     * 
     * @param patente Matrícula del vehículo a bonificar.
     * @param porcentaje Deducción comercial a aplicar (entre 1% y 50%).
     * @throws ConcesionariaException Si el porcentaje es inválido o no existe la unidad.
     */
    public void aplicarDescuentoAVehiculo(String patente, double porcentaje) throws ConcesionariaException {
        if (porcentaje <= 0 || porcentaje > 50) {
            throw new DatoInvalidoException("El porcentaje de descuento debe situarse entre 1% y 50%.");
        }
        Vehiculo v = buscarPorPatente(patente);
        v.aplicarDescuento(porcentaje);
        this.repositorio.guardar(v);
    }

    /**
     * Calcula la suma total acumulada en pesos del valor de venta final de todas las unidades disponibles.
     * 
     * @return Importe económico total del stock comercializable.
     */
    public double calcularValorTotalStock() {
        double total = 0.0;
        for (Vehiculo v : this.listaStock) {
            total += v.calcularPrecioFinal();
        }
        return total;
    }

    /**
     * Escribe y sincroniza de forma explícita el estado actual de la lista en el almacenamiento permanente.
     * 
     * @throws PersistenciaException Si ocurre una falla de E/S al escribir en el disco.
     */
    public void guardarCambiosEnDisco() throws PersistenciaException {
        this.repositorio.guardarTodos(this.listaStock);
    }
}
