package ar.edu.utn.frre.concesionaria;

import ar.edu.utn.frre.concesionaria.excepciones.PersistenciaException;
import ar.edu.utn.frre.concesionaria.modelo.Vehiculo;
import ar.edu.utn.frre.concesionaria.persistencia.IRepositorio;
import ar.edu.utn.frre.concesionaria.persistencia.RepositorioVehiculosArchivo;
import ar.edu.utn.frre.concesionaria.presentacion.MenuConsola;
import ar.edu.utn.frre.concesionaria.servicio.ConcesionariaServicio;

//Clase principal: acá empieza el programa.
//Arma las 3 capas (repositorio → servicio → menú) y las conecta entre si
public class Main {

    // Punto de entrada: crea las capas y abre el menu
    // Si algo falla al iniciar, muestra el error
    public static void main(String[] args) {
        System.out.println("Iniciando Sistema de Gestión de Concesionaria Multimarcas...");

        try {
            // 1. Capa de Persistencia: Creación del repositorio genérico. Se encarga de guardar y leer el archivo
            IRepositorio<Vehiculo> repositorio = new RepositorioVehiculosArchivo();

            // 2. Capa de Negocio: Inyección de persistencia en el servicio. Tiene las reglas y usa el repositorio
            ConcesionariaServicio servicio = new ConcesionariaServicio(repositorio);

            // 3. Capa de Presentación: Menú de consola interactivo, lo que ve y usa el usuario en la consola
            MenuConsola menu = new MenuConsola(servicio);

            // 4. Iniciar ejecución interactiva(Arranca el programa)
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
