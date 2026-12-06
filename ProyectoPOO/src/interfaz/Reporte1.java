package interfaz;
import java.util.ArrayList;

import controladora.ControladoraReporte1;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.Color;

import javax.swing.border.MatteBorder;

import java.awt.SystemColor;

import javax.swing.JLabel;

import java.awt.Font;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;

import logica.entidades.Profesor;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Reporte1 extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTable tablaNomina;

	/**
	 * Create the dialog.
	 
	 */
	public Reporte1(java.awt.Frame parent ,ControladoraReporte1 controlR1) {
		setBounds(100, 100, 817, 612);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new MatteBorder(2, 2, 2, 2, (Color) SystemColor.controlShadow));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JLabel lblMostrarNminaDel = new JLabel("Mostrar N\u00F3mina del Claustro");
		lblMostrarNminaDel.setBounds(225, 45, 320, 22);
		lblMostrarNminaDel.setFont(new Font("Ravie", Font.PLAIN, 16));
		contentPanel.add(lblMostrarNminaDel);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(37, 102, 724, 348);
		contentPanel.add(scrollPane);
		
		tablaNomina = new JTable();
		tablaNomina.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
					 "Nombre", "Categor\u00EDa Cient\u00EDfica","Categor\u00EDa Docente", "Salario"
			}
		));
		scrollPane.setViewportView(tablaNomina);
		
		JButton button = new JButton("Atr\u00E1s");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		button.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		button.setBounds(637, 505, 115, 29);
		contentPanel.add(button);
		javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tablaNomina.getModel();
		modelo.setRowCount(0);
		ArrayList<Profesor> lista = controlR1.obtenerProfesores();
		
		for(Profesor p : lista){
			float salario = controlR1.obtenerSalario(p);
			String salarioTexto = String.format("%.2f", salario);
			Object[] fila = {
				p.getNombre(),
				p.getCategoriaCientifica(),
				p.getCategoriaDocente(),
				salarioTexto
			
			};
			modelo.addRow(fila);
		}
		
		
	}
}
