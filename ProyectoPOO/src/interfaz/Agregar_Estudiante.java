package interfaz;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import logica.enumerados.AñoAcademico;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Agregar_Estudiante extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;

	/**
	 * Create the dialog.
	 */
	public Agregar_Estudiante() {
		setForeground(new Color(230, 230, 250));
		setBounds(100, 100, 785, 620);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblAgregarEstudiante = new JLabel("Agregar Estudiante");
			lblAgregarEstudiante.setBounds(232, 33, 254, 22);
			lblAgregarEstudiante.setFont(new Font("Ravie", Font.PLAIN, 16));
			contentPanel.add(lblAgregarEstudiante);
		}
		
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(25, 112, 274, 26);
		contentPanel.add(textField);
		
		JLabel label = new JLabel("Nombre:");
		label.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label.setBounds(28, 79, 69, 20);
		contentPanel.add(label);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(25, 399, 274, 26);
		contentPanel.add(textField_1);
		
		JLabel lblCentroLaboral = new JLabel("Centro  Laboral:");
		lblCentroLaboral.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		lblCentroLaboral.setBounds(25, 353, 128, 20);
		contentPanel.add(lblCentroLaboral);
		
		JLabel label_1 = new JLabel("Carnet de Identidad:");
		label_1.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label_1.setBounds(25, 167, 152, 20);
		contentPanel.add(label_1);
		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(25, 200, 274, 26);
		contentPanel.add(textField_2);
		
		JLabel label_2 = new JLabel("Direcci\u00F3n:");
		label_2.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label_2.setBounds(25, 252, 80, 20);
		contentPanel.add(label_2);
		
		textField_3 = new JTextField();
		textField_3.setColumns(10);
		textField_3.setBounds(25, 285, 274, 26);
		contentPanel.add(textField_3);
		
		JLabel lblOrganismoCentro = new JLabel("Organismo Centro:");
		lblOrganismoCentro.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		lblOrganismoCentro.setBounds(427, 79, 152, 20);
		contentPanel.add(lblOrganismoCentro);
		
		textField_4 = new JTextField();
		textField_4.setColumns(10);
		textField_4.setBounds(424, 112, 274, 26);
		contentPanel.add(textField_4);
		
		JButton btnAceptar = new JButton("Agregar");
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
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(AñoAcademico.values()));
		comboBox.setBounds(425, 202, 273, 22);
		contentPanel.add(comboBox);
		
		JLabel lblAoAcadmico = new JLabel("A\u00F1o Acad\u00E9mico:\r\n");
		lblAoAcadmico.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		lblAoAcadmico.setBounds(427, 168, 152, 20);
		contentPanel.add(lblAoAcadmico);
		
		JLabel lblEvaluacines = new JLabel("Evaluaci\u00F3n(es):");
		lblEvaluacines.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		lblEvaluacines.setBounds(423, 253, 115, 20);
		contentPanel.add(lblEvaluacines);
	}
}
