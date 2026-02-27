package smarttask;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import sence.smarttask.controllers.ControladorTareas;
import sence.smarttask.models.Tarea;
import sence.smarttask.models.TareaNormal;
import sence.smarttask.models.enums.NivelPrioridad;
import sence.smarttask.services.GestorTareas;
import sence.smarttask.views.IVistaTareas;

@ExtendWith(MockitoExtension.class)
public class ControladorTareasTest {
	@Mock
	IVistaTareas mockVistaTareas;
	@Mock
	GestorTareas mockGestorTareas;
	ControladorTareas controlador;
	
	@BeforeEach
	void setUp() {
		controlador = new ControladorTareas(mockVistaTareas, mockGestorTareas);
	}
	
	@Test
	@DisplayName("Prueba que se inicialice el controlador")
	void testInit() {
		assertNotNull(controlador);
	}
	
	@Test
	@DisplayName("agregarTarea() debe añadir una tarea válida sin errores")
	void testAgregarTarea() {
		when(mockVistaTareas.leerTexto(anyString())).thenReturn("Tarea 1");
		when(mockVistaTareas.leerNivelPrioridad(anyString())).thenReturn(NivelPrioridad.NORMAL);
		
		controlador.agregarTarea();
		
		verify(mockVistaTareas).mostrarMensaje("-- agregar una nueva tarea --");
		verify(mockGestorTareas).agregarTarea("Tarea 1", NivelPrioridad.NORMAL);
		verify(mockVistaTareas).mostrarMensaje("Tarea agregada exitosamente!");
	}
	
	@Test
	@DisplayName("agregarTarea() debe fallar al seleccionar una prioridad de manera inválida")
	void testAgregarTareaIntInvalido() {
		when(mockVistaTareas.leerTexto(anyString())).thenReturn("Tarea 1");
		when(mockVistaTareas.leerNivelPrioridad(anyString())).thenThrow(new NumberFormatException());

		controlador.agregarTarea();
		
		verify(mockVistaTareas).mostrarError("Debe ingresar un número válido");
		verify(mockGestorTareas, never()).agregarTarea(anyString(), any(NivelPrioridad.class));
	}
	
	@Test
	@DisplayName("agregarTarea() debe fallar al ingresar un nombre de tarea nula/vacío")
	void testAgregarTareaDescripcionNula() {
		when(mockVistaTareas.leerTexto(anyString())).thenReturn("");
		when(mockVistaTareas.leerNivelPrioridad(anyString())).thenReturn(NivelPrioridad.NORMAL);
		doThrow(new IllegalArgumentException("El nombre no puede ser un campo vacio")).when(mockGestorTareas).agregarTarea("", NivelPrioridad.NORMAL); 
		
		controlador.agregarTarea();
		
		verify(mockVistaTareas).mostrarError("El nombre no puede ser un campo vacio");
		verify(mockVistaTareas, never()).mostrarMensaje("Tarea agregada exitosamente!");
		
	}
	
	@Test
	@DisplayName("agregarTarea() debe fallar al ingresar una  descripcion nula/vacia")
	void testAgregarTareaPrioridadNula() {
		when(mockVistaTareas.leerTexto(anyString())).thenReturn("Tarea 1");
		when(mockVistaTareas.leerNivelPrioridad(anyString())).thenReturn(null);
		doThrow(new IllegalArgumentException("La prioridad no puede estar vacia")).when(mockGestorTareas).agregarTarea("Tarea 1", null); 
		
		controlador.agregarTarea();
		
		verify(mockVistaTareas).mostrarError("La prioridad no puede estar vacia");
		verify(mockVistaTareas, never()).mostrarMensaje("Tarea agregada exitosamente!");
		
	}
	
	@Test
	@DisplayName("mostrarTodasLasTareas() debe interactuar con la vista para mostrar todas las tareas")
	void testMostrarTodasLasTareas() {
		when(mockGestorTareas.obtenerTareas()).thenReturn(new ArrayList<Tarea>());
		controlador.mostrarTodasLasTareas();

		verify(mockVistaTareas).mostrarMensaje("-- todas las tareas --");
		verify(mockVistaTareas).imprimirTareas(new ArrayList<Tarea>());
	}
	
	@Test
	@DisplayName("completarTarea() se debe completar una tarea sin errores")
	void testCompletarTarea() {
		Tarea tarea = new TareaNormal("Tarea 1", NivelPrioridad.URGENTE);
		when(mockGestorTareas.obtenerTareas()).thenReturn(List.of(tarea));
		when(mockVistaTareas.leerEntero(anyString())).thenReturn(1);
		
		controlador.completarTarea();
		
		verify(mockVistaTareas).mostrarMensaje("-- completar tarea --");
		verify(mockVistaTareas).imprimirTareas(List.of(tarea));
		verify(mockGestorTareas).completarTarea(1);
		verify(mockVistaTareas).mostrarMensaje("Tarea completada exitosamente!");
	}
	
	@Test
	@DisplayName("completarTarea() debe intentar completar una tarea sin tener tareas agregadas")
	void testCompletarTareaSinTareas() {
		when(mockGestorTareas.obtenerTareas()).thenReturn(new ArrayList<Tarea>());

		controlador.completarTarea();

		verify(mockVistaTareas).mostrarMensaje("-- completar tarea --");
		verify(mockVistaTareas).mostrarError("No hay tareas para completar");
		verify(mockVistaTareas, never()).imprimirTareas(anyList());
	}
	
	@Test
	@DisplayName("completarTarea() debe arrojar un error al capturar un integer inválido")
	void testCompletarTareaEnteroInválido() {
		Tarea tarea = new TareaNormal("Tarea", NivelPrioridad.NORMAL);
		when(mockGestorTareas.obtenerTareas()).thenReturn(List.of(tarea));
		when(mockVistaTareas.leerEntero(anyString())).thenThrow(new NumberFormatException());	
		
		controlador.completarTarea();
		
		verify(mockVistaTareas).mostrarError("Debe ingresar un número válido");
		verify(mockGestorTareas, never()).completarTarea(anyInt());
		verify(mockVistaTareas, never()).mostrarMensaje("Tarea completada exitosamente!");
	}
	
	@Test
	@DisplayName("eliminarTarea() se debe eliminar una tarea sin errores")
	void testEliminarTarea() {
		Tarea tarea = new TareaNormal("Tarea 1", NivelPrioridad.URGENTE);
		when(mockGestorTareas.obtenerTareas()).thenReturn(List.of(tarea));
		when(mockVistaTareas.leerEntero(anyString())).thenReturn(1);
		
		controlador.eliminarTarea();
		
		verify(mockVistaTareas).mostrarMensaje("-- eliminar tarea --");
		verify(mockVistaTareas).imprimirTareas(List.of(tarea));
		verify(mockGestorTareas).eliminarTarea(1);
		verify(mockVistaTareas).mostrarMensaje("Tarea eliminada exitosamente!");
	}
	
	@Test
	@DisplayName("eliminarTarea() debe intentar eliminar sin tener tareas agregadas")
	void testEliminarTareaSinTareas() {
		when(mockGestorTareas.obtenerTareas()).thenReturn(new ArrayList<>());

		controlador.eliminarTarea();

		verify(mockVistaTareas).mostrarMensaje("-- eliminar tarea --");
		verify(mockVistaTareas).mostrarError("No hay tareas para eliminar");
		verify(mockGestorTareas, never()).eliminarTarea(anyInt());
		verify(mockVistaTareas, never()).imprimirTareas(anyList());
	}
	
	@Test
	@DisplayName("eliminarTarea() debe arrojar un error al capturar un integer inválido")
	void testEliminarTareaEnteroInvalido() {
		Tarea tarea = new TareaNormal("Tarea", NivelPrioridad.NORMAL);
		when(mockGestorTareas.obtenerTareas()).thenReturn(List.of(tarea));
		when(mockVistaTareas.leerEntero(anyString())).thenThrow(new NumberFormatException());

		controlador.eliminarTarea();

		verify(mockVistaTareas).mostrarError("Debe ingresar un número válido");
		verify(mockGestorTareas, never()).eliminarTarea(anyInt());
		verify(mockVistaTareas, never()).mostrarMensaje("Tarea eliminada exitosamente!");
	}
	
	@Test
	@DisplayName("eliminarTarea() debe mostrar error cuando el ID no existe")
	void testEliminarTareaIdInexistente() {
		Tarea tarea = new TareaNormal("Tarea", NivelPrioridad.NORMAL);
		when(mockGestorTareas.obtenerTareas()).thenReturn(List.of(tarea));
		when(mockVistaTareas.leerEntero(anyString())).thenReturn(99);
		doThrow(new IllegalArgumentException("No existe una tarea con el ID: 99"))
			.when(mockGestorTareas).eliminarTarea(99);

		controlador.eliminarTarea();

		verify(mockVistaTareas).mostrarError("No existe una tarea con el ID: 99");
		verify(mockVistaTareas, never()).mostrarMensaje("Tarea eliminada exitosamente!");
	}
	
	@Test
	@DisplayName("completarTarea() debe mostrar error cuando el ID no existe")
	void testCompletarTareaIdInexistente() {
		Tarea tarea = new TareaNormal("Tarea", NivelPrioridad.NORMAL);
		when(mockGestorTareas.obtenerTareas()).thenReturn(List.of(tarea));
		when(mockVistaTareas.leerEntero(anyString())).thenReturn(99);
		doThrow(new IllegalArgumentException("No existe una tarea con el ID: 99"))
			.when(mockGestorTareas).completarTarea(99);

		controlador.completarTarea();

		verify(mockVistaTareas).mostrarError("No existe una tarea con el ID: 99");
		verify(mockVistaTareas, never()).mostrarMensaje("Tarea completada exitosamente!");
	}
	
	@Test
	@DisplayName("completarTarea() debe mostrar error al intentar completar una tarea ya completada")
	void testCompletarTareaYaCompletada() {
		Tarea tarea = new TareaNormal("Tarea", NivelPrioridad.NORMAL);
		when(mockGestorTareas.obtenerTareas()).thenReturn(List.of(tarea));
		when(mockVistaTareas.leerEntero(anyString())).thenReturn(1);
		doThrow(new IllegalStateException("La tarea ya completada :)"))
			.when(mockGestorTareas).completarTarea(1);

		controlador.completarTarea();

		verify(mockVistaTareas).mostrarError("La tarea ya completada :)");
		verify(mockVistaTareas, never()).mostrarMensaje("Tarea completada exitosamente!");
	}
}
