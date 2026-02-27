package sence.smarttask.models;

import sence.smarttask.models.enums.NivelPrioridad;

public class TareaUrgente extends Tarea{
	private static final int DURACION = 7; 
	
	public TareaUrgente(String descripcion, NivelPrioridad prioridad) {
		super(descripcion, prioridad);
	}
	
	@Override
	public int obtenerDuracion() {
		return DURACION;
	}
}
