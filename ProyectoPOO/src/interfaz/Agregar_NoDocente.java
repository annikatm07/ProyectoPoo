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

public class Agregar_NoDocente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JComboBox comboBox;
	private JComboBox comboBox_3;
	private JComboBox comboBox_1;
	private JComboBox comboBox_2;
	private ControladoraGestion control;
	private JTextField textField_5;
	private JTextField textField_6;


	public Agregar_NoDocente () {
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
		label.setBounds(37, 135, 69, 20);
		label.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		contentPanel.add(label);
		textField = new JTextField();
		textField.setBounds(37, 173, 274, 26);
		textField.setColumns(10);
		contentPanel.add(textField);

		JLabel label_1 = new JLabel("Carnet de Identidad:");
		label_1.setBounds(37, 235, 152, 20);
		label_1.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		contentPanel.add(label_1);

		textField_1 = new JTextField();
		textField_1.setBounds(37, 271, 274, 26);
		textField_1.setColumns(10);
		contentPanel.add(textField_1);

		JLabel label_2 = new JLabel("Direcci\u00F3n:");
		label_2.setBounds(37, 333, 80, 20);
		label_2.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		contentPanel.add(label_2);

		textField_2 = new JTextField();
		textField_2.setBounds(37, 369, 274, 26);
		textField_2.setColumns(10);
		contentPanel.add(textField_2);


		JLabel lblSalario = new JLabel("Salario:\r\n");
		lblSalario.setBounds(479, 235, 125, 20);
		lblSalario.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		contentPanel.add(lblSalario);

		textField_5 = new JTextField();
		textField_5.setBounds(479, 271, 274, 26);
		textField_5.setColumns(10);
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


		JLabel lblreaLaboral = new JLabel("\u00C1rea Laboral:\r\n");
		lblreaLaboral.setBounds(479, 135, 152, 20);
		lblreaLaboral.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		contentPanel.add(lblreaLaboral);

		comboBox = new JComboBox();
		comboBox.setBounds(478, 171, 274, 26);
		comboBox.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Seleccione una categor\u00EDa", "Secretar\u00EDa Docente", "Biblioteca", "Laboratorio"}));

		comboBox.setToolTipText("");
		contentPanel.add(comboBox);


		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setBounds(675, 474, 115, 29);
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				String categoria = (String) comboBox.getSelectedItem();
				AreaLaboral areaLaboral= null;

				if (categoria.equals("Secretar\u00EDa Docente")){
					areaLaboral = AreaLaboral.SECRETARIA_DOCENTE;
				}
				else if (categoria.equals("Biblioteca")){
					areaLaboral = AreaLaboral.BIBLIOTECA;
				}
				else if (categoria.equals("Laboratorio")){
					areaLaboral = AreaLaboral.LABORATORIO;
				}


				String nombre = textField.getText().trim();
				String ci = textField_1.getText().trim();
				String direccion = textField_2.getText().trim();
				String salarioTexto = textField_5.getText().trim();
				String id = textField_6.getText().trim();

				if (control.validarEspacio(nombre)==false ||
						control.validarEspacio(ci)==false ||
						control.validarEspacio(direccion)==false ||
						control.validarEspacio(salarioTexto)==false || comboBox.getSelectedIndex() == 0 || control.validarEspacio(id)==false)

				{
					JOptionPane.showMessageDialog(null,
							"Debe completar todos los campos para poder guardar el miembro del personal.");
				}else if (control.validarCarnet(ci) == false) {

					    JOptionPane.showMessageDialog(null,
					            "El carnet de identidad debe tener 11 dígitos, solo válidos del 0-9.");

				}else if(control.validarLetras(nombre)==false){
					JOptionPane.showMessageDialog(null,
							"El nombre solo debe contener letras.");
				}else if(control.validarIdNoDocente(id)==false){
				}else if(control.validarIdNoDocente(id)==false){

					JOptionPane.showMessageDialog(null,
							"Ya existe un miembro del personal con ese ID.");

				}else {

					try {
						float salario = Float.parseFloat(salarioTexto);

						if (salario <= 0) {
							JOptionPane.showMessageDialog(null,
									"El salario debe ser mayor que cero.");

						}else if(salario > 100000) {
							JOptionPane.showMessageDialog(null,
									"El salario máximo es de 100000, introduzca un salario en el rango establecido.");

						}else {
							control.crearNoDocente(nombre, ci, direccion,
									areaLaboral, salario, id);

							JOptionPane.showMessageDialog(null,
									"Miembro del personal no docente agregado correctamente.");

							dispose();
						}

					} catch (NumberFormatException e) {
						JOptionPane.showMessageDialog(null,
								"Introduzca un salario válido.");
					}
				}
			}
		});

		btnGuardar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		contentPanel.add(btnGuardar);

		JButton button_1 = new JButton("Cancelar");
		button_1.setBounds(529, 474, 115, 29);
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				dispose();
			}

		});
		button_1.setFont(new Font("Sylfaen", Font.PLAIN, 16));

		contentPanel.add(button_1);

		JLabel lblAgregarProfesor = new JLabel("Agregar Personal No Docente\r\n");
		lblAgregarProfesor.setBounds(257, 16, 332, 20);
		lblAgregarProfesor.setFont(new Font("Ravie", Font.PLAIN, 16));
		contentPanel.add(lblAgregarProfesor);

		JLabel lblId = new JLabel("ID:\r\n");
		lblId.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		lblId.setBounds(478, 333, 125, 20);
		contentPanel.add(lblId);

		textField_6 = new JTextField();
		textField_6.setColumns(10);
		textField_6.setBounds(478, 369, 274, 26);
		contentPanel.add(textField_6);
	}	
}

