
package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.BoxLayout;
import javax.swing.border.EmptyBorder;

import controladora.ControladoraGestion;
import logica.entidades.Asignatura;
import logica.entidades.PlanEstudio;
import logica.enumerados.AnnoAcademico;

public class Modificar_PlanEstudio extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textField;

	private ControladoraGestion control;
	private PlanEstudio plan;

	private JPanel panelAsignaturas;
	private ArrayList<Asignatura> asignaturasDisponibles;
	private ArrayList<JCheckBox> casillas;

	public Modificar_PlanEstudio(PlanEstudio objetoPlan) {

		this.plan = objetoPlan;
		this.control = new ControladoraGestion();

		asignaturasDisponibles = new ArrayList<Asignatura>();
		casillas = new ArrayList<JCheckBox>();

		AnnoAcademico annoPlan = plan.getAsignaturas().get(0).getAnno();

		ArrayList<Asignatura> todasLasAsignaturas = control.obtenerAsignaturas();

		for (int i = 0; i < todasLasAsignaturas.size(); i++) {

		    if (todasLasAsignaturas.get(i).getAnno().equals(annoPlan)) {

		        asignaturasDisponibles.add(todasLasAsignaturas.get(i));
		    }
		}

		setBounds(100, 100, 826, 616);
		getContentPane().setLayout(new BorderLayout());

		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		JLabel lblNombre = new JLabel("Nombre del plan:");
		lblNombre.setBounds(44, 61, 160, 20);
		lblNombre.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		contentPanel.add(lblNombre);

		textField = new JTextField();
		textField.setBounds(44, 99, 274, 26);
		textField.setColumns(10);
		contentPanel.add(textField);

		JLabel lblAsignaturas = new JLabel("Seleccione las asignaturas del plan:");
		lblAsignaturas.setBounds(37, 155, 400, 25);
		lblAsignaturas.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		contentPanel.add(lblAsignaturas);

		JLabel lblNombreAsignatura = new JLabel("Nombre");
		lblNombreAsignatura.setBounds(72, 190, 280, 25);
		lblNombreAsignatura.setFont(new Font("Sylfaen", Font.BOLD, 14));
		contentPanel.add(lblNombreAsignatura);

		JLabel lblAnno = new JLabel("Año");
		lblAnno.setBounds(405, 190, 80, 25);
		lblAnno.setFont(new Font("Sylfaen", Font.BOLD, 14));
		contentPanel.add(lblAnno);

		JLabel lblSemestre = new JLabel("Semestre");
		lblSemestre.setBounds(515, 190, 100, 25);
		lblSemestre.setFont(new Font("Sylfaen", Font.BOLD, 14));
		contentPanel.add(lblSemestre);

		JLabel lblHoras = new JLabel("Horas");
		lblHoras.setBounds(655, 190, 70, 25);
		lblHoras.setFont(new Font("Sylfaen", Font.BOLD, 14));
		contentPanel.add(lblHoras);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(37, 218, 716, 200);
		contentPanel.add(scrollPane);

		panelAsignaturas = new JPanel();
		panelAsignaturas.setLayout(new BoxLayout(panelAsignaturas, BoxLayout.Y_AXIS));
		scrollPane.setViewportView(panelAsignaturas);

		cargarAsignaturas();

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnGuardar.setBounds(675, 474, 115, 29);

		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				String nombre = textField.getText().trim();

				if (control.validarEspacio(nombre) == false) {

					JOptionPane.showMessageDialog(null,
							"Debe completar el nombre del plan de estudio.");

				} else {

					ArrayList<Asignatura> seleccionadas =
							new ArrayList<Asignatura>();

					for (int i = 0; i < casillas.size(); i++) {

						if (casillas.get(i).isSelected()) {
							seleccionadas.add(asignaturasDisponibles.get(i));
						}
					}

					if (seleccionadas.size() == 0) {

						JOptionPane.showMessageDialog(null,
								"Debe seleccionar al menos una asignatura.");

					} else {

						boolean huboCambios = false;

						if (!nombre.equals(plan.getNombre()) ||
								!seleccionadas.equals(plan.getAsignaturas())) {

							huboCambios = true;
						}

						if (huboCambios == false) {

							JOptionPane.showMessageDialog(null,
									"No se realizó ningún cambio.");

						} else {

							control.modificarPlanEstudio(plan.getId(), nombre);

							plan.setAsignaturas(seleccionadas);

							JOptionPane.showMessageDialog(null,
									"Plan de estudio modificado correctamente.");

							dispose();
						}
					}
				}
			}
		});

		contentPanel.add(btnGuardar);

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnCancelar.setBounds(529, 474, 115, 29);

		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

		contentPanel.add(btnCancelar);

		JLabel lblTitulo = new JLabel("Modificar Plan de Estudio");
		lblTitulo.setFont(new Font("Ravie", Font.PLAIN, 16));
		lblTitulo.setBounds(241, 16, 342, 20);
		contentPanel.add(lblTitulo);

		cargarDatos();
	}

	private void cargarDatos() {

		textField.setText(plan.getNombre());
	}

	private void cargarAsignaturas() {

		for (int i = 0; i < asignaturasDisponibles.size(); i++) {

			Asignatura asignatura = asignaturasDisponibles.get(i);

			JPanel fila = new JPanel();
			fila.setBackground(Color.WHITE);
			fila.setLayout(null);
			fila.setPreferredSize(new java.awt.Dimension(690, 30));
			fila.setMaximumSize(new java.awt.Dimension(690, 30));

			JCheckBox casilla = new JCheckBox();
			casilla.setBounds(5, 3, 25, 25);

			if (plan.getAsignaturas().contains(asignatura)) {
				casilla.setSelected(true);
			}

			JLabel nombre = new JLabel(asignatura.getNombre());
			nombre.setBounds(35, 3, 330, 25);

			JLabel anno = new JLabel(asignatura.getAnno().toString());
			anno.setBounds(365, 3, 100, 25);

			JLabel semestre = new JLabel(asignatura.getSemestre().toString());
			semestre.setBounds(475, 3, 120, 25);

			JLabel horas = new JLabel(String.valueOf(asignatura.getHorasClase()));
			horas.setBounds(615, 3, 60, 25);

			fila.add(casilla);
			fila.add(nombre);
			fila.add(anno);
			fila.add(semestre);
			fila.add(horas);

			panelAsignaturas.add(fila);
			casillas.add(casilla);
		}
	}
}
