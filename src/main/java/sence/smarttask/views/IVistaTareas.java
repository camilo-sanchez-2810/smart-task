package sence.smarttask.views;

import java.util.List;

import sence.smarttask.models.Tarea;
import sence.smarttask.models.enums.NivelPrioridad;

/**
 * Interfaz que define el contrato para las vistas de la aplicación de tareas.
 * Proporciona métodos para la interacción con el usuario.
 * 
 * @author Camilo Sanchez
 */
public interface IVistaTareas {
	
	/**
	 * Muestra una lista de tareas.
	 * 
	 * @param todos lista de tareas a mostrar
	 */
	public void imprimirTareas(List<Tarea> tareas);
	
	/**
	 * Muestra el menú principal de la aplicación.
	 */
	public void mostrarMenu();
	
	/**
	 * Muestra un mensaje informativo al usuario.
	 * 
	 * @param message mensaje a mostrar
	 */
	public void mostrarMensaje(String mensaje);
	
	/**
	 * Muestra un mensaje de error al usuario.
	 * 
	 * @param message mensaje de error a mostrar
	 */
	public void mostrarError(String mensaje);
	
	/**
	 * Solicita al usuario una entrada de texto.
	 * 
	 * @param message mensaje de solicitud
	 * @return texto ingresado por el usuario
	 */
	public String leerTexto(String mensaje);
	
	/**
	 * Solicita al usuario una entrada numérica entera.
	 * 
	 * @param message mensaje de solicitud
	 * @return número entero ingresado por el usuario
	 * @throws NumberFormatException si la entrada no es un número válido
	 */
	public int leerEntero(String mensaje);
	
	/**
	 * Solicita al usuario que seleccione un nivel de prioridad.
	 * 
	 * @param message mensaje de solicitud
	 * @return nivel de prioridad seleccionado
	 * @throws NumberFormatException si la entrada no es un número válido
	 * @throws IllegalArgumentException si el número no corresponde a un nivel de prioridad válido
	 */
	public NivelPrioridad leerNivelPrioridad(String mensaje);
}
