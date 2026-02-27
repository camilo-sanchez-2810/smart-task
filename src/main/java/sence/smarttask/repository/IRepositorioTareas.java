package sence.smarttask.repository;

import java.util.List;

import sence.smarttask.models.Tarea;

/**
 * Interfaz que define las operaciones básicas para el repositorio de tareas.
 * 
 * @author Camilo Sanchez
 */
public interface IRepositorioTareas {	
	/**
	 * Agrega una nueva tarea al repositorio.
	 * 
	 * @param todo la tarea a agregar
	 */
	public void agregar(Tarea tarea);
	/**
	 * Obtiene todas las tareas del repositorio.
	 * 
	 * @return lista con todas las tareas
	 */
	public List<Tarea> obtenerTodas();
	/**
	 * Actualiza una tarea existente en el repositorio.
	 * 
	 * @param todo la tarea con los datos actualizados
	 * @return true si la tarea fue actualizada, false si no existía
	 */
	public boolean actualizar(Tarea tarea);
	/**
	 * Elimina una tarea del repositorio.
	 * 
	 * @param id el identificador de la tarea a eliminar
	 * @return true si la tarea fue eliminada, false si no existía
	 */
	public boolean eliminar(int id);	
	
	/**
	 * Obtiene una tarea por su ID.
	 * 
	 * @param id el identificador de la tarea
	 * @return la tarea encontrada o null si no existe
	 */
	public Tarea obtenerPorId(int id);
}
