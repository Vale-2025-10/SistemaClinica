package Controlador;

import Modelo.Procesos;
import Vista.VentanaListaPacientes;
import Vista.VentanaPrincipal;
import Vista.VentanaRegistroPaciente;

public class Relaciones {
	
	public Relaciones() {
	
	VentanaPrincipal ventanaPrincipal =new VentanaPrincipal();

	VentanaRegistroPaciente ventanaRegistroPaciente =new VentanaRegistroPaciente(ventanaPrincipal,true);

	

	VentanaListaPacientes ventanaListaPacientes =new VentanaListaPacientes(ventanaPrincipal,true);
	Procesos procesos =new Procesos();

	Coordinador coordinador =new Coordinador();
	ventanaPrincipal.setCoordinador(coordinador);

	ventanaRegistroPaciente.setCoordinador(coordinador);



	ventanaListaPacientes.setCoordinador(coordinador);

	

	procesos.setCoordinador(coordinador);

	

	coordinador.setVentanaPrincipal(
			ventanaPrincipal);

	coordinador.setVentanaRegistroPaciente(
			ventanaRegistroPaciente);


	coordinador.setVentanaListaPacientes(
			ventanaListaPacientes);

	coordinador.setProcesos(procesos);

	

	coordinador.mostrarVentanaPrincipal();

 }

}


