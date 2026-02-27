package smarttask;

import static org.junit.jupiter.api.Assertions.*;
import	org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import sence.smarttask.repository.IRepositorioTareas;
import sence.smarttask.repository.RepositorioTareas;
import sence.smarttask.models.Tarea;
import sence.smarttask.models.TareaNormal;
import sence.smarttask.models.TareaUrgente;
import sence.smarttask.models.enums.NivelPrioridad;

class RepositorioTareasTest {
	private IRepositorioTareas repositorio;
	
	@BeforeEach
	void configurar() {
		repositorio = new RepositorioTareas();
	}

	@Test
	@DisplayName("agregar() debe añadir una nueva tarea cuando se le entrega un objeto Todo")
	void probarAgregar() {
		Tarea tarea = new TareaUrgente("Tarea de prueba", NivelPrioridad.URGENTE);
		repositorio.agregar(tarea);
		assertEquals(1, repositorio.obtenerTodas().size());
	}
	
	
	
	@Test
	@DisplayName("Dado un nuevo repositorio, al usar getAll(), se debe retornar una lista vacia")
	void probarObtenerTodas() {
		assertTrue(repositorio.obtenerTodas().isEmpty());
	}

	@Test
	@DisplayName("eliminar() debe eliminar una tarea existente por su ID correctamente")
	void probarEliminar() {
		Tarea tarea = new TareaUrgente("Tarea de prueba", NivelPrioridad.URGENTE);
		repositorio.agregar(tarea);
		assertTrue(repositorio.eliminar(tarea.getId()));
		assertEquals(0, repositorio.obtenerTodas().size());
	}
	
	@Test
	@DisplayName("obternerPorId() debe retornar una tarea existente por su ID correctamente")
	void probarObtenerPorId() {
		Tarea tarea = new TareaNormal("Tarea de prueba", NivelPrioridad.NORMAL);
		repositorio.agregar(tarea);
		assertEquals(tarea, repositorio.obtenerPorId(tarea.getId()));
	}
	
	@Test
	@DisplayName("actualizar() should update existing todo and return true when valid todo provided")
	void probarActualizar() {
		Tarea tarea = new TareaNormal("Tarea de prueba", NivelPrioridad.NORMAL);
		repositorio.agregar(tarea);
		tarea.setDescripcion("Tarea de prueba actualizada");
		boolean result = repositorio.actualizar(tarea);
		assertTrue(result);
		assertEquals("Tarea de prueba actualizada", repositorio.obtenerPorId(tarea.getId()).getDescripcion());
	}
	
	@Test
	@DisplayName("actualizar() should return false when todo does not exist")
	void probarActualizarNoExiste() {
		Tarea tarea = new TareaUrgente("Tarea inexistente", NivelPrioridad.URGENTE);
		boolean result = repositorio.actualizar(tarea);	
		assertFalse(result);
	}
	
	@Test
	@DisplayName("agregar() no debe permitir agregar un todo nulo")
	void probarAgregarNulo() {
		assertThrows(NullPointerException.class, () -> {
			repositorio.agregar(null);
		});
	}
	
	@Test
	@DisplayName("actualizar() should throw NullPointerException when todo is null")
	void probarActualizarNulo() {
		assertThrows(NullPointerException.class, () -> {
			repositorio.actualizar(null);
		});
	}
	
	@Test
	@DisplayName("eliminar() retorna false si se intenta eliminar una tarea que no existe")
	void probarEliminarNoExiste() {
		assertFalse(repositorio.eliminar(999));
	}
	
	@Test
	@DisplayName("obtenerPorId() retorna null si se intenta obtener una tarea que no existe")
	void probarObtenerPorIdNoExiste() {
		assertNull(repositorio.obtenerPorId(999));
	}
	
	@Test
	@DisplayName("actualizar() debe modificar solo la tarea especificada")
	void probarActualizarSoloTareaEspecifica() {
		Tarea tarea1 = new TareaNormal("Tarea 1", NivelPrioridad.NORMAL);
		Tarea tarea2 = new TareaUrgente("Tarea 2", NivelPrioridad.URGENTE);
		repositorio.agregar(tarea1);
		repositorio.agregar(tarea2);
		
		tarea1.setDescripcion("Tarea 1 modificada");
		repositorio.actualizar(tarea1);
		
		assertEquals("Tarea 1 modificada", repositorio.obtenerPorId(tarea1.getId()).getDescripcion());
		assertEquals("Tarea 2", repositorio.obtenerPorId(tarea2.getId()).getDescripcion());
	}
	
	@Test
	@DisplayName("eliminar() debe eliminar solo la tarea especificada")
	void probarEliminarSoloTareaEspecifica() {
		Tarea tarea1 = new TareaNormal("Tarea 1", NivelPrioridad.NORMAL);
		Tarea tarea2 = new TareaUrgente("Tarea 2", NivelPrioridad.URGENTE);
		repositorio.agregar(tarea1);
		repositorio.agregar(tarea2);
		
		repositorio.eliminar(tarea1.getId());
		
		assertEquals(1, repositorio.obtenerTodas().size());
		assertEquals(tarea2, repositorio.obtenerPorId(tarea2.getId()));
	}
	
	@Test
	@DisplayName("agregar() debe manejar tanto TareaNormal como TareaUrgente")
	void probarAgregarAmbosTiposTareas() {
		Tarea tareaNormal = new TareaNormal("Normal", NivelPrioridad.NORMAL);
		Tarea tareaUrgente = new TareaUrgente("Urgente", NivelPrioridad.URGENTE);
		
		repositorio.agregar(tareaNormal);
		repositorio.agregar(tareaUrgente);
		
		assertEquals(2, repositorio.obtenerTodas().size());
		assertEquals(14, repositorio.obtenerPorId(tareaNormal.getId()).obtenerDuracion());
		assertEquals(7, repositorio.obtenerPorId(tareaUrgente.getId()).obtenerDuracion());
	}
}
