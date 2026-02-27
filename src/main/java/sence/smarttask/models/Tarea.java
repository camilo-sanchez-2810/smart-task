package sence.smarttask.models;
import sence.smarttask.models.enums.NivelPrioridad;

/**
 * Representa una tarea en la aplicación de tareas pendientes.
 * 
 * @author Camilo Sanchez
 */
public abstract class Tarea {
	private static int contadorId = 0;
	private int id;
	private String descripcion;
	private boolean estado;
	private NivelPrioridad prioridad;

	/**
	 * Crea una nueva tarea con ID autoincremental.
	 * 
	 * @param name el nombre de la tarea
	 * @param priority el nivel de prioridad de la tarea
	 */
	protected Tarea (String descripcion, NivelPrioridad prioridad) { 
		this.id = ++contadorId;
		this.descripcion = descripcion;
		this.estado = false;
		this.prioridad = prioridad;
	}
	

	/**
	 * Obtiene el ID de la tarea.
	 * 
	 * @return el ID de la tarea
	 */
	public int getId() {
		return this.id;
	}

	/**
	 * Obtiene la descripción de la tarea.
	 * 
	 * @return la descripción de la tarea
	 */
	public String getDescripcion() {
		return this.descripcion;
	}

	/**
	 * Obtiene el estado de la tarea.
	 * 
	 * @return true si está completada, false en caso contrario
	 */
	public boolean getEstado() {
		return this.estado;
	}

	/**
	 * Obtiene la prioridad de la tarea.
	 * 
	 * @return la prioridad de la tarea
	 */
	public NivelPrioridad getPrioridad() {
		return this.prioridad;
	}

	/**
	 * Establece la descripción de la tarea.
	 * 
	 * @param name la nueva descripción
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	/**
	 * Establece la prioridad de la tarea.
	 * 
	 * @param priority el nuevo nivel de prioridad
	 */
	public void setPrioridad(NivelPrioridad prioridad) {
		this.prioridad = prioridad;
	}
	
	/**
	 * Marca la tarea como completada.
	 * 
	 * @throws IllegalStateException si la tarea ya está completada
	 */
	public void completarTarea( ) {
		if (this.estado) {
			throw new IllegalStateException("Tarea ya completada :)");
		}
		this.estado = true;
	}
	
	/**
	 * Obtiene la duración estimada de la tarea en días.
	 * 
	 * @return la duración en días
	 */
	public abstract int obtenerDuracion();
	
	@Override
	public String toString() {
		return "Tarea{id=" + id + ", description='" + descripcion + "', state=" + estado + ", priority=" + prioridad + "}";
	}
}
