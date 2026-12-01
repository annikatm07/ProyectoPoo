package interfaz;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.Color;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Agregar_Profesor1 extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Agregar_Profesor1 dialog = new Agregar_Profesor1();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public Agregar_Profesor1() {
		setBounds(100, 100, 852, 580);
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
		
		JComboBox comboBox = new JComboBox();
		comboBox.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Seleccione una categor\u00EDa", "M\u00E1ster", "Doctor", "Ninguna"}));
		
		comboBox.setToolTipText("");
		comboBox.setBounds(483, 197, 274, 26);
		contentPanel.add(comboBox);
		
		JLabel label_6 = new JLabel("Cargo del Consejo:");
		label_6.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label_6.setBounds(484, 259, 152, 20);
		contentPanel.add(label_6);
		
		JComboBox comboBox_1 = new JComboBox();
		comboBox_1.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"Seleccione una categor\u00EDa", "Director", "Subdirector Docente", "Subdirector de Investigaciones y Posgrado", "Subdirector de Extension Universitaria", "Jefe de Laboratorios "}));
		comboBox_1.setToolTipText("");
		comboBox_1.setBounds(483, 295, 274, 26);
		contentPanel.add(comboBox_1);
		
		JLabel label_7 = new JLabel("Categor\u00EDa Cient\u00EDfica:\r\n");
		label_7.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label_7.setBounds(484, 353, 152, 20);
		contentPanel.add(label_7);
		
		JComboBox comboBox_2 = new JComboBox();
		comboBox_2.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		comboBox_2.setModel(new DefaultComboBoxModel(new String[] {"Seleccione una categor\u00EDa", "M\u00E1ster", "Doctor", "Ninguna"}));
		comboBox_2.setToolTipText("");
		comboBox_2.setBounds(483, 389, 274, 26);
		contentPanel.add(comboBox_2);
		
		JButton button = new JButton("Aceptar");
		button.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		button.setBounds(697, 472, 115, 29);
		contentPanel.add(button);
		
		JButton button_1 = new JButton("Cancelar");
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
					dispose();
				}
			
		});
		button_1.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		button_1.setBounds(551, 472, 115, 29);
		
		contentPanel.add(button_1);
		
		JLabel lblAgregarProfesor = new JLabel("Agregar Profesor");
		lblAgregarProfesor.setFont(new Font("Ravie", Font.PLAIN, 16));
		lblAgregarProfesor.setBounds(304, 16, 202, 20);
		contentPanel.add(lblAgregarProfesor);
		
	}		
}


