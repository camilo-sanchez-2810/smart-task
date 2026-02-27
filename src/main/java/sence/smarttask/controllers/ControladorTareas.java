package sence.smarttask.controllers;

import java.util.function.IntConsumer;

import sence.smarttask.models.enums.NivelPrioridad;
import sence.smarttask.services.GestorTareas;
import sence.smarttask.views.IVistaTareas;
import static sence.smarttask.utils.Constants.*;

/**
 * Controlador principal de la aplicación de tareas.
 * Coordina la interacción entre la vista y el servicio de tareas.
 * 
 * @author Camilo Sanchez
 */
public class ControladorTareas {
	private IVistaTareas vista;
	private GestorTareas servicio;
	
	/**
	 * Crea una nueva instancia del controlador.
	 * 
	 * @param view la vista para interactuar con el usuario
	 * @param service el servicio que gestiona la lógica de negocio de las tareas
	 */
	public ControladorTareas(IVistaTareas vista, GestorTareas servicio) {
		this.vista = vista;
		this.servicio = servicio;	
	}
	
	/**
	 * Inicia la aplicación y gestiona el bucle principal del menú.
	 * Muestra el menú y procesa las opciones del usuario hasta que decida salir.
	 */
	public void startApp() {
		boolean isRunning = true;
		this.vista.mostrarMensaje(String.format("Bienvenido a %s versión %s! :D", APP_NAME, APP_VERSION));
		while(isRunning) {			
			try {
				this.vista.mostrarMenu();
				int option = this.vista.leerEntero("Ingrese una opción: ");
				switch(option) {
				case 1: 
					this.agregarTarea();
					break;
				case 2:
					this.mostrarTodasLasTareas();
					break;
				case 3:
					this.completarTarea();
					break;
				case 4:
					this.eliminarTarea();
					break;
				case 5:
					this.vista.mostrarMensaje(String.format("Gracias por usar %s! :)", APP_NAME));
					isRunning = false;
					break;
				default:
					this.vista.mostrarError("La opción ingresada no es válida!");
					break;
				}
			} catch (NumberFormatException e) {
				this.vista.mostrarError("Debe ingresar un número válido");
			}
		}
	}
	
	/**
	 * Gestiona el proceso de agregar una nueva tarea.
	 * Solicita al usuario la descripción y prioridad, luego la agrega al sistema.
	 */
	public void agregarTarea() {
		try {
			this.vista.mostrarMensaje("-- agregar una nueva tarea --");
			String descripcion = this.vista.leerTexto("Ingrese una descripción:");
			NivelPrioridad prioridad = this.vista.leerNivelPrioridad("Seleccione una prioridad (1-Normal - 2-Urgente):");
			this.servicio.agregarTarea(descripcion, prioridad);
			this.vista.mostrarMensaje("Tarea agregada exitosamente!");
		} catch (NumberFormatException e) {
			this.vista.mostrarError("Debe ingresar un número válido");
		} catch (IllegalArgumentException e) {
			this.vista.mostrarError(e.getMessage());
		}
	}
	
	/**
	 * Muestra todas las tareas almacenadas en el sistema.
	 */
	public void mostrarTodasLasTareas() {
		this.vista.mostrarMensaje("-- todas las tareas --"); 
		this.vista.imprimirTareas(this.servicio.obtenerTareas());
	}
	
	/**
	 * Gestiona el proceso de marcar una tarea como completada.
	 */
	public void completarTarea() {
		this.processAction("completar", "completada", this.servicio::completarTarea);
	}
	
	/**
	 * Gestiona el proceso de eliminar una tarea del sistema.
	 */
	public void eliminarTarea() {
		this.processAction("eliminar", "eliminada", this.servicio::eliminarTarea);
	}
	
	/**
	 * Método auxiliar que procesa acciones sobre tareas (completar o eliminar).
	 * Reduce la duplicación de código entre completeTodo y removeTodo.
	 * 
	 * @param actionVerb verbo que describe la acción en infinitivo (ej: "completar", "eliminar")
	 * @param actionPastParticiple participio pasado de la acción (ej: "completada", "eliminada")
	 * @param action función que ejecuta la acción sobre el ID de la tarea
	 */
	private void processAction(String actionVerb, String actionPastParticiple, IntConsumer action) {
		this.vista.mostrarMensaje(String.format("-- %s tarea --", actionVerb));
		if (this.servicio.obtenerTareas().isEmpty()) {
			this.vista.mostrarError(String.format("No hay tareas para %s", actionVerb));
			return;
		}
		
		try {
			this.vista.imprimirTareas(this.servicio.obtenerTareas());
			int idTarea = this.vista.leerEntero("Ingrese el número de la tarea:");
			action.accept(idTarea);
			this.vista.mostrarMensaje(String.format("Tarea %s exitosamente!", actionPastParticiple));
		} catch (NumberFormatException e) {
			this.vista.mostrarError("Debe ingresar un número válido");
		} catch (IllegalArgumentException e) {
			this.vista.mostrarError(e.getMessage());
		} catch (IllegalStateException e) {
			this.vista.mostrarError(e.getMessage());
		}
	}
}