package ar.edu.utn.frre.concesionaria;

import ar.edu.utn.frre.concesionaria.excepciones.PersistenciaException;
import ar.edu.utn.frre.concesionaria.modelo.Vehiculo;
import ar.edu.utn.frre.concesionaria.persistencia.IRepositorio;
import ar.edu.utn.frre.concesionaria.persistencia.RepositorioVehiculosArchivo;
import ar.edu.utn.frre.concesionaria.presentacion.MenuConsola;
import ar.edu.utn.frre.concesionaria.servicio.ConcesionariaServicio;

/**
 * Punto de Entrada Principal (Bootstrap y Main) del Sistema de Concesionaria Multimarcas.
 * <p>
 * Responsable de inicializar el entorno y coordinar el ensamblaje de las distintas
 * capas de la aplicación siguiendo los principios de la Arquitectura en Capas:
 * </p>
 * 
 * <h3>Ciclo de Inicialización (Inyección de Dependencias Manual):</h3>
 * <ol>
 *   <li><b>Capa de Datos / Persistencia:</b> Se instancia {@link RepositorioVehiculosArchivo}
 *       haciendo referencia a la interfaz {@link IRepositorio}&lt;{@link Vehiculo}&gt;.</li>
 *   <li><b>Capa de Negocio / Servicio:</b> Se inyecta la instancia del repositorio en
 *       {@link ConcesionariaServicio}, desacoplando la lógica de negocio de los detalles de I/O.</li>
 *   <li><b>Capa de Presentación / Vista:</b> Se inyecta el servicio en {@link MenuConsola},
 *       encargado exclusivo de la entrada de datos por teclado y salida por pantalla.</li>
 *   <li><b>Arranque del Sistema:</b> Se invoca el método {@code menu.iniciar()} para dar paso
 *       al bucle interactivo de opciones.</li>
 * </ol>
 * 
 * Cumple con el Eje Técnico N° 2: "Arquitectura en Capas: Diseño vs. Negocio".
 */
public class Main {

    /**
     * Método estático de arranque de la Máquina Virtual de Java (JVM).
     * 
     * @param args Argumentos de línea de comandos (no requeridos para esta aplicación).
     */
    public static void main(String[] args) {
        System.out.println("Iniciando Sistema de Gestión de Concesionaria Multimarcas...");

        try {
            // 1. Capa de Persistencia: Creación del repositorio genérico
            IRepositorio<Vehiculo> repositorio = new RepositorioVehiculosArchivo();

            // 2. Capa de Negocio: Inyección de persistencia en el servicio
            ConcesionariaServicio servicio = new ConcesionariaServicio(repositorio);

            // 3. Capa de Presentación: Menú de consola interactivo
            MenuConsola menu = new MenuConsola(servicio);

            // 4. Iniciar ejecución interactiva
            menu.iniciar();

        } catch (PersistenciaException e) {
            System.err.println("\n[ERROR FATAL DE INICIALIZACIÓN] No se pudo cargar el repositorio de datos.");
            System.err.println("Detalle: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("\n[ERROR FATAL INESPERADO] " + e.getMessage());
            e.printStackTrace();
        }
    }
}
