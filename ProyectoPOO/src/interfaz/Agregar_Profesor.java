package interfaz;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Agregar_Profesor extends JFrame {

	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;

	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the frame.
	 */
	public Agregar_Profesor() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 844, 541);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(39, 29, 69, 20);
		contentPane.add(lblNombre);
		
		textField = new JTextField();
		textField.setBounds(39, 67, 274, 26);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Carnet de Identidad:");
		lblNewLabel.setBounds(39, 129, 152, 20);
		contentPane.add(lblNewLabel);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(39, 165, 274, 26);
		contentPane.add(textField_1);
		
		JLabel lblDireccin = new JLabel("Direcci\u00F3n:");
		lblDireccin.setBounds(39, 227, 80, 20);
		contentPane.add(lblDireccin);
		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(39, 263, 274, 26);
		contentPane.add(textField_2);
		
		JLabel lblCentroLaboral = new JLabel("Centro Laboral:");
		lblCentroLaboral.setBounds(39, 321, 110, 20);
		contentPane.add(lblCentroLaboral);
		
		textField_3 = new JTextField();
		textField_3.setColumns(10);
		textField_3.setBounds(39, 357, 274, 26);
		contentPane.add(textField_3);
		
		JLabel lblOrganismoDelCentro = new JLabel("Organismo del centro:");
		lblOrganismoDelCentro.setBounds(478, 29, 183, 20);
		contentPane.add(lblOrganismoDelCentro);
		
		textField_4 = new JTextField();
		textField_4.setColumns(10);
		textField_4.setBounds(478, 65, 274, 26);
		contentPane.add(textField_4);
		
		JLabel lblCategoraDocente = new JLabel("Categor\u00EDa Docente:\r\n");
		lblCategoraDocente.setBounds(479, 129, 152, 20);
		contentPane.add(lblCategoraDocente);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Seleccione una categor\u00EDa", "Instructor", "Asistente", "Profesor Auxiliar", "Profesor Titular"}));
		comboBox.setToolTipText("");
		comboBox.setBounds(478, 165, 274, 26);
		contentPane.add(comboBox);
		
		JLabel lblCategoraCientfica = new JLabel("Cargo del Consejo:");
		lblCategoraCientfica.setBounds(479, 227, 152, 20);
		contentPane.add(lblCategoraCientfica);
		
		JComboBox comboBox_1 = new JComboBox();
		comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"Seleccione una categor\u00EDa", "M\u00E1ster", "Doctor", "Ninguna"}));
		comboBox_1.setToolTipText("");
		comboBox_1.setBounds(478, 263, 274, 26);
		contentPane.add(comboBox_1);
		
		JLabel label = new JLabel("Categor\u00EDa Cient\u00EDfica:\r\n");
		label.setBounds(479, 321, 152, 20);
		contentPane.add(label);
		
		JComboBox comboBox_2 = new JComboBox();
		comboBox_2.setModel(new DefaultComboBoxModel(new String[] {"Seleccione una categor\u00EDa", "Director", "Subdirector Docente", "Subdirector de Investigaciones y Posgrado", "Subdirector de Extension Universitaria", "Jefe de Laboratorios "}));
		comboBox_2.setToolTipText("");
		comboBox_2.setBounds(478, 357, 274, 26);
		contentPane.add(comboBox_2);
		
		JButton btnAceptar = new JButton("Aceptar");
		btnAceptar.setBounds(692, 440, 115, 29);
		contentPane.add(btnAceptar);
		
		JButton button = new JButton("Cancelar");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			}
		});
		button.setBounds(546, 440, 115, 29);
		contentPane.add(button);
	}
}
