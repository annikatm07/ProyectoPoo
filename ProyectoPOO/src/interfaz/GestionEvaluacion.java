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
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import logica.UtilesDeValidaciones;
import logica.entidades.Estudiante;
import logica.entidades.FTC;
import controladora.ControladoraGestion;

public class GestionEvaluacion extends JDialog {


	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTable table;
	private UtilesDeValidaciones util;
	private ControladoraGestion control;
	private JButton btnModificar;
	private JButton btnLimpiar;
	private Estudiante estudiante;
	
	public GestionEvaluacion(Estudiante e,ControladoraGestion controlG, UtilesDeValidaciones objetoUtil) {
	
		setModal(true);
		this.util = objetoUtil;
		this.estudiante = e;
		this.control = controlG;
		setBounds(100, 100, 826, 616);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new MatteBorder(2, 2, 2, 2, (Color) new Color(160, 160, 160)));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		{
			JLabel lblGestinDeEstudiantes = new JLabel("Gesti\u00F3n de Evaluaciones\r\n");
			lblGestinDeEstudiantes.setFont(new Font("Ravie", Font.PLAIN, 16));
			lblGestinDeEstudiantes.setBounds(277, 16, 262, 20);
			contentPanel.add(lblGestinDeEstudiantes);
		}
		{
			JLabel lblNewLabel = new JLabel("Seleccione un asignatura :");
			lblNewLabel.setFont(new Font("Sylfaen", Font.PLAIN, 18));
			lblNewLabel.setBounds(29, 96, 204, 20);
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
				if (valido == false){
					JOptionPane.showMessageDialog(GestionEvaluacion.this,"Debe introducir el nombre de un estudiante");
				} else {
					valido = util.validarLetras(nombre);
					if(valido == false){
						JOptionPane.showMessageDialog(GestionEvaluacion1.this,"Un nombre no puede contener n\u00fameros");
						}else{
							DefaultTableModel modelo = (DefaultTableModel) table.getModel();
							modelo.setRowCount(0);

							ArrayList<Estudiante> lista = control.obtenerEstudiantes();
							int encontrados = 0;
							for (int i = 0; i < lista.size(); i++) {
								Estudiante estudiante = lista.get(i);
								if (estudiante.getNombre().equalsIgnoreCase(nombre)) {
									Object[] fila = {
											estudiante.getNombre(),
											lista.get(i).getCi(),
											estudiante.getId()
									};
									modelo.addRow(fila);
									encontrados++;
								}
							}
							if (encontrados == 0) {
								JOptionPane.showMessageDialog(GestionEvaluacion1.this,"El estudiante no existe");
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
		scrollPane.
		setViewportView(table);
		contentPanel.add(scrollPane);
		actualizarTabla();

		btnModificar = new JButton("Acceder a las Evaluaciones");//ME lleva a otra ventana donde muestrro las evaluaciones del estudiante y el puede seleccionar una
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int fila = table.getSelectedRow();
				if (fila != -1) {
				    String id = table.getValueAt(fila, 2).toString();
				    Estudiante estudiante = FTC.getInstancia().buscarEstudiante(id);
				    if (estudiante != null) {
				    	GestionEvaluacion ventana = new GestionEvaluacion(estudiante);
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
		btnModificar.setBounds(29, 433, 337, 29);
		contentPanel.add(btnModificar);
		btnModificar.setEnabled(false);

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
				ArrayList<Estudiante> lista = control.obtenerEstudiantes();
				for (int i = 0; i < lista.size(); i++) {
					Object[] fila = {lista.get(i).getNombre()};
					modelo.addRow(fila);
				}
				btnLimpiar.setEnabled(false);
				textField.setText("");
			}
		});
		btnLimpiar.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		btnLimpiar.setEnabled(false);
		btnLimpiar.setBounds(544, 137, 115, 29);
		contentPanel.add(btnLimpiar);
		
		table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {

			public void valueChanged(ListSelectionEvent e) {
				if (!e.getValueIsAdjusting()) {
					if (table.getSelectedRow() != -1) {
						btnModificar.setEnabled(true);
						btnMostrar.setEnabled(true);
						btnEliminar.setEnabled(true);
					}else {
						btnModificar.setEnabled(false);
						btnMostrar.setEnabled(false);
						btnEliminar.setEnabled(false);
					}
				}
			}
		});
	}
	
	public void actualizarTabla(){
		ArrayList <Estudiante> lista = control.obtenerEstudiantes();
		String[] columnas = {"Nombres","Carnet de identidad","ID"};
		DefaultTableModel modelo = new DefaultTableModel(columnas, 0){
			@Override
	        public boolean isCellEditable(int fila, int columna) {
	            return false;
	        }
	    };
		for(int i=0;i<lista.size();i++){
			Object[] fila = {
					lista.get(i).getNombre(),
					lista.get(i).getCi(),
					lista.get(i).getId(),
			};
			modelo.addRow(fila);
		}
		table.setModel(modelo);
		
		table.getColumnModel().getColumn(2).setMinWidth(0);
		table.getColumnModel().getColumn(2).setMaxWidth(0);
		table.getColumnModel().getColumn(2).setPreferredWidth(0);

}
