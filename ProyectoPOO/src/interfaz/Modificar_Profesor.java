package interfaz;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.Color;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

import controladora.ControladoraGestion;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

import logica.UtilesDeValidaciones;
import logica.entidades.*;
import logica.enumerados.*;

public class Modificar_Profesor extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JComboBox comboBox;
	private JComboBox comboBox_1;
	private JComboBox comboBox_2;
	private ControladoraGestion control;
	private JTextField textField_5;
	private Profesor profesor;

	public Modificar_Profesor(Profesor objetoProfesor) {
		this.profesor = objetoProfesor;
		this.control = new ControladoraGestion();
		comboBox = new JComboBox();
		comboBox_1 = new JComboBox();
		comboBox_2 = new JComboBox();
		setBounds(100, 100, 826, 616);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);



		JLabel label = new JLabel("Nombre:");
		label.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label.setBounds(44, 61, 69, 20);
		contentPanel.add(label);
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(44, 99, 274, 26);
		contentPanel.add(textField);

		JLabel label_1 = new JLabel("Carnet de Identidad:");
		label_1.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label_1.setBounds(44, 161, 152, 20);
		contentPanel.add(label_1);

		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(44, 197, 274, 26);
		contentPanel.add(textField_1);
		

		JLabel label_2 = new JLabel("Direcci\u00F3n:");
		label_2.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label_2.setBounds(44, 259, 80, 20);
		contentPanel.add(label_2);

		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(44, 295, 274, 26);
		contentPanel.add(textField_2);


		JLabel lblSalario = new JLabel("Salario:\r\n");
		lblSalario.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		lblSalario.setBounds(44, 448, 125, 20);
		contentPanel.add(lblSalario);

		textField_5 = new JTextField();
		textField_5.setColumns(10);
		textField_5.setBounds(44, 484, 274, 26);
		contentPanel.add(textField_5);

		((AbstractDocument) textField_5.getDocument()).setDocumentFilter(new DocumentFilter() {

			@Override
			public void insertString(FilterBypass fb, int offset, String string,
					AttributeSet attr) throws BadLocationException {

				replace(fb, offset, 0, string, attr);
			}

			@Override
			public void replace(FilterBypass fb, int offset, int length,
					String text, AttributeSet attrs) throws BadLocationException {

				String actual = fb.getDocument().getText(0,
						fb.getDocument().getLength());

				String nuevo = actual.substring(0, offset) + text
						+ actual.substring(offset + length);

				if (nuevo.matches("[0-9]*([.][0-9]*)?")) {
					fb.replace(offset, length, text, attrs);
				}
			}
		});



		JLabel label_3 = new JLabel("Centro Laboral:");
		label_3.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label_3.setBounds(44, 353, 125, 20);
		contentPanel.add(label_3);

		textField_3 = new JTextField();
		textField_3.setColumns(10);
		textField_3.setBounds(44, 389, 274, 26);
		contentPanel.add(textField_3);

		JLabel label_4 = new JLabel("Organismo del centro:");
		label_4.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label_4.setBounds(483, 61, 183, 20);
		contentPanel.add(label_4);

		textField_4 = new JTextField();
		textField_4.setColumns(10);
		textField_4.setBounds(483, 97, 274, 26);
		contentPanel.add(textField_4);

		JLabel label_5 = new JLabel("Categor\u00EDa Docente:\r\n");
		label_5.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label_5.setBounds(484, 161, 152, 20);
		contentPanel.add(label_5);

		comboBox = new JComboBox();
		comboBox.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Seleccione una categor\u00EDa", "Instructor", "Asistente", "Profesor Auxiliar", "Profesor Titular"}));

		comboBox.setToolTipText("");
		comboBox.setBounds(483, 197, 274, 26);
		contentPanel.add(comboBox);

		JLabel label_6 = new JLabel("Cargo del Consejo:");
		label_6.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label_6.setBounds(484, 259, 152, 20);
		contentPanel.add(label_6);

		comboBox_1 = new JComboBox();
		comboBox_1.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"Seleccione una categor\u00EDa", "Director", "Subdirector Docente", "Subdirector de Investigaciones y Posgrado", "Subdirector de Extension Universitaria", "Jefe de Laboratorios"}));
		comboBox_1.setToolTipText("");
		comboBox_1.setBounds(483, 295, 274, 26);
		contentPanel.add(comboBox_1);

		JLabel label_7 = new JLabel("Categor\u00EDa Cient\u00EDfica:\r\n");
		label_7.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label_7.setBounds(484, 353, 152, 20);
		contentPanel.add(label_7);

		comboBox_2 = new JComboBox();
		comboBox_2.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		comboBox_2.setModel(new DefaultComboBoxModel(new String[] {"Seleccione una categor\u00EDa", "M\u00E1ster", "Doctor", "Ninguna"}));
		comboBox_2.setToolTipText("");
		comboBox_2.setBounds(483, 389, 274, 26);
		contentPanel.add(comboBox_2);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				String categoria = (String) comboBox.getSelectedItem();
				CategoriaDocente categoriaDocente= null;

				if (categoria.equals("Instructor")){
					categoriaDocente = CategoriaDocente.INSTRUCTOR;
				}
				else if (categoria.equals("Asistente")){
					categoriaDocente = CategoriaDocente.ASISTENTE;
				}
				else if  (categoria.equals("Profesor Auxiliar")) {
					categoriaDocente = CategoriaDocente.PROFESOR_AUXILIAR;
				}
				else if (categoria.equals("Profesor Titular")) {
					categoriaDocente = CategoriaDocente.PROFESOR_TITULAR;
				}


				String cargo = (String) comboBox_1.getSelectedItem();

				CargoConsejo cargoConsejo = null;

				if (cargo.equals("Director")) {
					cargoConsejo = CargoConsejo.DIRECTOR;
				}
				else if (cargo.equals("Subdirector Docente")) {
					cargoConsejo = CargoConsejo.SUBDIRECTOR_DOCENTE;
				}
				else if (cargo.equals("Subdirector de Investigaciones y Posgrado")) {
					cargoConsejo = CargoConsejo.SUBDIRECTOR_DE_INVESTIGACIONES_Y_POSGRADO;
				}
				else if (cargo.equals("Subdirector de Extension Universitaria")) {
					cargoConsejo = CargoConsejo.SUBDIRECTOR_DE_EXTENSION_UNIVERSITARIA;
				}
				else if (cargo.equals("Jefe de Laboratorios")) {
					cargoConsejo = CargoConsejo.JEFE_DE_LABORATORIOS;
				}


				String categoriaC = (String) comboBox_2.getSelectedItem();
				CategoriaCientifica categoriaCientifica= null;

				if (categoriaC.equals("Máster")) {
					categoriaCientifica = CategoriaCientifica.MASTER;
				}
				else if (categoriaC.equals("Doctor")) {
					categoriaCientifica = CategoriaCientifica.DOCTOR;
				}
				else if (categoriaC.equals("Ninguna")) {
					categoriaCientifica = CategoriaCientifica.NINGUNA;
				}

				String nombre = textField.getText().trim();
				String ci = textField_1.getText().trim();
				String direccion = textField_2.getText().trim();
				String centroLaboral = textField_3.getText().trim();
				String organismoCentro = textField_4.getText().trim();
				String salarioTexto = textField_5.getText().trim();

				if (control.validarEspacio(nombre)==false ||
						control.validarEspacio(ci)==false ||
						control.validarEspacio(direccion)==false ||
						control.validarEspacio(centroLaboral)==false ||
						control.validarEspacio(organismoCentro)==false ||
						control.validarEspacio(salarioTexto)==false || comboBox.getSelectedIndex() == 0
						|| comboBox_1.getSelectedIndex() == 0
						|| comboBox_2.getSelectedIndex() == 0)
				{
					JOptionPane.showMessageDialog(null,
							"Debe completar todos los campos para poder guardar el profesor");
				}else if (control.validarCarnet(ci) == false) {
				    JOptionPane.showMessageDialog(null,
				            "El carnet de identidad debe tener 11 dígitos, solo válidos del 0-9.");
				}else if(control.validarLetras(nombre)==false){
					JOptionPane.showMessageDialog(null,
							"El nombre solo debe contener letras.");
				}else if(control.validarLetras(centroLaboral)==false){
					JOptionPane.showMessageDialog(null,
							"El centro laboral solo debe contener letras.");

				}else if(control.validarLetras(organismoCentro)==false){
					JOptionPane.showMessageDialog(null,
							"El organismo del centro solo debe contener letras.");
				}else {
					try {
						float salario = Float.parseFloat(salarioTexto);

						if (salario <= 0) {
							JOptionPane.showMessageDialog(null,
									"El salario debe ser mayor que cero.");
						}else if (salario <= 0 || salario > 100000) {

							    JOptionPane.showMessageDialog(null,
							        "El salario debe ser mayor que cero y no superar los 100000.");

							} else {
						boolean huboCambios = false;

							if (!nombre.equals(profesor.getNombre())
							        || !ci.equals(profesor.getCi())
							        || !direccion.equals(profesor.getDireccion())
							        || !centroLaboral.equals(profesor.getCentroLaboral())
							        || !organismoCentro.equals(profesor.getOrganismoCentro())
							        || Double.parseDouble(salarioTexto) != profesor.getSalario()
							        || categoriaDocente != profesor.getCategoriaDocente()
							        || cargoConsejo != profesor.getCargoConsejo()
							        || categoriaCientifica != profesor.getCategoriaCientifica()) {

							    huboCambios = true;
							}
							if (!huboCambios) {
								JOptionPane.showMessageDialog(null, "No se realizó ningún cambio.");
							}else{
								control.modificarProfesor(nombre, ci, direccion,
										centroLaboral, organismoCentro, salario, categoriaDocente,
										cargoConsejo, categoriaCientifica, profesor.getId());
								JOptionPane.showMessageDialog(null,
										"Profesor modificado correctamente.");

								dispose();
							}
						}

					} catch (NumberFormatException e) {          //convertir un texto que no representa un número válido.
						JOptionPane.showMessageDialog(null,
								"Introduzca un salario válido.");
					}
				}

			}
		});

		btnGuardar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnGuardar.setBounds(675, 474, 115, 29);
		contentPanel.add(btnGuardar);

		JButton button_1 = new JButton("Cancelar");
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				dispose();
			}

		});
		button_1.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		button_1.setBounds(529, 474, 115, 29);

		contentPanel.add(button_1);

		JLabel lblAgregarProfesor = new JLabel("Modificar Profesor");
		lblAgregarProfesor.setFont(new Font("Ravie", Font.PLAIN, 16));
		lblAgregarProfesor.setBounds(298, 16, 221, 20);
		contentPanel.add(lblAgregarProfesor);

		cargarDatos();
	}
	private void cargarDatos() {

		textField.setText(profesor.getNombre());
		textField_1.setText(profesor.getCi());
		textField_2.setText(profesor.getDireccion());
		textField_3.setText(profesor.getCentroLaboral());
		textField_4.setText(profesor.getOrganismoCentro());
		textField_5.setText(new java.math.BigDecimal(
				Float.toString(profesor.getSalario())).toPlainString());

		// Categoría docente
		if (profesor.getCategoriaDocente() == CategoriaDocente.INSTRUCTOR) {
			comboBox.setSelectedItem("Instructor");
		} else if (profesor.getCategoriaDocente() == CategoriaDocente.ASISTENTE) {
			comboBox.setSelectedItem("Asistente");
		} else if (profesor.getCategoriaDocente() == CategoriaDocente.PROFESOR_AUXILIAR) {
			comboBox.setSelectedItem("Profesor Auxiliar");
		} else if (profesor.getCategoriaDocente() == CategoriaDocente.PROFESOR_TITULAR) {
			comboBox.setSelectedItem("Profesor Titular");
		}

		// Cargo en el consejo
		if (profesor.getCargoConsejo() == CargoConsejo.DIRECTOR) {
			comboBox_1.setSelectedItem("Director");
		} else if (profesor.getCargoConsejo() == CargoConsejo.SUBDIRECTOR_DOCENTE) {
			comboBox_1.setSelectedItem("Subdirector Docente");
		} else if (profesor.getCargoConsejo() == CargoConsejo.SUBDIRECTOR_DE_INVESTIGACIONES_Y_POSGRADO) {
			comboBox_1.setSelectedItem("Subdirector de Investigaciones y Posgrado");
		} else if (profesor.getCargoConsejo() == CargoConsejo.SUBDIRECTOR_DE_EXTENSION_UNIVERSITARIA) {
			comboBox_1.setSelectedItem("Subdirector de Extension Universitaria");
		} else if (profesor.getCargoConsejo() == CargoConsejo.JEFE_DE_LABORATORIOS) {
			comboBox_1.setSelectedItem("Jefe de Laboratorios");
		}

		// Categoría científica
		if (profesor.getCategoriaCientifica() == CategoriaCientifica.MASTER) {
			comboBox_2.setSelectedItem("Máster");
		} else if (profesor.getCategoriaCientifica() == CategoriaCientifica.DOCTOR) {
			comboBox_2.setSelectedItem("Doctor");
		} else if (profesor.getCategoriaCientifica() == CategoriaCientifica.NINGUNA) {
			comboBox_2.setSelectedItem("Ninguna");
		}
	}
}

