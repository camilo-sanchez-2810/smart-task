package sence.smarttask.repository;

import java.util.ArrayList;
import java.util.List;

import sence.smarttask.models.Tarea;

/**
 * Implementación del repositorio de tareas que almacena las tareas en memoria.
 * 
 * @author Camilo Sanchez
 */
public class RepositorioTareas implements IRepositorioTareas {
	private List<Tarea> listaTareas;
	
	/**
	 * Crea una nueva instancia del repositorio con una lista vacía de tareas.
	 */
	public RepositorioTareas() {
		this.listaTareas = new ArrayList<Tarea>();
	}

	/**
	 * Agrega una nueva tarea al repositorio.
	 * 
	 * @param todo la tarea a agregar
	 * @throws NullPointerException si la tarea es null
	 */
	@Override
	public void agregar(Tarea tarea) {
		if (tarea == null) {
			throw new NullPointerException("Se debe ingresar una tarea valida");
		}
		this.listaTareas.add(tarea);
	}

	/**
	 * Obtiene todas las tareas del repositorio.
	 * 
	 * @return una copia de la lista de tareas
	 */
	@Override
	public List<Tarea> obtenerTodas() {
		return new ArrayList<Tarea>(listaTareas);
	}

	/**
	 * Actualiza una tarea existente en el repositorio.
	 * 
	 * @param todo la tarea con los datos actualizados
	 * @return true si la tarea fue actualizada, false si no existía
	 * @throws NullPointerException si la tarea es null
	 */
	@Override
	public boolean actualizar(Tarea tarea) {
		if (tarea == null) {
			throw new NullPointerException("Se debe ingresar una tarea valida para actualizarla");
		}
		
		for (int i = 0; i < this.listaTareas.size(); i++) {
			if (this.listaTareas.get(i).getId() == tarea.getId()) {
				this.listaTareas.set(i, tarea);
				return true;
			}
		}
		return false;
	}

	/**
	 * Elimina una tarea del repositorio por su ID.
	 * 
	 * @param id el identificador de la tarea a eliminar
	 * @return true si la tarea fue eliminada, false si no existía
	 */
	@Override
	public boolean eliminar(int id) {
		return this.listaTareas.removeIf( tarea -> tarea.getId() == id);
	}
	
	/**
	 * Obtiene una tarea por su ID.
	 * 
	 * @param id el identificador de la tarea a buscar
	 * @return la tarea encontrada o null si no existe
	 */
	@Override
	public Tarea obtenerPorId(int id) {
		for (int i = 0; i < this.listaTareas.size(); i++) {
			if (this.listaTareas.get(i).getId() == id) {
				return this.listaTareas.get(i);
			}
		}
		return null;
	}
}
