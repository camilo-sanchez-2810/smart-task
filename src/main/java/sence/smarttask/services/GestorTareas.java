package sence.smarttask.services;
import java.util.List;

import sence.smarttask.models.Tarea;
import sence.smarttask.models.TareaNormal;
import sence.smarttask.models.TareaUrgente;
import sence.smarttask.models.enums.NivelPrioridad;
import sence.smarttask.repository.IRepositorioTareas;

/**
 * Servicio que gestiona la lógica de negocio de las tareas.
 * 
 * @author Camilo Sanchez
 */
public class GestorTareas {
	private IRepositorioTareas repositorio;
	
	/**
	 * Crea una nueva instancia del servicio de tareas.
	 * 
	 * @param repository el repositorio de tareas a utilizar
	 */
	public GestorTareas(IRepositorioTareas repositorio) {
		this.repositorio = repositorio;
	}
	
	/**
	 * Agrega una nueva tarea.
	 * 
	 * @param name el nombre de la tarea
	 * @param priority el nivel de prioridad de la tarea
	 * @throws IllegalArgumentException si el nombre es null o vacío, o si la prioridad es null
	 */
	public void agregarTarea(String nombre, NivelPrioridad prioridad) {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre no puede ser un campo vacio");
		}
		if (prioridad == null) {
			throw new IllegalArgumentException("La prioridad no puede estar vacia");
		}
		repositorio.agregar(crearTarea(prioridad, nombre));
	}
	
	private Tarea crearTarea(NivelPrioridad prioridad, String descripcion) {
		switch (prioridad) {
		case NORMAL: 
			return new TareaNormal(descripcion, prioridad);
		case URGENTE:
			return new TareaUrgente(descripcion, prioridad);
		default:
			throw new IllegalArgumentException("Prioridad invalida: " + prioridad);
		}
	}
	
	/**
	 * Obtiene todas las tareas del repositorio.
	 * 
	 * @return una lista con todas las tareas almacenadas
	 */
	public List<Tarea> obtenerTareas() {
		return repositorio.obtenerTodas();
	}
	
	/**
	 * Marca una tarea como completada.
	 * 
	 * @param id el identificador de la tarea a completar
	 * @throws IllegalArgumentException si no existe una tarea con el ID especificado
	 */
	public void completarTarea(int id) {
		Tarea tarea = repositorio.obtenerPorId(id);
		if (tarea == null) {
			throw new IllegalArgumentException("No existe una tarea con el ID: " + id);
		}
		tarea.completarTarea();
		if (!repositorio.actualizar(tarea)) {
			throw new IllegalArgumentException("No se pudo actualizar la tarea con el ID: " + id);
		}
	}
	
	/**
	 * Elimina una tarea.
	 * 
	 * @param id el identificador de la tarea a eliminar
	 * @throws IllegalArgumentException si no existe una tarea con el ID especificado
	 */
	public void eliminarTarea(int id) {
		if (!repositorio.eliminar(id)) {
			throw new IllegalArgumentException("No existe una tarea con el ID: " + id);
		}
	} 
}
