package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.border.BevelBorder;

import java.awt.SystemColor;

import javax.swing.border.MatteBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;

import java.awt.Font;

import javax.swing.JTextField;
import javax.swing.JTable;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

import logica.UtilesDeValidaciones;
import logica.entidades.FTC;
import logica.entidades.Profesor;
import controladora.ControladoraGestion;
import controladora.ControladoraReporte4;

public class GestionProfesor extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTable table;
	private ControladoraReporte4 cR4;
	private UtilesDeValidaciones util;
	private ControladoraGestion control;
	private JButton btnModificar;
	private JButton btnMostrar;
	private JButton btnEliminar;
	private JButton btnLimpiar;

	public GestionProfesor(ControladoraGestion objetoControl, UtilesDeValidaciones objetoUtil, ControladoraReporte4 objetoCR4) {
		this.cR4=objetoCR4;
		this.util=objetoUtil;
		this.control =objetoControl;
		setBounds(100, 100, 826, 616);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new MatteBorder(2, 2, 2, 2, (Color) new Color(160, 160, 160)));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		{
			JLabel lblGestinDeProfesores = new JLabel("Gesti\u00F3n de Profesores\r\n");
			lblGestinDeProfesores.setFont(new Font("Ravie", Font.PLAIN, 16));
			lblGestinDeProfesores.setBounds(277, 16, 262, 20);
			contentPanel.add(lblGestinDeProfesores);
		}
		{
			JLabel lblNewLabel = new JLabel("Profesores registrados");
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
				if (valido==false) {
					JOptionPane.showMessageDialog(GestionProfesor.this,
							"Debe introducir el nombre de un profesor");
				} else {
					valido=util.validarLetras(nombre);
					if(valido==false){
						JOptionPane.showMessageDialog(GestionProfesor.this,
								"Un nombre no puede contener n\u00fameros");
					}else{
						Profesor p= cR4.buscarProfesor(nombre);

						if (p == null) {
							JOptionPane.showMessageDialog(GestionProfesor.this,
									"El profesor no existe");
						} else {
							btnLimpiar.setEnabled(true);
							
							DefaultTableModel modelo = (DefaultTableModel) table.getModel();

							modelo.setRowCount(0);

							modelo.addRow(new Object[] {
									p.getNombre()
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
		scrollPane.setViewportView(table);
		contentPanel.add(scrollPane);

		ArrayList<Profesor> lista = control.obtenerProfesores();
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
				Agregar_Profesor ventana= new Agregar_Profesor();
				ventana.setVisible(true);
			}
		});
		btnAgregar.setBorder(new BevelBorder(BevelBorder.LOWERED, new Color(255, 255, 255), Color.WHITE, new Color(192, 192, 192), Color.LIGHT_GRAY));
		btnAgregar.setForeground(Color.WHITE);
		btnAgregar.setBackground(new Color(0, 100, 0));
		btnAgregar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnAgregar.setBounds(68, 433, 115, 29);
		contentPanel.add(btnAgregar);

		btnModificar = new JButton("Modificar");
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int fila = table.getSelectedRow();
				String nombre = table.getValueAt(fila, 0).toString();
				Profesor profesor = cR4.buscarProfesor(nombre);

				Modificar_Profesor ventana = new Modificar_Profesor(profesor);
				ventana.setVisible(true);

			}
		});
		btnModificar.setForeground(Color.WHITE);
		btnModificar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnModificar.setBorder(new BevelBorder(BevelBorder.LOWERED, new Color(255, 255, 255), Color.WHITE, new Color(192, 192, 192), Color.LIGHT_GRAY));
		btnModificar.setBackground(new Color(0, 0, 205));
		btnModificar.setBounds(251, 433, 115, 29);
		contentPanel.add(btnModificar);
		btnModificar.setEnabled(false);

		btnMostrar = new JButton("Mostrar");
		btnMostrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				Mostrar_Profesor ventana= new Mostrar_Profesor();
				ventana.setVisible(true);
			}
		});
		btnMostrar.setForeground(Color.WHITE);
		btnMostrar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnMostrar.setBorder(new BevelBorder(BevelBorder.LOWERED, new Color(255, 255, 255), Color.WHITE, new Color(192, 192, 192), Color.LIGHT_GRAY));
		btnMostrar.setBackground(new Color(148, 0, 211));
		btnMostrar.setBounds(434, 431, 115, 29);
		contentPanel.add(btnMostrar);
		btnMostrar.setEnabled(false);
		

		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int fila = table.getSelectedRow();
				if (fila == -1) {
				    JOptionPane.showMessageDialog(GestionProfesor.this,
				            "Debe seleccionar un profesor");
				} else {

				    int opcion = JOptionPane.showConfirmDialog(
				            GestionProfesor.this,
				            "¿Estás seguro de que deseas eliminar a este profesor?",
				            "Confirmar eliminación",
				            JOptionPane.YES_NO_OPTION,
				            JOptionPane.QUESTION_MESSAGE
				    );

				    if (opcion == JOptionPane.YES_OPTION) {
				        String nombre = table.getValueAt(fila, 0).toString();
				        control.eliminarProfesor(nombre);

				        DefaultTableModel modelo = (DefaultTableModel) table.getModel();
				        modelo.removeRow(fila);
				    }
				}
			}
		});
		btnEliminar.setForeground(Color.WHITE);
		btnEliminar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		btnEliminar.setBorder(new BevelBorder(BevelBorder.LOWERED, new Color(255, 255, 255), Color.WHITE, new Color(192, 192, 192), Color.LIGHT_GRAY));
		btnEliminar.setBackground(new Color(220, 20, 60));
		btnEliminar.setBounds(617, 431, 115, 29);
		contentPanel.add(btnEliminar);
		btnEliminar.setEnabled(false);


		JButton button_1 = new JButton("Atr\u00E1s");
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dispose();
			}
		});
		button_1.setFont(new Font("Sylfaen", Font.PLAIN, 16));
		button_1.setBounds(674, 515, 115, 29);
		contentPanel.add(button_1);


		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				DefaultTableModel modelo = (DefaultTableModel) table.getModel();

				modelo.setRowCount(0);

				ArrayList<Profesor> lista = control.obtenerProfesores();

				for (int i = 0; i < lista.size(); i++) {
					Object[] fila = {lista.get(i).getNombre()};
					modelo.addRow(fila);
				}

				btnLimpiar.setEnabled(false);
				textField.setText("");
			}
		});

		btnLimpiar.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		btnLimpiar.setBounds(555, 135, 115, 29);
		contentPanel.add(btnLimpiar);
		btnLimpiar.setEnabled(false);
	
	table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {

		public void valueChanged(ListSelectionEvent e) {

			if (!e.getValueIsAdjusting()) {

				if (table.getSelectedRow() != -1) {
					btnModificar.setEnabled(true);
					btnMostrar.setEnabled(true);
					btnEliminar.setEnabled(true);
				}
				else {
					btnModificar.setEnabled(false);
					btnMostrar.setEnabled(false);
					btnEliminar.setEnabled(false);
				}
			}
		}
	});
	
}
}


