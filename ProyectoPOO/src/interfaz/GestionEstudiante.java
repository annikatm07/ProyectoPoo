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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.BevelBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;

import logica.UtilesDeValidaciones;
import logica.UtilesGestion;
import logica.entidades.Estudiante;
import controladora.ControladoraGestion;

public class GestionEstudiante extends JDialog {


	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTable table;
	private UtilesGestion uG;
	private UtilesDeValidaciones util;

	public GestionEstudiante(ControladoraGestion cGestion, UtilesDeValidaciones objetoUtil, UtilesGestion objetoUG) {
		this.uG=objetoUG;
		this.util=objetoUtil;
		setBounds(100, 100, 826, 616);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new MatteBorder(2, 2, 2, 2, (Color) new Color(160, 160, 160)));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		{
			JLabel lblGestinDeEstudiantes = new JLabel("Gesti\u00F3n de Estudiantes\r\n");
			lblGestinDeEstudiantes.setFont(new Font("Ravie", Font.PLAIN, 16));
			lblGestinDeEstudiantes.setBounds(277, 16, 262, 20);
			contentPanel.add(lblGestinDeEstudiantes);
		}
		{
			JLabel lblNewLabel = new JLabel("Estudiantes registrados:");
			lblNewLabel.setFont(new Font("Sylfaen", Font.PLAIN, 18));
			lblNewLabel.setBounds(29, 96, 178, 20);
			contentPanel.add(lblNewLabel);
		}
		{
			textField = new JTextField();
			textField.setBounds(29, 136, 243, 26);
			contentPanel.add(textField);
			textField.setColumns(10);
		}

		JButton button = new JButton("Buscar");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				String nombre = textField.getText().trim();
				boolean valido=util.validarEspacio(nombre);
				if (valido == false) {
					JOptionPane.showMessageDialog(GestionEstudiante.this,
							"Debe introducir el nombre de un estudiante");
				} else {
					valido = util.validarLetras(nombre);
					if(valido == false){
						JOptionPane.showMessageDialog(GestionEstudiante.this,
								"Un nombre no puede contener n\u00fameros");
					}else{
						Estudiante e = uG.buscarEstudiante(nombre);

						if (e == null) {
							JOptionPane.showMessageDialog(GestionEstudiante.this,
									"El estudiante no existe");
						} else {
							DefaultTableModel modelo = (DefaultTableModel) table.getModel();
							modelo.setRowCount(0);
							modelo.addRow(new Object[] {
							    e.getNombre()
							});
						}
					}
				}
			}
		});
		button.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		button.setBounds(379, 135, 115, 29);
		contentPanel.add(button);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(29, 208, 727, 146);

		table = new JTable();
		table.setBounds(39, 382, 727, -146);
		table = new JTable();
		scrollPane.setViewportView(table);
		contentPanel.add(scrollPane);

		ArrayList <Estudiante> lista = cGestion.obtenerEstudiantes();
		String[] columnas = {"Nombres"};
		DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

		System.out.println(lista.size());
		for(int i=0;i<lista.size();i++){
			Object[] fila = {
					lista.get(i).getNombre(),
			};
			modelo.addRow(fila);
		}
		table.setModel(modelo);

		JButton btnAgregar = new JButton("+ Agregar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				Agregar_Estudiante ventana = new Agregar_Estudiante();
				ventana.setVisible(true);
			}
		});
		btnAgregar.setBorder(new BevelBorder(BevelBorder.LOWERED, new Color(255, 255, 255), Color.WHITE, new Color(192, 192, 192), Color.LIGHT_GRAY));
		btnAgregar.setForeground(Color.WHITE);
		btnAgregar.setBackground(new Color(0, 100, 0));
		btnAgregar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnAgregar.setBounds(68, 433, 115, 29);
		contentPanel.add(btnAgregar);

		JButton btnModificar = new JButton("Modificar");
		btnModificar.setForeground(Color.WHITE);
		btnModificar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnModificar.setBorder(new BevelBorder(BevelBorder.LOWERED, new Color(255, 255, 255), Color.WHITE, new Color(192, 192, 192), Color.LIGHT_GRAY));
		btnModificar.setBackground(new Color(0, 0, 205));
		btnModificar.setBounds(251, 433, 115, 29);
		contentPanel.add(btnModificar);

		JButton btnMostrar = new JButton("Mostrar");
		btnMostrar.setForeground(Color.WHITE);
		btnMostrar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnMostrar.setBorder(new BevelBorder(BevelBorder.LOWERED, new Color(255, 255, 255), Color.WHITE, new Color(192, 192, 192), Color.LIGHT_GRAY));
		btnMostrar.setBackground(new Color(148, 0, 211));
		btnMostrar.setBounds(434, 431, 115, 29);
		contentPanel.add(btnMostrar);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setForeground(Color.WHITE);
		btnEliminar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnEliminar.setBorder(new BevelBorder(BevelBorder.LOWERED, new Color(255, 255, 255), Color.WHITE, new Color(192, 192, 192), Color.LIGHT_GRAY));
		btnEliminar.setBackground(new Color(220, 20, 60));
		btnEliminar.setBounds(617, 431, 115, 29);
		contentPanel.add(btnEliminar);

		JButton button_1 = new JButton("Atr\u00E1s");
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		button_1.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		button_1.setBounds(674, 515, 115, 29);
		contentPanel.add(button_1);
	}
}
