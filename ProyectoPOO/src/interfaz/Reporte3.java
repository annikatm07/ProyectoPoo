package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import logica.entidades.Estudiante;
import controladora.ControladoraReporte3;

public class Reporte3 extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTable tablaEst;
	/**
	 * Create the dialog.
	 
	 */
	public Reporte3(java.awt.Frame parent ,ControladoraReporte3 controlR3) {
		setBounds(100, 100, 790, 648);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JLabel lblEstudiantesAgrupadosPor = new JLabel("Estudiantes agrupados por cantidad de arrastres");
		lblEstudiantesAgrupadosPor.setFont(new Font("Ravie", Font.PLAIN, 16));
		lblEstudiantesAgrupadosPor.setBounds(99, 32, 566, 20);
		contentPanel.add(lblEstudiantesAgrupadosPor);
		
		JButton button = new JButton("Atr\u00E1s");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		button.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		button.setBounds(621, 548, 115, 29);
		contentPanel.add(button);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(51, 126, 673, 390);
		contentPanel.add(scrollPane);
		
		tablaEst = new JTable();
		tablaEst.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"0 arrastres", "1 arrastre", "2 arrastres"
			}
			
		));
		
		scrollPane.setViewportView(tablaEst);
		javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tablaEst.getModel();
		modelo.setRowCount(0);
		ArrayList<ArrayList<Estudiante>> estudiantes = controlR3.obtenerEstXcantArrastres();
		int mayor = Math.max(estudiantes.get(0).size(), Math.max(estudiantes.get(1).size(), estudiantes.get(2).size()));
		for(int i = 0; i < mayor; i++){
			Object[] fila = new Object[3];
			for(int j = 0 ; j < 3; j++){
				if(i < estudiantes.get(j).size()){
					fila[j] = estudiantes.get(j).get(i).getNombre();
				}else{
					fila[j] = "-";
				}
			}
			modelo.addRow(fila);
		}
	}
}
