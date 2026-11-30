package ar.edu.utn.frre.concesionaria.persistencia;

import ar.edu.utn.frre.concesionaria.excepciones.PersistenciaException;
import ar.edu.utn.frre.concesionaria.modelo.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/*Implementación de Persistencia mediante Serialización Nativa de Objetos en Java.
  Implementa el contrato {@link IRepositorio} para la entidad {@link Vehiculo}.
 
Flujo de Trabajo y Clases Empleadas:
{@link java.io.File}: Representa y valida la existencia del archivo físico
        y de los directorios contenedores en el sistema de archivos del sistema operativo.
{@link java.io.FileOutputStream} &amp; {@link java.io.ObjectOutputStream}:
       Canalizan y transforman el grafo de objetos en memoria a una secuencia de bytes binarios
        escritos en disco mediante el método {@code writeObject()}.
{@link java.io.FileInputStream} &amp; {@link java.io.ObjectInputStream}:
        Leen la secuencia de bytes del archivo y reconstruyen exactamente las instancias en memoria
       mediante el método {@code readObject()}.
Patrón try-catch-finally con cierre explícito:Todo flujo abierto se cierra
        obligatoriamente dentro del bloque {@code finally} mediante {@code close()},
        garantizando la liberación inmediata de los descriptores de archivo del sistema operativo
        incluso en caso de excepciones imprevistas.
  
Ventaja Técnica para la Modificación de Código:
  Al utilizar la serialización nativa de Java, cualquier atributo nuevo incorporado a
 {@link Vehiculo} o a sus subclases se persiste y recupera automáticamente en disco
  sin necesidad de alterar analizadores manuales de cadenas de texto (como split o delimitadores).
 
 ¿Es un POJO o un JavaBean?</h3> Es un POJO, pero NO es un JavaBean:
 Es un objeto plano Java (POJO) que implementa la interfaz de persistencia {@link IRepositorio}.
 No es un JavaBean porque constituye un componente de infraestructura / acceso a datos (DAO/Repository),
 no representa una entidad de modelo de dominio y no expone su estado mediante propiedades JavaBean (getters/setters).

 Cumple con el Eje Técnico N° 11: "Persistencia de Datos (Archivos / BD SQL)".
 */
public class RepositorioVehiculosArchivo implements IRepositorio<Vehiculo> {

    /* =========================================================================
     * Modificación/EJEMPLO:cambiar el nombre o la ruta física del archivo de persistencia,
     * modificar esta constante o descomentar una ruta alternativa:
     * ========================================================================= */
   
    public static final String RUTA_ARCHIVO_DEFECTO = "data/stock_vehiculos.dat";
    // public static final String RUTA_ARCHIVO_DEFECTO = "data/mi_nuevo_stock.dat"; // Descomentar en Modificación

   // Ruta del archivo donde se guardan los datos.
    private final String rutaArchivo;

    /* Constructor por defecto: utiliza la ruta estándar "data/stock_vehiculos.dat". */
    public RepositorioVehiculosArchivo() {
        this(RUTA_ARCHIVO_DEFECTO);
    }

    /* Constructor con ruta personalizada.
     Permite instanciar repositorios apuntando a diferentes archivos físicos (útil para pruebas unitarias).
    @param rutaArchivo Ruta relativa o absoluta del archivo de persistencia.*/
    public RepositorioVehiculosArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        verificarOInicializarArchivo();
    }

    /*Verifica la existencia física del archivo de almacenamiento en disco.
     Si el archivo no existe, crea automáticamente los directorios requeridos
     y siembra un stock inicial con datos demostrativos para que el sistema
     sea inmediatamente operativo.*/
    private void verificarOInicializarArchivo() {
        File archivo = new File(this.rutaArchivo);
        if (!archivo.exists()) {
            File carpeta = archivo.getParentFile();
            if (carpeta != null && !carpeta.exists()) {
                carpeta.mkdirs();
            }
            // Sembrar datos de ejemplo la primera vez que corre el sistema
            sembrarDatosIniciales();
        }
    }

    /* Crea un conjunto de unidades de prueba iniciales (Autos, Camionetas y Motos)
      y las guarda en el archivo para contar con información de muestra.*/
    private void sembrarDatosIniciales() {
        List<Vehiculo> semilla = new ArrayList<Vehiculo>();
        semilla.add(new Auto("AF123AA", "Toyota", "Corolla", 2024, "Blanco Perlado", 28000000.0, CondicionVehiculo.NUEVO, 0, 4, TipoCarroceria.SEDAN));
        semilla.add(new Auto("AB456CD", "Volkswagen", "Golf TSI", 2020, "Gris Plata", 19500000.0, CondicionVehiculo.USADO, 48000, 5, TipoCarroceria.HATCHBACK));
        semilla.add(new Camioneta("AG789BB", "Toyota", "Hilux 4x4 SRV", 2025, "Rojo", 45000000.0, CondicionVehiculo.NUEVO, 0, 1000.0, true));
        semilla.add(new Camioneta("AD321CC", "Ford", "Ranger XLT", 2021, "Azul", 32000000.0, CondicionVehiculo.USADO, 72000, 1100.0, false));
        semilla.add(new Moto("A012DEF", "Honda", "CB 300F Twister", 2024, "Negro", 6200000.0, CondicionVehiculo.NUEVO, 0, 293, EstiloMoto.NAKED));
        semilla.add(new Moto("A034GHI", "Yamaha", "MT-07", 2022, "Gris Mate", 14800000.0, CondicionVehiculo.USADO, 15000, 689, EstiloMoto.DEPORTIVA));

        try {
            guardarTodos(semilla);
        } catch (PersistenciaException e) {
            System.err.println("Aviso al sembrar datos iniciales: " + e.getMessage());
        }
    }

    // =========================================================================
    // IMPLEMENTACIÓN DE IRepositorio<Vehiculo>
    // =========================================================================

       // Agrega el vehículo a la lista (o lo reemplaza si ya estaba) y reescribe el archivo.
    @Override
    public void guardar(Vehiculo vehiculo) throws PersistenciaException {
        if (vehiculo == null) {
            throw new PersistenciaException("No se puede guardar un vehículo nulo.");
        }
        List<Vehiculo> lista = cargarTodos();
        int indice = lista.indexOf(vehiculo);
        if (indice >= 0) {
            lista.set(indice, vehiculo);
        } else {
            lista.add(vehiculo);
        }
        guardarTodos(lista);
    }

   // Busca el vehículo por patente, lo saca de la lista y reescribe el archivo.
    @Override
    public void eliminar(String patente) throws PersistenciaException {
        if (patente == null) {
            return;
        }
        List<Vehiculo> lista = cargarTodos();
        boolean encontrado = false;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getPatente().equalsIgnoreCase(patente.trim())) {
                lista.remove(i);
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            guardarTodos(lista);
        }
    }

    // Escribe la lista completa en el archivo (serialización).
    @Override
    public void guardarTodos(List<Vehiculo> lista) throws PersistenciaException {
        ObjectOutputStream out = null;
        try {
            File f = new File(this.rutaArchivo);
            out = new ObjectOutputStream(new FileOutputStream(f));
            // Escribe la lista completa serializada (java 7, página 19)
            out.writeObject(lista);
        } catch (IOException e) {
            throw new PersistenciaException("Error al guardar en el archivo de persistencia: " + e.getMessage(), e);
        } finally {
            // Cierre seguro del flujo en finally para evitar fugas de memoria y descriptores
            if (out != null) {
                try {
                    out.close();
                } catch (IOException e) {
                    System.err.println("Error al cerrar ObjectOutputStream: " + e.getMessage());
                }
            }
        }
    }

    
     // Lee el archivo y devuelve la lista de vehículos.
     // Si el archivo no existe o está vacío, devuelve una lista vacía.
    @SuppressWarnings("unchecked")
    @Override
    public List<Vehiculo> cargarTodos() throws PersistenciaException {
        List<Vehiculo> lista = new ArrayList<Vehiculo>();
        File f = new File(this.rutaArchivo);

        if (!f.exists() || f.length() == 0) {
            return lista;
        }

        ObjectInputStream in = null;
        try {
            in = new ObjectInputStream(new FileInputStream(f));
            // Recupera la lista mediante readObject (java 7, página 19)
            // Se realiza un casting explícito seguro porque en Java readObject() retorna Object
            lista = (List<Vehiculo>) in.readObject();
        } catch (IOException e) {
            throw new PersistenciaException("Error de lectura en archivo de persistencia: " + e.getMessage(), e);
        } catch (ClassNotFoundException e) {
            throw new PersistenciaException("Clase no encontrada al deserializar: " + e.getMessage(), e);
        } finally {
            // Cierre seguro del flujo en finally
            if (in != null) {
                try {
                    in.close();
                } catch (IOException e) {
                    System.err.println("Error al cerrar ObjectInputStream: " + e.getMessage());
                }
            }
        }

        return lista;
    }
}
