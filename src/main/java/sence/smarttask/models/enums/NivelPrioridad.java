package sence.smarttask.models.enums;

/**
 * Enumeración que representa los niveles de prioridad de una tarea.
 * 
 * @author Camilo Sanchez
 */
public enum NivelPrioridad {
	NORMAL(1, "Normal"), 
	URGENTE(2, "Urgente");
	
	private int nivel;
	private String descripcion;
	
	private NivelPrioridad(int nivel, String descripcion) {
		this.nivel = nivel;
		this.descripcion = descripcion;
	}
	
	/**
	 * Convierte un valor entero a su correspondiente nivel de prioridad.
	 * 
	 * @param priorityLevel valor entero que representa el nivel (1=Normal, 2=Urgente)
	 * @return el nivel de prioridad correspondiente
	 * @throws IllegalArgumentException si el valor no corresponde a ningún nivel de prioridad
	 */
	public static NivelPrioridad fromInt (int nivelPrioridad) {
		for (NivelPrioridad prioridad : values()) {
			if (prioridad.nivel == nivelPrioridad) {
				return prioridad;
			}
		}
		throw new IllegalArgumentException("Nivel de prioridad inválido: " + nivelPrioridad);
	}
	
	/**
	 * Obtiene la descripción en texto del nivel de prioridad.
	 * 
	 * @return la descripción de la prioridad
	 */
	public String obtenerDescripcion() {
		return this.descripcion;
	}
}
