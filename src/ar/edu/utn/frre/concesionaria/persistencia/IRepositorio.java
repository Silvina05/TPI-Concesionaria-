package ar.edu.utn.frre.concesionaria.persistencia;

import ar.edu.utn.frre.concesionaria.excepciones.PersistenciaException;
import java.util.List;

// Interfaz (contrato) de persistencia: dice QUÉ se puede hacer (guardar, eliminar, cargar)
// pero no CÓMO. Es genérica: <T> es el tipo de objeto que guarda (acá, Vehiculo).
// Así se puede cambiar el archivo por una base de datos sin tocar el resto del programa.
public interface IRepositorio<T> {

    // Guarda un objeto (si ya existe lo actualiza, si no lo agrega).
    void guardar(T entidad) throws PersistenciaException;

     // Borra el objeto que tenga ese identificador (la patente).
    void eliminar(String id) throws PersistenciaException;

    // Guarda la lista completa, reemplazando lo anterior.
    void guardarTodos(List<T> lista) throws PersistenciaException;

    // Lee y devuelve la lista completa que está guardada.
    List<T> cargarTodos() throws PersistenciaException;
}
