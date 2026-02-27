 package smarttask;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import sence.smarttask.models.Tarea;
import sence.smarttask.models.enums.NivelPrioridad;
import sence.smarttask.repository.RepositorioTareas;
import sence.smarttask.services.GestorTareas;

class GestorTareasTest {
	GestorTareas servicio;

	@BeforeEach
	void configurar() {
		servicio = new GestorTareas(new RepositorioTareas());
	}

	@Test
	@DisplayName("agregarTarea() debe añadir una tarea cuando se le entrega un descripción y prioridad válida")
	void testAgregarTarea() {
		this.servicio.agregarTarea("Tarea 1", NivelPrioridad.URGENTE);
		assertEquals(1, this.servicio.obtenerTareas().size());
	}

	@Test
	@DisplayName("agregar una tarea normal debe tener la duración correcta")
	void testDuracionTareaNormal() {
		this.servicio.agregarTarea("Tarea normal", NivelPrioridad.NORMAL);
		assertEquals(14, this.servicio.obtenerTareas().get(0).obtenerDuracion());
	}
	
	@Test
	@DisplayName("agregar una tarea urgente debe tener la duración correcta")
	void testDuracionTareaUrgente() {
		this.servicio.agregarTarea("Tarea urgente", NivelPrioridad.URGENTE);
		assertEquals(7, this.servicio.obtenerTareas().get(0).obtenerDuracion());
	}
	
	@Test
	@DisplayName("obtenerTareas() debe entregar todas las tareas almacenadas")
	void testObtenerTareas() {
		this.servicio.agregarTarea("Tarea 1", NivelPrioridad.NORMAL);
		this.servicio.agregarTarea("Tarea 2", NivelPrioridad.URGENTE);
		assertEquals(2, this.servicio.obtenerTareas().size());
	}

	@Test
	@DisplayName("completarTarea() debe cambiar el estado de una tarea a completada cuando se le entrega un ID válido")
	void testCompletarTarea() {
		this.servicio.agregarTarea("Tarea 1", NivelPrioridad.URGENTE);
		Tarea tarea =  this.servicio.obtenerTareas().get(0);
		this.servicio.completarTarea(tarea.getId());
		assertTrue(tarea.getEstado());
	}

	@Test
	@DisplayName("eliminarTarea() debe eliminar una tarea cuando se le entrega un ID válido")
	void testEliminarTarea() {
		this.servicio.agregarTarea("Tarea 1", NivelPrioridad.URGENTE);
		Tarea tarea = this.servicio.obtenerTareas().get(0);
		this.servicio.eliminarTarea(tarea.getId());
		assertEquals(0, this.servicio.obtenerTareas().size());
	}
	
	@Test
	@DisplayName("eliminarTarea() debe lanzar una excepción cuando se le entrega un ID que no corresponde a ninguna tarea")
	void testEliminarTareaConIdInvalido() {
		assertThrows(IllegalArgumentException.class, () -> {
			this.servicio.eliminarTarea(1);
		});
	}
	
	@Test
	@DisplayName("agregarTarea() debe lanzar una excepción cuando se agrega una descripción vacia o null") 
	void testAgregarTareaConDescripcionInvalida(){
		assertThrows(IllegalArgumentException.class, () -> {
			this.servicio.agregarTarea("", NivelPrioridad.URGENTE);
		});
		assertThrows(IllegalArgumentException.class, () -> {
			this.servicio.agregarTarea(null, NivelPrioridad.URGENTE);
		});
	}
	
	@Test
	@DisplayName("agregarTarea() debe lanzar una excepción cuando se le entrega una prioridad nula")
	void testAgregarTareaConPrioridadNula(){
		assertThrows(IllegalArgumentException.class, () -> {
			this.servicio.agregarTarea("Tarea 1", null);
		});
	}
	
	@Test
	@DisplayName("completarTarea() debe lanzar una excepción cuando se le entrega un ID que no corresponde a ninguna tarea")
	void testCompletarTareaConIdInvalido() {
		assertThrows(IllegalArgumentException.class, () -> {
			this.servicio.completarTarea(1);
		});
	}
	
	@Test
	@DisplayName("completarTarea() debe lanzar IllegalStateException cuando la tarea ya está completada")
	void testCompletarTareaYaCompletada() {
		this.servicio.agregarTarea("Tarea 1", NivelPrioridad.URGENTE);
		Tarea tarea = this.servicio.obtenerTareas().get(0);
		this.servicio.completarTarea(tarea.getId());
		
		assertThrows(IllegalStateException.class, () -> {
			this.servicio.completarTarea(tarea.getId());
		});
	}
	
	@Test
	@DisplayName("agregarTarea() debe crear tareas con estado inicial false")
	void testEstadoInicialTarea() {
		this.servicio.agregarTarea("Tarea 1", NivelPrioridad.NORMAL);
		assertFalse(this.servicio.obtenerTareas().get(0).getEstado());
	}
	
	@Test
	@DisplayName("agregarTarea() debe lanzar excepción con descripción solo espacios")
	void testAgregarTareaConSoloEspacios() {
		assertThrows(IllegalArgumentException.class, () -> {
			this.servicio.agregarTarea("   ", NivelPrioridad.NORMAL);
		});
	}
	
	@Test
	@DisplayName("eliminarTarea() debe poder eliminar una tarea completada")
	void testEliminarTareaCompletada() {
		this.servicio.agregarTarea("Tarea 1", NivelPrioridad.NORMAL);
		Tarea tarea = this.servicio.obtenerTareas().get(0);
		this.servicio.completarTarea(tarea.getId());
		this.servicio.eliminarTarea(tarea.getId());
		assertEquals(0, this.servicio.obtenerTareas().size());
	}
	
	@Test
	@DisplayName("debe manejar múltiples tareas con diferentes estados")
	void testMultiplesTareasConDiferentesEstados() {
		this.servicio.agregarTarea("Tarea 1", NivelPrioridad.NORMAL);
		this.servicio.agregarTarea("Tarea 2", NivelPrioridad.URGENTE);
		this.servicio.agregarTarea("Tarea 3", NivelPrioridad.NORMAL);
		
		this.servicio.completarTarea(this.servicio.obtenerTareas().get(0).getId());
		this.servicio.completarTarea(this.servicio.obtenerTareas().get(2).getId());
		
		assertEquals(3, this.servicio.obtenerTareas().size());
		assertTrue(this.servicio.obtenerTareas().get(0).getEstado());
		assertFalse(this.servicio.obtenerTareas().get(1).getEstado());
		assertTrue(this.servicio.obtenerTareas().get(2).getEstado());
	}
	
	@Test
	@DisplayName("obtenerTareas() debe retornar una copia de la lista")
	void testObtenerTareasRetornaCopia() {
		this.servicio.agregarTarea("Tarea 1", NivelPrioridad.NORMAL);
		List<Tarea> lista1 = this.servicio.obtenerTareas();
		List<Tarea> lista2 = this.servicio.obtenerTareas();
		
		assertNotSame(lista1, lista2);
	}

}
