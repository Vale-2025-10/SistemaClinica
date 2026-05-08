package Controlador;

import java.util.ArrayList;

import Modelo.Procesos;

import Vista.VentanaListaPacientes;
import Vista.VentanaPrincipal;
import Vista.VentanaRegistroPaciente;

public class Coordinador {
	
	private VentanaPrincipal ventanaPrincipal;

	private VentanaRegistroPaciente ventanaRegistroPaciente;

	private VentanaListaPacientes ventanaListaPacientes;

	private Procesos procesos;

	

	public void setVentanaPrincipal(VentanaPrincipal ventanaPrincipal) {

		this.ventanaPrincipal = ventanaPrincipal;
	}

	public void setVentanaRegistroPaciente(VentanaRegistroPaciente ventanaRegistroPaciente) {
		this.ventanaRegistroPaciente =
				ventanaRegistroPaciente;
	}

	

	public void setVentanaListaPacientes(
			VentanaListaPacientes ventanaListaPacientes) {

		this.ventanaListaPacientes =
				ventanaListaPacientes;
	}

	public void setProcesos(Procesos procesos) {

		this.procesos = procesos;
	}

	

	public void mostrarVentanaPrincipal() {

		ventanaPrincipal.setVisible(true);
	}

	public void mostrarVentanaRegistroPaciente() {

		ventanaRegistroPaciente.limpiarFormulario();

		ventanaRegistroPaciente.setVisible(true);
	}

	
	public void mostrarVentanaListaPacientes() {

		ventanaListaPacientes.mostrarPacientes();

		ventanaListaPacientes.setVisible(true);
	}

	

	public boolean registrarPaciente(String documento,String nombre,String edad,String diagnostico,String medicamento,String dosis) {

		return procesos.registrarPaciente(documento,nombre,edad,diagnostico,medicamento,dosis);
	}



	public ArrayList<String> obtenerPacientes() {

		return procesos.obtenerPacientes();
	}

}


