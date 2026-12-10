package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controladora.ControladoraGestion;
import logica.UtilesDeValidaciones;
import logica.entidades.Estudiante;
import logica.enumerados.AnnoAcademico;
import logica.enumerados.CargoConsejo;
import logica.enumerados.CategoriaCientifica;
import logica.enumerados.CategoriaDocente;

public class Modificar_Estudiante extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JComboBox comboBox;
	private ControladoraGestion control;
	private Estudiante estudiante;

	public Modificar_Estudiante(Estudiante objetoEstudiante) {
		setModal(true);
		this.estudiante = objetoEstudiante;
		this.control = new ControladoraGestion();
		comboBox = new JComboBox();
		setForeground(new Color(230, 230, 250));
		setBounds(100, 100, 785, 620);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);


		JLabel lblModificarEstudiante = new JLabel("Modificar Estudiante");
		lblModificarEstudiante.setBounds(232, 33, 254, 22);
		lblModificarEstudiante.setFont(new Font("Ravie", Font.PLAIN, 16));
		contentPanel.add(lblModificarEstudiante);


		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(25, 164, 274, 26);
		contentPanel.add(textField);

		JLabel label = new JLabel("Nombre:");
		label.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label.setBounds(28, 131, 69, 20);
		contentPanel.add(label);

		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(424, 264, 274, 26);
		contentPanel.add(textField_1);

		JLabel lblCentroLaboral = new JLabel("Centro  Laboral:");
		lblCentroLaboral.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		lblCentroLaboral.setBounds(427, 238, 128, 20);
		contentPanel.add(lblCentroLaboral);

		JLabel label_1 = new JLabel("Carnet de Identidad:");
		label_1.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label_1.setBounds(25, 238, 152, 20);
		contentPanel.add(label_1);

		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(25, 264, 274, 26);
		contentPanel.add(textField_2);

		JLabel label_2 = new JLabel("Direcci\u00F3n:");
		label_2.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label_2.setBounds(28, 321, 80, 20);
		contentPanel.add(label_2);

		textField_3 = new JTextField();
		textField_3.setColumns(10);
		textField_3.setBounds(25, 354, 274, 26);
		contentPanel.add(textField_3);

		JLabel lblOrganismoCentro = new JLabel("Organismo Centro:");
		lblOrganismoCentro.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		lblOrganismoCentro.setBounds(424, 131, 152, 20);
		contentPanel.add(lblOrganismoCentro);

		textField_4 = new JTextField();
		textField_4.setColumns(10);
		textField_4.setBounds(424, 164, 274, 26);
		contentPanel.add(textField_4);

		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Selecionar Categor\u00EDa", "Primero", "Segundo", "Tercero", "Cuarto", "Quinto", "Sexto"}));
		comboBox.setBounds(427, 356, 273, 22);
		contentPanel.add(comboBox);

		JButton btnAceptar = new JButton("Aceptar");
		btnAceptar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				String categoria = (String) comboBox.getSelectedItem();
				AnnoAcademico annoAcademico = null;
				if (categoria.equals("Primero")){
					annoAcademico = AnnoAcademico.PRIMERO;
				}
				else if (categoria.equals("Segundo")){
					annoAcademico = AnnoAcademico.SEGUNDO;
				}
				else if  (categoria.equals("Tercero")) {
					annoAcademico = AnnoAcademico.TERCERO;
				}
				else if (categoria.equals("Cuarto")) {
					annoAcademico = AnnoAcademico.CUARTO;
				}
				else if (categoria.equals("Quinto")) {
					annoAcademico = AnnoAcademico.QUINTO;
				}
				else if (categoria.equals("Sexto")) {
					annoAcademico = AnnoAcademico.SEXTO;
				}

				String nombre = textField.getText().trim();
				String centroLaboral = textField_1.getText().trim();
				String ci = textField_2.getText().trim();
				String direccion = textField_3.getText().trim();
				String organismoCentro = textField_4.getText().trim();

				if (UtilesDeValidaciones.getInstancia().validarEspacio(nombre) == false ||UtilesDeValidaciones.getInstancia().validarEspacio(ci) == false ||
						UtilesDeValidaciones.getInstancia().validarEspacio(direccion) == false || UtilesDeValidaciones.getInstancia().validarEspacio(centroLaboral) == false ||
						UtilesDeValidaciones.getInstancia().validarEspacio(organismoCentro) == false || comboBox.getSelectedIndex() == 0){

					JOptionPane.showMessageDialog(null,"Debe completar todos los campos para poder guardar el estudiante");

				}else if(UtilesDeValidaciones.getInstancia().validarLetras(nombre) == false){
					JOptionPane.showMessageDialog(null,"El nombre solo debe contener letras.");

				}else if(UtilesDeValidaciones.getInstancia().validarLetras(centroLaboral) == false){
					JOptionPane.showMessageDialog(null, "El centro laboral solo debe contener letras.");

				}else if(UtilesDeValidaciones.getInstancia().validarLetras(organismoCentro) == false){
					JOptionPane.showMessageDialog(null,"El organismo del centro solo debe contener letras.");

				}else if(ci.length() != 11){

					JOptionPane.showMessageDialog(null,"El carnet debe contener 11 caracteres.");

				}else if(UtilesDeValidaciones.getInstancia().validarCarnet(ci) == false){

					JOptionPane.showMessageDialog(null,"Caracter inválido,solo se permiten dígitos del 0-9.");
					
				}else if(!control.comprobarCiModificarEstudiante(ci, estudiante.getId())){
					JOptionPane.showMessageDialog(null,"Ya existe un estudiante con ese carnet.");

				}else {
					boolean huboCambios = false;
					if (!nombre.equals(estudiante.getNombre()) || !ci.equals(estudiante.getCi())|| !direccion.equals(estudiante.getDireccion())
							|| !centroLaboral.equals(estudiante.getCentroLaboral())|| !organismoCentro.equals(estudiante.getOrganismoCentro())
							|| annoAcademico != estudiante.getAnno()) {
						huboCambios = true;	
					}
					if (!huboCambios) {
						JOptionPane.showMessageDialog(null, "No se realizó ningún cambio.");
					}else{
						control.modificarEstudiante(estudiante.getId(),nombre, ci, direccion, centroLaboral, organismoCentro, annoAcademico);
						JOptionPane.showMessageDialog(null,"Estudiante modificado correctamente.");
						dispose();
					}
				}
			}
		});

		btnAceptar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnAceptar.setBounds(640, 531, 115, 29);
		contentPanel.add(btnAceptar);

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});

		btnCancelar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnCancelar.setBounds(499, 532, 115, 29);
		contentPanel.add(btnCancelar);

		JLabel lblAoAcadmico = new JLabel("A\u00F1o Acad\u00E9mico:\r\n");
		lblAoAcadmico.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		lblAoAcadmico.setBounds(427, 321, 152, 20);
		contentPanel.add(lblAoAcadmico);
		cargarDatos();
	}

	private void cargarDatos() {

		textField.setText(estudiante.getNombre());
		textField_1.setText(estudiante.getCentroLaboral());
		textField_2.setText(estudiante.getCi());
		textField_3.setText(estudiante.getDireccion());
		textField_4.setText(estudiante.getOrganismoCentro());

		if (estudiante.getAnno() == AnnoAcademico.PRIMERO) {
			comboBox.setSelectedItem("Primero");
		} else if (estudiante.getAnno() == AnnoAcademico.SEGUNDO) {
			comboBox.setSelectedItem("Segundo");
		} else if (estudiante.getAnno() == AnnoAcademico.TERCERO) {
			comboBox.setSelectedItem("Tercero");
		} else if (estudiante.getAnno() == AnnoAcademico.CUARTO) {
			comboBox.setSelectedItem("Cuarto");
		} else if (estudiante.getAnno() == AnnoAcademico.QUINTO){
			comboBox.setSelectedItem("Quinto");
		}else if(estudiante.getAnno() == AnnoAcademico.SEXTO){
			comboBox.setSelectedItem("Sexto");
		}
	}
}
