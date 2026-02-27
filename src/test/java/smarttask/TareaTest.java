package smarttask;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import sence.smarttask.models.Tarea;
import sence.smarttask.models.TareaNormal;
import sence.smarttask.models.TareaUrgente;
import sence.smarttask.models.enums.NivelPrioridad;

public class TareaTest {

	@Test
	@DisplayName("crear nuevas tareas poseen ids diferentes")
	void testCreacionTarea() {
		Tarea tarea1 = new TareaNormal("tarea 1", NivelPrioridad.NORMAL);
		Tarea tarea2 = new  TareaUrgente("tarea 2", NivelPrioridad.URGENTE);
		
		assertNotEquals(tarea1.getId(),tarea2.getId());
	}
	
	@Test
	@DisplayName("las tareas se crean con estado en falso")
	void testEstadoInicialTarea() {
		Tarea tareaNormal = new TareaNormal("tarea normal", NivelPrioridad.NORMAL);
		Tarea tareaUrgente = new TareaUrgente("tarea urgente", NivelPrioridad.URGENTE);

		assertFalse(tareaNormal.getEstado());
		assertFalse(tareaUrgente.getEstado());
	}
	
	@Test
	@DisplayName("completar  tarea cambia su estado a verdadero")
	void testCompletarTarea() {
		Tarea tareaNormal = new TareaNormal("tarea normal", NivelPrioridad.NORMAL);

		tareaNormal.completarTarea();

		assertTrue(tareaNormal.getEstado());
	}
	
	@Test
	@DisplayName("no se puede completar una tarea ya completada")
	void testCompletarTareaYaCompletada() {
		Tarea tareaNormal = new TareaNormal("tarea normal", NivelPrioridad.NORMAL);

		tareaNormal.completarTarea();
		
		assertThrows(IllegalStateException.class, () -> tareaNormal.completarTarea());
	}
	
	@Test
	@DisplayName("la duracion de una tarea normal es de 14 días")
	void testDuracionTareaNormal() {
		Tarea tareaNormal = new TareaNormal("tarea normal", NivelPrioridad.NORMAL);

		assertEquals(14, tareaNormal.obtenerDuracion());
	}
	
	@Test
	@DisplayName("la duracion de una tarea urgente es de 7 día")
	void testDuracionTareaUrgente() {
		Tarea tareaUrgente = new TareaUrgente("tarea urgente", NivelPrioridad.URGENTE);

		assertEquals(7, tareaUrgente.obtenerDuracion());
	}
}
