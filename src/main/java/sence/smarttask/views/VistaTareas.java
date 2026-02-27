package sence.smarttask.views;

import java.util.List;
import java.util.Scanner;

import sence.smarttask.models.Tarea;
import sence.smarttask.models.enums.NivelPrioridad;
import static sence.smarttask.utils.Constants.*;

/**
 * Implementación de la vista de la aplicación de tareas basada en consola.
 * Maneja todas las operaciones de entrada/salida del usuario a través de la terminal.
 * 
 * @author Camilo Sanchez
 */
public class VistaTareas implements IVistaTareas{
	private Scanner scanner;
	
	/**
	 * Crea una nueva instancia de TodoView.
	 * 
	 * @param scanner instancia de Scanner para leer la entrada del usuario
	 */
	public VistaTareas (Scanner scanner) {
		this.scanner = scanner;
	}

	/**
	 * Muestra una lista de tareas en la consola.
	 * Si la lista está vacía, muestra un mensaje informativo.
	 * 
	 * @param todos lista de tareas a mostrar
	 */
	@Override
	public void imprimirTareas(List<Tarea> tareas) {
		if (tareas.isEmpty()) {
			this.mostrarMensaje("No hay tareas que mostrar");
			return;
		}
		
		for(Tarea tarea : tareas) {
			String estado = tarea.getEstado() ? "completada" : "pendiente";
			this.mostrarMensaje(String.format("%d.- Estado: %s - Tarea: %s - Prioridad: %s - Tiempo duración: %d Días", 
					tarea.getId(), 
					estado, 
					tarea.getDescripcion(), 
					tarea.getPrioridad().obtenerDescripcion(), 
					tarea.obtenerDuracion()
					));
		}
	}

	/**
	 * Muestra el menú principal con las opciones disponibles.
	 */
	@Override
	public void mostrarMenu() {
		this.mostrarMensaje(String.format("\n--- %s ---", APP_NAME));
		this.mostrarMensaje("1. Agregar tarea");
		this.mostrarMensaje("2. Ver tareas");
		this.mostrarMensaje("3. Marcar tarea como completada");
		this.mostrarMensaje("4. Eliminar tarea");
		this.mostrarMensaje("5. Salir");
	}

	/**
	 * Muestra un mensaje al usuario a través de la salida estándar.
	 * 
	 * @param message mensaje a mostrar
	 */
	@Override
	public void mostrarMensaje(String mensaje) {
		System.out.println(mensaje);
	}

	/**
	 * Muestra un mensaje de error al usuario a través de la salida de error estándar.
	 * 
	 * @param message mensaje de error a mostrar
	 */
	@Override
	public void mostrarError(String mensaje) {
		System.err.println(mensaje);
	}

	/**
	 * Solicita al usuario una entrada de texto.
	 * 
	 * @param message mensaje de solicitud a mostrar
	 * @return entrada del usuario como cadena de texto
	 */
	@Override
	public String leerTexto(String mensaje) {
		System.out.println(mensaje);
		return scanner.nextLine();
	}

	/**
	 * Solicita al usuario una entrada numérica entera.
	 * 
	 * @param message mensaje de solicitud a mostrar
	 * @return entrada del usuario convertida a entero
	 * @throws NumberFormatException si la entrada no puede ser convertida a entero
	 */
	@Override
	public int leerEntero(String mensaje) {
		System.out.println(mensaje);
		return Integer.parseInt(this.scanner.nextLine());
	}
	
	/**
	 * Solicita al usuario que seleccione un nivel de prioridad.
	 * 
	 * @param message mensaje de solicitud a mostrar
	 * @return nivel de prioridad seleccionado
	 * @throws NumberFormatException si la entrada no puede ser convertida a entero
	 * @throws IllegalArgumentException si la entrada no corresponde a un nivel de prioridad válido
	 */
	@Override
	public NivelPrioridad leerNivelPrioridad(String mensaje) {
		int nivelPrioridad = this.leerEntero(mensaje);
		return NivelPrioridad.fromInt(nivelPrioridad);
	}
	
}
