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

/* Capa de Lógica de Negocio y Servicio: ConcesionariaServicio
  Centraliza y coordina todas las reglas comerciales, validaciones de dominio,
  cálculos de inventario y administración del catálogo de vehículos.

Principios Arquitectónicos y Estructuras de Datos:
 Separación de Responsabilidades (Diseño vs. Negocio): No contiene ninguna
        sentencia de entrada/salida por consola ({@code Scanner}, {@code System.out.println}),
        garantizando total independencia respecto a la interfaz de usuario.
Inyección de Dependencias:Recibe la interfaz genérica {@link IRepositorio}
        en su constructor, desacoplándose del soporte físico de almacenamiento.
 Arquitectura Dual de Colecciones Java (Eje 10): {@link java.util.ArrayList}: Mantiene el orden de los elementos,
              permite iteraciones ordenadas y habilita ordenamientos dinámicos mediante
              {@link java.util.Collections#sort(List)} y {@link java.util.Collections#sort(List, Comparator)}.
{@link java.util.HashMap}:Indexa cada vehículo por su clave única (Patente en mayúsculas),
              permitiendo búsquedas y validaciones de existencia en tiempo constante O(1).

 ¿Es un POJO o un JavaBean?Es un POJO, pero NO es un JavaBean:
 ¿Por qué es un POJO (Plain Old Java Object)?Porque es un objeto Java simple y ordinario,
        sin dependencias de librerías externas o anotaciones de frameworks como Spring (@Service) o EJB (@Stateless).
        Toda la lógica está escrita en Java estándar.
¿Por qué NO es un JavaBean?No posee constructor vacío por defecto:</b> Requiere obligatoriamente un parámetro
              ({@link IRepositorio}) en su constructor para garantizar la Inyección de Dependencias
             y asegurar que el servicio nunca quede en un estado incompleto o nulo.
No implementa {@link java.io.Serializable}: Las clases de servicio y lógica de negocio
              no representan datos transportables ni entidades serializables, sino componentes de procesamiento.
No expone getters/setters para sus campos internos: La lista de stock y el mapa indexado
              están celosamente protegidos dentro del servicio; no se proveen setters que permitan reemplazarlos desde afuera,
              garantizando la integridad de las reglas del negocio
 Cumple con los Ejes Técnicos N° 2 ("Diseño vs. Negocio"), N° 6 ("Manejo de Excepciones") y N° 10 ("Colecciones & Sobreescritura de Métodos").*/
public class ConcesionariaServicio {

    // Objeto que guarda y lee los datos (llega por el constructor).
    private final IRepositorio<Vehiculo> repositorio;
    
    // Lista con todos los vehículos en memoria.
    private final List<Vehiculo> listaStock;
    
    // Mapa para buscar por patente (la clave es la patente en mayúsculas).
    private final Map<String, Vehiculo> indiceStock;

    // Recibe el repositorio, crea las colecciones y carga los datos guardados.
    public ConcesionariaServicio(IRepositorio<Vehiculo> repositorio) throws PersistenciaException {
        if (repositorio == null) {
            throw new IllegalArgumentException("El repositorio de persistencia no puede ser nulo.");
        }
        this.repositorio = repositorio;
        this.listaStock = new ArrayList<Vehiculo>();
        this.indiceStock = new HashMap<String, Vehiculo>();

        // Carga los datos guardados
        recargarDesdeRepositorio();
    }

    // Vacía las colecciones y las vuelve a llenar leyendo el archivo.
    public void recargarDesdeRepositorio() throws PersistenciaException {
        this.listaStock.clear();
        this.indiceStock.clear();

        List<Vehiculo> cargados = this.repositorio.cargarTodos();
        for (Vehiculo v : cargados) {
            this.listaStock.add(v);
            this.indiceStock.put(v.getPatente().toUpperCase(), v);
        }
    }

    // ----- VALIDACIONES -----

    // MODIFICACIÓN/ejemplo: si piden una validación o excepción nueva
    // (ej: no aceptar vehículos anteriores a 2005, o un precio máximo),
    // descomentar las líneas dentro de validarDatosVehiculo.

    // Revisa que los datos del vehículo sean correctos. Si algo está mal, lanza DatoInvalidoException con el motivo.
    // Controla: patente (mínimo 6 caracteres), marca y modelo no vacíos, año entre 1980 y 2027,
    // precio mayor a 0, nuevo sin km y usado con km mayor a 0.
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

        // ----- MODIFICACIÓN/ejemplo: validaciones extra (descomentar si las piden) -----
        // if (v.getAnio() < 2005) {
        //     throw new DatoInvalidoException("La concesionaria no admite unidades anteriores al año 2005.");
        // }
        // if (v.getPrecioBase() > 150000000.0) {
        //     throw new DatoInvalidoException("El precio base ($" + v.getPrecioBase() + ") excede el tope asegurado ($150.000.000).");
        // }
    }

    // Registra un vehículo nuevo: valida los datos, verifica que la patente no esté repetida,
    // lo agrega a la lista y al mapa, y lo guarda en el archivo.
    public void registrarVehiculo(Vehiculo vehiculo) throws ConcesionariaException {
        validarDatosVehiculo(vehiculo);

        String clavePatente = vehiculo.getPatente().toUpperCase();
        if (this.indiceStock.containsKey(clavePatente)) {
            throw new VehiculoDuplicadoException(clavePatente);
        }

        // Se agrega en la lista y en el mapa
        this.listaStock.add(vehiculo);
        this.indiceStock.put(clavePatente, vehiculo);

        // Se guarda en el archivo
        this.repositorio.guardar(vehiculo);
    }

    // Busca un vehículo por patente en el mapa. Si no existe, lanza VehiculoNoEncontradoException.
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

    // Elimina el vehículo de la lista, del mapa y del archivo.
    public void eliminarVehiculo(String patente) throws ConcesionariaException {
        Vehiculo v = buscarPorPatente(patente);
        this.indiceStock.remove(v.getPatente().toUpperCase());
        this.listaStock.remove(v);
        this.repositorio.eliminar(v.getPatente());
    }

    // Devuelve una copia de la lista (así nadie de afuera puede modificar la original).
    public List<Vehiculo> obtenerTodos() {
        return new ArrayList<Vehiculo>(this.listaStock);
    }

    // Devuelve cuántos vehículos hay en stock.
    public int getCantidadTotal() {
        return this.listaStock.size();
    }

    // ----- FILTROS -----

    // MODIFICACIÓN: si piden un filtro nuevo (ej: por color o por rango de años),
    // descomentar los métodos de abajo.

    // // Filtra los vehículos por color.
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

    // // Filtra los vehículos por rango de años.
    // public List<Vehiculo> filtrarPorRangoAnio(int anioDesde, int anioHasta) {
    //     List<Vehiculo> filtrados = new ArrayList<Vehiculo>();
    //     for (Vehiculo v : this.listaStock) {
    //         if (v.getAnio() >= anioDesde && v.getAnio() <= anioHasta) {
    //             filtrados.add(v);
    //         }
    //     }
    //     return filtrados;
    // }

    // Devuelve los vehículos de un tipo (AUTO, CAMIONETA o MOTO).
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

    // Devuelve solo los nuevos o solo los usados.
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

    // Devuelve los vehículos cuyo precio final está entre el mínimo y el máximo.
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

    // Devuelve los vehículos cuya marca contiene el texto buscado (sin importar mayúsculas).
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

    // ----- ORDENAMIENTOS -----

    // Ordena la lista por precio base, usando el compareTo de Vehiculo (Comparable).
    public void ordenarPorPrecioNatural() {
        Collections.sort(this.listaStock);
    }

    // Ordena la lista con el Comparator que se le pase (marca/modelo, año o km).
    public void ordenarPorCriterio(Comparator<Vehiculo> comparador) {
        if (comparador != null) {
            Collections.sort(this.listaStock, comparador);
        }
    }

    // ----- DESCUENTOS Y TOTALES -----

    // Aplica un descuento (entre 1% y 50%) a un vehículo y guarda el cambio.
    public void aplicarDescuentoAVehiculo(String patente, double porcentaje) throws ConcesionariaException {
        if (porcentaje <= 0 || porcentaje > 50) {
            throw new DatoInvalidoException("El porcentaje de descuento debe situarse entre 1% y 50%.");
        }
        Vehiculo v = buscarPorPatente(patente);
        v.aplicarDescuento(porcentaje);
        this.repositorio.guardar(v);
    }

    // Suma el precio final de todos los vehículos.
    public double calcularValorTotalStock() {
        double total = 0.0;
        for (Vehiculo v : this.listaStock) {
            total += v.calcularPrecioFinal();
        }
        return total;
    }

    // Guarda en el archivo toda la lista actual.
    public void guardarCambiosEnDisco() throws PersistenciaException {
        this.repositorio.guardarTodos(this.listaStock);
    }
}
