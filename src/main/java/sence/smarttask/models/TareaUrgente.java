package sence.smarttask.models;

import sence.smarttask.models.enums.NivelPrioridad;

/**
 * Representa una tarea con prioridad urgente.
 * Las tareas urgentes tienen una duración estimada de 7 días.
 * 
 * @author Camilo Sanchez
 */
public class TareaUrgente extends Tarea{
	private static final int DURACION = 7; 
	
	/**
	 * Crea una nueva tarea urgente.
	 * 
	 * @param descripcion la descripción de la tarea
	 * @param prioridad el nivel de prioridad de la tarea
	 */
	public TareaUrgente(String descripcion, NivelPrioridad prioridad) {
		super(descripcion, prioridad);
	}
	
	@Override
	public int obtenerDuracion() {
		return DURACION;
	}
}
