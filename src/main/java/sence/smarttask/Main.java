package sence.smarttask;

import java.util.Scanner;

import sence.smarttask.controllers.ControladorTareas;
import sence.smarttask.services.GestorTareas;
import sence.smarttask.views.VistaTareas;
import sence.smarttask.views.IVistaTareas;
import sence.smarttask.repository.RepositorioTareas;
import sence.smarttask.repository.IRepositorioTareas;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		IRepositorioTareas repositorio = new RepositorioTareas();
		GestorTareas servicio = new GestorTareas(repositorio);
		
		IVistaTareas vista = new VistaTareas(scanner);
		ControladorTareas controlador = new ControladorTareas(vista, servicio);
		
		controlador.startApp();
	}
}