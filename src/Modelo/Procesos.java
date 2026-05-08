package Modelo;

import java.util.ArrayList;

import Controlador.Coordinador;

public class Procesos {
	
	private Coordinador coordinador;

	private ArrayList<String> listaPacientes = new ArrayList<String>();

	public void setCoordinador(Coordinador coordinador) {

		this.coordinador = coordinador;
	}

	
	public boolean registrarPaciente(String documento,String nombre,String edad,String diagnostico,String medicamento,String dosis) {

		String datos =
				"DOCUMENTO: " + documento +
				"\nNOMBRE: " + nombre +
				"\nEDAD: " + edad +
				"\nDIAGNOSTICO: " + diagnostico +
				"\nMEDICAMENTO: " + medicamento +
				"\nDOSIS: " + dosis +
				"\n--------------------------------";

		listaPacientes.add(datos);

		return true;
	}

	

	public ArrayList<String> obtenerPacientes() {

		return listaPacientes;
	}

}


