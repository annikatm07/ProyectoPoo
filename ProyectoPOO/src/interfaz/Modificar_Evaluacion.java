package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import logica.entidades.Asignatura;
import logica.entidades.Estudiante;
import logica.entidades.Evaluacion;
import logica.entidades.FTC;
import logica.enumerados.CargoConsejo;
import logica.enumerados.CategoriaCientifica;
import logica.enumerados.CategoriaDocente;
import logica.enumerados.EstadoAsignatura;
import logica.enumerados.Nota;
import controladora.ControladoraGestion;

public class Modificar_Evaluacion extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private Estudiante estudiante;
    private JComboBox comboBox;
    private JComboBox comboBox_1;
    private JComboBox comboBox_2;
	private JTable table;
	private ControladoraGestion control;
	private Asignatura a;
	private Evaluacion evaluacion;

	public Modificar_Evaluacion(Estudiante objetoEstudiante, Evaluacion objetoEvaluacion) {
		
			    this.estudiante = objetoEstudiante;
			    this.evaluacion = objetoEvaluacion;
				setModal(true);
				this.control = new ControladoraGestion();
				setForeground(new Color(230, 230, 250));
				setBounds(100, 100, 785, 620);
				getContentPane().setLayout(new BorderLayout());
				contentPanel.setBackground(new Color(230, 230, 250));
				contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
				getContentPane().add(contentPanel, BorderLayout.CENTER);
				contentPanel.setLayout(null);
				{
					JLabel lblAgregarGrupo = new JLabel("Modificar Evaluaci\u00F3n");
					lblAgregarGrupo.setBounds(245, 31, 273, 22);
					lblAgregarGrupo.setFont(new Font("Ravie", Font.PLAIN, 16));
					contentPanel.add(lblAgregarGrupo);
				}
				
				JLabel lblNota = new JLabel("Nota1:");
				lblNota.setFont(new Font("Sylfaen", Font.PLAIN, 18));
				lblNota.setBounds(31, 100, 69, 20);
				contentPanel.add(lblNota);
				
				comboBox = new JComboBox();
				comboBox.setModel(new DefaultComboBoxModel(new String[] {"Selecionar Categor\u00EDa", "NE", "Dos", "Tres", "Cuatro", "Cinco"}));
				comboBox.setBounds(31, 133, 273, 22);
				contentPanel.add(comboBox);
				
				comboBox_1 = new JComboBox();
				comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"Selecionar Categor\u00EDa", "NE", "Dos", "Tres", "Cuatro", "Cinco"}));
				comboBox_1.setBounds(426, 133, 273, 22);
				contentPanel.add(comboBox_1);
				
				comboBox_2 = new JComboBox();
				comboBox_2.setModel(new DefaultComboBoxModel(new String[] {"Selecionar Categor\u00EDa", "Normal", "Abonada", "Arrastre"}));
				comboBox_2.setBounds(426, 224, 273, 22);
				contentPanel.add(comboBox_2);

				JButton btnAceptar = new JButton("Aceptar");
				btnAceptar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent arg0) {
						
						int fila = table.getSelectedRow();
						
						String categoriaNota1 = (String) comboBox.getSelectedItem();
						Nota nota1= null;
						
						if (categoriaNota1.equals("NE")){
							nota1 = Nota.NE;
						}
						else if (categoriaNota1.equals("Dos")){
							 nota1 = Nota.DOS;
						}
						else if  (categoriaNota1.equals("Tres")) {
							 nota1 = Nota.TRES;
						}
						else if (categoriaNota1.equals("Cuatro")) {
							nota1 = Nota.CUATRO;
						}
						else if (categoriaNota1.equals("Cinco")) {
							nota1 = Nota.CINCO;
						}
						
						String categoriaNota2 = (String) comboBox_1.getSelectedItem();
						Nota nota2= null;
						
						if (categoriaNota2.equals("NE")){
							nota2 = Nota.NE;
						}
						else if (categoriaNota2.equals("Dos")){
							 nota2 = Nota.DOS;
						}
						else if  (categoriaNota2.equals("Tres")) {
							 nota2 = Nota.TRES;
						}
						else if (categoriaNota2.equals("Cuatro")) {
							nota2 = Nota.CUATRO;
						}
						else if (categoriaNota2.equals("Cinco")) {
							nota2 = Nota.CINCO;
						}
						
						String categoriaAsignatura = (String) comboBox_2.getSelectedItem();
						EstadoAsignatura estadoAsignatura = null;
						
						if (categoriaAsignatura.equals("Normal")){
							estadoAsignatura = EstadoAsignatura.NORMAL;
						}
						else if (categoriaAsignatura.equals("Abonada")){
							estadoAsignatura = EstadoAsignatura.ABONADA;
						
						}
						else if  (categoriaAsignatura.equals("Arrastre")) {
							estadoAsignatura = EstadoAsignatura.ARRASTRE;
						}

						if (comboBox.getSelectedIndex() == 0 || comboBox_1.getSelectedIndex() == 0 || comboBox.getSelectedIndex() == 0 || (fila == -1)){
							JOptionPane.showMessageDialog(null,"Debe completar todos los campos para poder guardar el grupo.");	
						}else{
							
							String id = table.getValueAt(fila, 3).toString();
							a = FTC.getInstancia().buscarAsignatura(id);

							control.modificarEvaluacion(estudiante,evaluacion.getId(),nota1, nota2, estadoAsignatura, a);
							JOptionPane.showMessageDialog(null,"Evaluación modificada correctamente.");
							dispose();
						}
						}
				}
					
				});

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

				
				JScrollPane scrollPane = new JScrollPane();
				scrollPane.setBounds(43, 319, 646, 173);
				contentPanel.add(scrollPane);
				
				table = new JTable();
				scrollPane.setViewportView(table);
				actualizarTabla();
				
				JLabel lblSeleccioneLosEstudiantes = new JLabel("Seleccione la Asignatura:");
				lblSeleccioneLosEstudiantes.setFont(new Font("Sylfaen", Font.PLAIN, 18));
				lblSeleccioneLosEstudiantes.setBounds(43, 286, 199, 20);
				contentPanel.add(lblSeleccioneLosEstudiantes);
				
				
				
				JLabel lblNota_1 = new JLabel("Nota2:");
				lblNota_1.setFont(new Font("Sylfaen", Font.PLAIN, 18));
				lblNota_1.setBounds(426, 101, 69, 20);
				contentPanel.add(lblNota_1);
				
				JLabel lblEstadoAsignatura = new JLabel("Estado Asignatura:");
				lblEstadoAsignatura.setFont(new Font("Sylfaen", Font.PLAIN, 18));
				lblEstadoAsignatura.setBounds(426, 191, 177, 20);
				contentPanel.add(lblEstadoAsignatura);;
				
				cargarDatos();
	}
	private void cargarDatos() {
		
		if (evaluacion.getNota1() == Nota.NE){
			comboBox.setSelectedItem("NE");
		}
		else if (evaluacion.getNota1() == Nota.DOS){
			comboBox.setSelectedItem("Dos");
		}
		else if (evaluacion.getNota1() == Nota.TRES) {
			comboBox.setSelectedItem("Tres");
		}
		else if (evaluacion.getNota1() == Nota.CUATRO) {
			comboBox.setSelectedItem("Cuatro");
		}
		else if (evaluacion.getNota1() == Nota.CINCO) {
			comboBox.setSelectedItem("Cinco");
		}
		
		if (evaluacion.getNota2() == Nota.NE){
			comboBox_1.setSelectedItem("NE");
		}
		else if (evaluacion.getNota2() == Nota.DOS){
			comboBox_1.setSelectedItem("Dos");
		}
		else if (evaluacion.getNota2() == Nota.TRES) {
			comboBox_1.setSelectedItem("Tres");
		}
		else if (evaluacion.getNota2() == Nota.CUATRO) {
			comboBox_1.setSelectedItem("Cuatro");
		}
		else if (evaluacion.getNota2() == Nota.CINCO) {
			comboBox_1.setSelectedItem("Cinco");
		}
		
		if (evaluacion.getEstadoAsignatura() == EstadoAsignatura.ABONADA){
			comboBox_2.setSelectedItem("Abonada");
		}
		else if (evaluacion.getEstadoAsignatura() == EstadoAsignatura.ARRASTRE){
			comboBox_2.setSelectedItem("Arrastre");
		}
		else if (evaluacion.getEstadoAsignatura() == EstadoAsignatura.NORMAL) {
			comboBox_2.setSelectedItem("Normal");
		}
		
		Asignatura asignaturaEvaluacion = evaluacion.getAsignatura();
		for (int i = 0; i < table.getRowCount(); i++) {
		    String idTabla = table.getValueAt(i, 3).toString();
		    if (idTabla.equals(asignaturaEvaluacion.getId())) {
		        table.setRowSelectionInterval(i, i);
		        break;
		    }
		}
	}
	
		public void actualizarTabla() {

	        ArrayList<Asignatura> lista = control.obtenerAsignaturas();

	        String[] columnas = {
	                "Nombre de la asignatura",
	                "Año académico",
	                "Semestre",
	                "ID"
	        };

	        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
	            @Override
	            public boolean isCellEditable(int fila, int columna) {
	                return false;
	            }
	        };
	        for (int i = 0; i < lista.size(); i++) {

	            Object[] fila = {
	                    lista.get(i).getNombre(),
	                    lista.get(i).getAnno(),
	                    lista.get(i).getSemestre(),
	                    lista.get(i).getId()
	            };
	            modelo.addRow(fila);
	        }

	        table.setModel(modelo);

	        table.getColumnModel().getColumn(3).setMinWidth(0);
	        table.getColumnModel().getColumn(3).setMaxWidth(0);
	        table.getColumnModel().getColumn(3).setWidth(0);
	    }
		}

