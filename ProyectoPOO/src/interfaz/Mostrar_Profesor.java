package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.SystemColor;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.border.LineBorder;

public class Mostrar_Profesor extends JDialog {

	private final JPanel contentPanel = new JPanel();

	public Mostrar_Profesor() {
		setBounds(100, 100, 826, 616);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new MatteBorder(2, 2, 2, 2, (Color) SystemColor.controlShadow));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(SystemColor.controlShadow));
		panel.setBackground(new Color(230, 230, 250));
		panel.setBounds(0, 52, 804, 113);
		contentPanel.add(panel);
		
		JLabel label_1 = new JLabel("New label");
		panel.add(label_1);
		
		JLabel label = new JLabel("");
		panel.add(label);
		
		JLabel lblInformacinDelProfesor = new JLabel("Informaci\u00F3n del Profesor");
		lblInformacinDelProfesor.setFont(new Font("Ravie", Font.PLAIN, 16));
		lblInformacinDelProfesor.setBounds(284, 16, 276, 20);
		contentPanel.add(lblInformacinDelProfesor);
	}
}
