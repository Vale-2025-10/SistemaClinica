package Vista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Controlador.Coordinador;

public class VentanaPrincipal extends JFrame
implements ActionListener {

	private JPanel panel;

	private JButton btnRegistrar;
	private JButton btnConsultar;

	private Coordinador coordinador;

	public VentanaPrincipal() {

		setTitle("SISTEMA CLINICA");

		setSize(400, 300);

		setLocationRelativeTo(null);

		setDefaultCloseOperation(EXIT_ON_CLOSE);

		iniciarComponentes();

	}

	private void iniciarComponentes() {

		panel = new JPanel();

		panel.setLayout(null);

		add(panel);

		JLabel titulo =
				new JLabel("SISTEMA CLINICA ");

		titulo.setBounds(90, 30, 250, 30);

		panel.add(titulo);

		btnRegistrar =
				new JButton("REGISTRAR PACIENTE");

		btnRegistrar.setBounds(70, 100, 250, 40);

		btnRegistrar.addActionListener(this);

		panel.add(btnRegistrar);

		btnConsultar =
				new JButton("LISTA PACIENTES");

		btnConsultar.setBounds(70, 170, 250, 40);

		btnConsultar.addActionListener(this);

		panel.add(btnConsultar);

	}

	public void setCoordinador(
			Coordinador coordinador) {

		this.coordinador = coordinador;
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == btnRegistrar) {

			coordinador.mostrarVentanaRegistroPaciente();

		}

		if (e.getSource() == btnConsultar) {

			coordinador.mostrarVentanaListaPacientes();

		}

	}

}



