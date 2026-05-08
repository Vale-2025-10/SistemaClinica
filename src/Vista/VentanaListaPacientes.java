package Vista;

import java.util.ArrayList;

import javax.swing.JDialog;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import Controlador.Coordinador;

public class VentanaListaPacientes extends JDialog {

		private JTextArea areaTexto;

		private Coordinador coordinador;

		public VentanaListaPacientes(
				VentanaPrincipal ventanaPrincipal,
				boolean modal) {

			super(ventanaPrincipal, modal);

			setTitle("LISTA PACIENTES");

			setSize(500, 500);

			setLocationRelativeTo(null);

			setLayout(null);

			iniciarComponentes();

		}

		private void iniciarComponentes() {

			areaTexto =
					new JTextArea();

			JScrollPane scroll =
					new JScrollPane(areaTexto);

			scroll.setBounds(20, 20, 440, 400);

			add(scroll);

		}

		public void setCoordinador(Coordinador coordinador) {

			this.coordinador = coordinador;
		}

		public void mostrarPacientes() {

			ArrayList<String> lista =coordinador.obtenerPacientes();

			String texto = "";

			for (String paciente : lista) {

				texto += paciente + "\n";

			}

			areaTexto.setText(texto);

		}

	}


