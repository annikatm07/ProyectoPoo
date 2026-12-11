
package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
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

public class Agregar_PlanEstudio extends JDialog {

	private final JPanel contentPanel = new JPanel();

	private JTextField textField;
	private JTextField textField_1;

	private ControladoraGestion control;

	private JPanel panelAsignaturas;

	private ArrayList<Asignatura> asignaturasDisponibles;
	private ArrayList<JCheckBox> casillas;

	private JComboBox<AnnoAcademico> comboAnno;

	public Agregar_PlanEstudio() {

		this.control = new ControladoraGestion();

		asignaturasDisponibles = new ArrayList<Asignatura>();
		casillas = new ArrayList<JCheckBox>();

		setBounds(100, 100, 826, 616);
		getContentPane().setLayout(new BorderLayout());

		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));

		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		JLabel lblTitulo = new JLabel("Agregar Plan de Estudio");
		lblTitulo.setBounds(257, 16, 332, 20);
		lblTitulo.setFont(new Font("Ravie", Font.PLAIN, 16));
		contentPanel.add(lblTitulo);


		JLabel lblNombre = new JLabel("Nombre del plan:");
		lblNombre.setBounds(37, 85, 200, 20);
		lblNombre.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		contentPanel.add(lblNombre);

		textField = new JTextField();
		textField.setBounds(37, 119, 330, 26);
		textField.setColumns(10);
		contentPanel.add(textField);


		JLabel lblId = new JLabel("ID:");
		lblId.setBounds(479, 85, 125, 20);
		lblId.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		contentPanel.add(lblId);

		textField_1 = new JTextField();
		textField_1.setBounds(479, 119, 274, 26);
		textField_1.setColumns(10);
		contentPanel.add(textField_1);


		JLabel lblAnnoPlan = new JLabel("Año académico del plan:");
		lblAnnoPlan.setBounds(37, 165, 250, 25);
		lblAnnoPlan.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		contentPanel.add(lblAnnoPlan);

		comboAnno = new JComboBox<AnnoAcademico>();
		comboAnno.setBounds(270, 165, 180, 27);
		comboAnno.addItem(null);

		for (AnnoAcademico anno : AnnoAcademico.values()) {
			comboAnno.addItem(anno);
		}

		contentPanel.add(comboAnno);



		JLabel lblAsignaturas = new JLabel("Seleccione las asignaturas del plan:");
		lblAsignaturas.setBounds(37, 210, 400, 25);
		lblAsignaturas.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		contentPanel.add(lblAsignaturas);



		JLabel lblNombreAsignatura = new JLabel("Nombre");
		lblNombreAsignatura.setBounds(65, 240, 200, 25);
		lblNombreAsignatura.setFont(new Font("Sylfaen", Font.BOLD, 15));
		contentPanel.add(lblNombreAsignatura);

		JLabel lblAnno = new JLabel("Año");
		lblAnno.setBounds(400, 240, 80, 25);
		lblAnno.setFont(new Font("Sylfaen", Font.BOLD, 15));
		contentPanel.add(lblAnno);

		JLabel lblSemestre = new JLabel("Semestre");
		lblSemestre.setBounds(510, 240, 100, 25);
		lblSemestre.setFont(new Font("Sylfaen", Font.BOLD, 15));
		contentPanel.add(lblSemestre);

		JLabel lblHoras = new JLabel("Horas");
		lblHoras.setBounds(650, 240, 80, 25);
		lblHoras.setFont(new Font("Sylfaen", Font.BOLD, 15));
		contentPanel.add(lblHoras);


		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(37, 267, 716, 190);
		contentPanel.add(scrollPane);

		panelAsignaturas = new JPanel();
		panelAsignaturas.setBackground(Color.WHITE);
		panelAsignaturas.setLayout(
				new BoxLayout(panelAsignaturas, BoxLayout.Y_AXIS));

		scrollPane.setViewportView(panelAsignaturas);


		comboAnno.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarAsignaturas();
			}
		});


		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setBounds(675, 490, 115, 29);

		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				String nombre = textField.getText().trim();
				String id = textField_1.getText().trim();

				AnnoAcademico annoSeleccionado =
						(AnnoAcademico) comboAnno.getSelectedItem();

				if (control.validarEspacio(nombre) == false ||
						control.validarEspacio(id) == false) {

					JOptionPane.showMessageDialog(null,
							"Debe completar todos los campos para guardar el plan de estudio.");

				} else if (annoSeleccionado == null) {

					JOptionPane.showMessageDialog(null,
							"Debe seleccionar el año académico del plan.");

				} else if (control.validarIdPlanEstudio(id) == false) {

					JOptionPane.showMessageDialog(null,
							"Ya existe un plan de estudio con ese ID.");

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

						control.crearPlanEstudio(id, nombre);

						PlanEstudio plan = control.buscarPlanEstudio(id);

						for (int i = 0; i < seleccionadas.size(); i++) {
							plan.agregarAsignatura(seleccionadas.get(i));
						}
						JOptionPane.showMessageDialog(null,"Plan de estudio agregado correctamente.");
						dispose();
					}
				}
			}
		});

		btnGuardar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		contentPanel.add(btnGuardar);

		JButton buttonCancelar = new JButton("Cancelar");
		buttonCancelar.setBounds(529, 490, 115, 29);

		buttonCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

		buttonCancelar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		contentPanel.add(buttonCancelar);
	}



	private void cargarAsignaturas() {

		panelAsignaturas.removeAll();

		asignaturasDisponibles.clear();
		casillas.clear();

		AnnoAcademico annoSeleccionado =
				(AnnoAcademico) comboAnno.getSelectedItem();

		if (annoSeleccionado != null) {

			ArrayList<Asignatura> todasLasAsignaturas =
					control.obtenerAsignaturas();

			for (int i = 0; i < todasLasAsignaturas.size(); i++) {

				Asignatura asignatura = todasLasAsignaturas.get(i);

				if (asignatura.getAnno().equals(annoSeleccionado)) {

					asignaturasDisponibles.add(asignatura);

					JPanel fila = new JPanel();
					fila.setBackground(Color.WHITE);
					fila.setLayout(null);

					fila.setPreferredSize(new Dimension(690, 30));
					fila.setMinimumSize(new Dimension(690, 30));
					fila.setMaximumSize(new Dimension(690, 30));

					JCheckBox casilla = new JCheckBox();
					casilla.setBounds(5, 3, 25, 25);
					casilla.setBackground(Color.WHITE);
					fila.add(casilla);

					JLabel nombre = new JLabel(asignatura.getNombre());
					nombre.setBounds(35, 3, 330, 25);
					fila.add(nombre);

					JLabel anno = new JLabel(
							asignatura.getAnno().toString());
					anno.setBounds(365, 3, 100, 25);
					fila.add(anno);

					JLabel semestre = new JLabel(
							asignatura.getSemestre().toString());
					semestre.setBounds(475, 3, 100, 25);
					fila.add(semestre);

					JLabel horas = new JLabel(
							String.valueOf(asignatura.getHorasClase()));
					horas.setBounds(615, 3, 60, 25);
					fila.add(horas);

					panelAsignaturas.add(fila);
					casillas.add(casilla);
				}
			}
		}

		panelAsignaturas.revalidate();
		panelAsignaturas.repaint();
	}
}
