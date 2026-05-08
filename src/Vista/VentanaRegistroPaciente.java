package Vista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import Controlador.Coordinador;

public class VentanaRegistroPaciente extends JDialog
	implements ActionListener {

		private JTextField txtDocumento;
		private JTextField txtNombre;
		private JTextField txtEdad;
		private JTextField txtDiagnostico;
		private JTextField txtMedicamento;
		private JTextField txtDosis;

		private JButton btnRegistrar;

		private Coordinador coordinador;

		public VentanaRegistroPaciente(
				VentanaPrincipal ventanaPrincipal,
				boolean modal) {

			super(ventanaPrincipal, modal);

			setTitle("REGISTRO PACIENTE");

			setSize(450, 450);

			setLocationRelativeTo(null);

			setLayout(null);

			iniciarComponentes();

		}

		private void iniciarComponentes() {

			JLabel lblDocumento =
					new JLabel("DOCUMENTO");

			lblDocumento.setBounds(30, 30, 120, 30);

			add(lblDocumento);

			txtDocumento =
					new JTextField();

			txtDocumento.setBounds(180, 30, 200, 30);

			add(txtDocumento);

			JLabel lblNombre =
					new JLabel("NOMBRE");

			lblNombre.setBounds(30, 80, 120, 30);

			add(lblNombre);

			txtNombre =
					new JTextField();

			txtNombre.setBounds(180, 80, 200, 30);

			add(txtNombre);

			JLabel lblEdad =
					new JLabel("EDAD");

			lblEdad.setBounds(30, 130, 120, 30);

			add(lblEdad);

			txtEdad =
					new JTextField();

			txtEdad.setBounds(180, 130, 200, 30);

			add(txtEdad);

			JLabel lblDiagnostico =
					new JLabel("DIAGNOSTICO");

			lblDiagnostico.setBounds(30, 180, 120, 30);

			add(lblDiagnostico);

			txtDiagnostico =
					new JTextField();

			txtDiagnostico.setBounds(180, 180, 200, 30);

			add(txtDiagnostico);

			JLabel lblMedicamento =
					new JLabel("MEDICAMENTO");

			lblMedicamento.setBounds(30, 230, 120, 30);

			add(lblMedicamento);

			txtMedicamento =
					new JTextField();

			txtMedicamento.setBounds(180, 230, 200, 30);

			add(txtMedicamento);

			JLabel lblDosis =
					new JLabel("DOSIS");

			lblDosis.setBounds(30, 280, 120, 30);

			add(lblDosis);

			txtDosis =
					new JTextField();

			txtDosis.setBounds(180, 280, 200, 30);

			add(txtDosis);

			btnRegistrar =
					new JButton("REGISTRAR");

			btnRegistrar.setBounds(120, 340, 180, 40);

			btnRegistrar.addActionListener(this);

			add(btnRegistrar);

		}

		public void setCoordinador(
				Coordinador coordinador) {

			this.coordinador = coordinador;
		}

		@Override
		public void actionPerformed(ActionEvent e) {

			boolean respuesta =
					coordinador.registrarPaciente(
							txtDocumento.getText(),
							txtNombre.getText(),
							txtEdad.getText(),
							txtDiagnostico.getText(),
							txtMedicamento.getText(),
							txtDosis.getText());

			if (respuesta == true) {

				JOptionPane.showMessageDialog(null,"PACIENTE REGISTRADO");

				limpiarFormulario();

			}

		}

		public void limpiarFormulario() {

			txtDocumento.setText("");
			txtNombre.setText("");
			txtEdad.setText("");
			txtDiagnostico.setText("");
			txtMedicamento.setText("");
			txtDosis.setText("");

		}

}

