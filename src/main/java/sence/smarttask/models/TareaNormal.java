package sence.smarttask.models;

import sence.smarttask.models.enums.NivelPrioridad;

/**
 * Representa una tarea con prioridad normal.
 * Las tareas normales tienen una duración estimada de 14 días.
 * 
 * @author Camilo Sanchez
 */
public class TareaNormal extends Tarea{
	private static final int DURACION = 14; 
	
	/**
	 * Crea una nueva tarea normal.
	 * 
	 * @param descripcion la descripción de la tarea
	 * @param prioridad el nivel de prioridad de la tarea
	 */
	public TareaNormal(String descripcion, NivelPrioridad prioridad) {
		super(descripcion, prioridad);
	}
	
	@Override
	public int obtenerDuracion() {
		return DURACION;
	}
}
