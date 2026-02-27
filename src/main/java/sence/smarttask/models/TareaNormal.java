package sence.smarttask.models;

import sence.smarttask.models.enums.NivelPrioridad;

public class TareaNormal extends Tarea{
	private static final int DURACION = 14; 
	
	public TareaNormal(String descripcion, NivelPrioridad prioridad) {
		super(descripcion, prioridad);
	}
	
	@Override
	public int obtenerDuracion() {
		return DURACION;
	}
}
