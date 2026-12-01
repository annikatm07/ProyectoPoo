package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import logica.entidades.PlanDocente;


public class Reporte2 extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Reporte2 dialog = new Reporte2();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public Reporte2() {
		setBounds(100, 100, 768, 586);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		JLabel lblIngresaElNombre = new JLabel("B\u00FAsqueda de Planes Docentes");
		lblIngresaElNombre.setBounds(219, 16, 317, 22);
		lblIngresaElNombre.setFont(new Font("Ravie", Font.PLAIN, 16));
		contentPanel.add(lblIngresaElNombre);

		JLabel lblIngreseElNombre = new JLabel("Ingrese el nombre completo del profesor cuyos Planes Docentes desee conocer :)");
		lblIngreseElNombre.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		lblIngreseElNombre.setBounds(31, 94, 599, 20);
		contentPanel.add(lblIngreseElNombre);

		textField = new JTextField();
		textField.setBackground(SystemColor.menu);
		textField.setBounds(31, 130, 303, 26);
		contentPanel.add(textField);
		textField.setColumns(10);

		JButton button = new JButton("Cancelar");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		button.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		button.setBounds(470, 485, 115, 29);
		contentPanel.add(button);

		JButton button_1 = new JButton("Aceptar");
		button_1.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		button_1.setBounds(616, 485, 115, 29);
		contentPanel.add(button_1);

		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				String nombre= txtNombre.getText().trim();  
				if (nombre.isEmpty()){
					JOptionPane.showInputDialog(this, "Escriba el nombre del profesor");
					return;
				}
				ArrayList<PlanDocente>planes= controladora.Reporte2(nombre,ftc);  

				if(planes==null){
					JOptionPane.showInputDialog(this, "El profesor no existe");
					return;
				}
				DefaultTableModel modelo= (DefaultTableModel) tablaPlanes.getModel();
				modelo.setRowCount(0);

				for(int i=0; i < planes.size();i++){
					PlanDocente p= planes.get(i);

					modelo.addRow(new Object[]){   ///LOS PARENTESIS????
						p.getSemestre();
						p.getAsignatura();
						p.getGrupo();
					}
				}

			}
		});
		btnBuscar.setBounds(446, 129, 115, 29);
		contentPanel.add(btnBuscar);
	}

}
