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
import logica.entidades.Estudiante;
import logica.entidades.FTC;
import logica.entidades.Profesor;
import controladora.ControladoraGestion;
import controladora.ControladoraReporte4;

public class GestionProfesor extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTable table;
	private UtilesDeValidaciones util;
	private ControladoraGestion control;
	private JButton btnModificar;
	private JButton btnMostrar;
	private JButton btnEliminar;
	private JButton btnLimpiar;

	public GestionProfesor(ControladoraGestion objetoControl, UtilesDeValidaciones objetoUtil) {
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
				boolean valido = util.validarEspacio(nombre);

				if (valido == false) {
					JOptionPane.showMessageDialog(GestionProfesor.this,
							"Debe introducir el nombre de un profesor");
				} else {
					valido = util.validarLetras(nombre);

					if (valido == false) {
						JOptionPane.showMessageDialog(GestionProfesor.this,
								"Un nombre no puede contener números");
					} else {

						DefaultTableModel modelo = (DefaultTableModel) table.getModel();
						modelo.setRowCount(0);

						ArrayList<Profesor> lista = control.obtenerProfesores();
						int encontrados = 0;

						for (int i = 0; i < lista.size(); i++) {

							Profesor profesor = lista.get(i);

							if (profesor.getNombre().equalsIgnoreCase(nombre)) {

								Object[] fila = {
										profesor.getNombre(),
										profesor.getId()
								};

								modelo.addRow(fila);
								encontrados++;
							}
						}

						btnLimpiar.setEnabled(true);

						if (encontrados == 0) {
							JOptionPane.showMessageDialog(GestionProfesor.this,
									"No existe ningún profesor con ese nombre");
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

		String[] columnas = {"Nombres", "ID"};
		DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

		table.setModel(modelo);

		table.getColumnModel().getColumn(1).setMinWidth(0);
		table.getColumnModel().getColumn(1).setMaxWidth(0);
		table.getColumnModel().getColumn(1).setWidth(0);

		table.setBounds(39, 382, 727, -146);
		scrollPane.setViewportView(table);
		contentPanel.add(scrollPane);

		ArrayList<Profesor> lista = control.obtenerProfesores();
		System.out.println(lista.size());
		for(int i=0;i<lista.size();i++){
			Object[] fila = {
					lista.get(i).getNombre(),
					lista.get(i).getId()
			};

			modelo.addRow(fila);
		}
		table.setModel(modelo);

		JButton btnAgregar = new JButton("+ Agregar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				Agregar_Profesor ventana = new Agregar_Profesor();
				ventana.setModal(true);
				ventana.setVisible(true);
				actualizarTabla();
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

				if (fila != -1) {

					String id = table.getValueAt(fila, 1).toString();
					Profesor profesor = FTC.getInstancia().buscarProfesor(id);

					if (profesor != null) {
						Modificar_Profesor ventana = new Modificar_Profesor(profesor);
						ventana.setModal(true);
						ventana.setVisible(true);
						actualizarTabla();
					}
				}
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
				int fila = table.getSelectedRow();

				if (fila != -1) {
					String id = table.getValueAt(fila, 1).toString();
					Profesor seleccionado = FTC.getInstancia().buscarProfesor(id);

					if (seleccionado != null) {
						Mostrar_Profesor ventana = new Mostrar_Profesor(seleccionado);
						ventana.setVisible(true);
					}
				}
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
						String id = table.getValueAt(fila, 1).toString();
						control.eliminarProfesor(id);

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
					Object[] fila = {
							lista.get(i).getNombre(),
							lista.get(i).getId()
					};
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
	public void actualizarTabla() {

		ArrayList<Profesor> lista = control.obtenerProfesores();

		String[] columnas = {"Nombres", "ID"};

		DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {

			@Override
			public boolean isCellEditable(int fila, int columna) {
				return false;
			}
		};

		for (int i = 0; i < lista.size(); i++) {

			Object[] fila = {
					lista.get(i).getNombre(),
					lista.get(i).getId()
			};

			modelo.addRow(fila);
		}

		table.setModel(modelo);

		table.getColumnModel().getColumn(1).setMinWidth(0);
		table.getColumnModel().getColumn(1).setMaxWidth(0);
		table.getColumnModel().getColumn(1).setWidth(0);
	}
}


