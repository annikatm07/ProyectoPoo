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
import logica.entidades.FTC;
import logica.entidades.Grupo;
import logica.entidades.Profesor;
import logica.enumerados.Semestre;
import controladora.ControladoraGestion;

public class Agregar_PlanificacionDocente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTable table;
	private ControladoraGestion control;
	private Asignatura a;
	private Grupo g;
	private Profesor p;
	private JTable table_2;
	private JTable table_3;
	private JComboBox comboBox;
	private JTable table_1;
	private JTable table_4;
	
	public Agregar_PlanificacionDocente() {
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
					JLabel lblAgregarGrupo = new JLabel("Agregar Evaluación");
					lblAgregarGrupo.setBounds(245, 31, 273, 22);
					lblAgregarGrupo.setFont(new Font("Ravie", Font.PLAIN, 16));
					contentPanel.add(lblAgregarGrupo);
				}
				
				JLabel lblSemestre = new JLabel("Semestre:");
				lblSemestre.setFont(new Font("Sylfaen", Font.PLAIN, 18));
				lblSemestre.setBounds(414, 316, 124, 20);
				contentPanel.add(lblSemestre);
				
				comboBox = new JComboBox();
				comboBox.setModel(new DefaultComboBoxModel(new String[] { "Seleccione un semestre", "Primer","Segundo"}));
				comboBox.setBounds(414, 349, 273, 22);
				contentPanel.add(comboBox);
				
				

				JButton btnAceptar = new JButton("Aceptar");
				btnAceptar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent arg0) {
						
						int fila = table.getSelectedRow();
						int fila1 = table_1.getSelectedRow();
						int fila2 = table_2.getSelectedRow();
						
						String categoriaSemestre = (String) comboBox.getSelectedItem();
						Semestre semestre= null;
						
						if (categoriaSemestre.equals("Primer")){
							semestre = Semestre.PRIMER;
						}
						else if (categoriaSemestre.equals("Segundo")){
							 semestre = Semestre.SEGUNDO;
						}

						if (comboBox.getSelectedIndex() == 0 || (fila == -1) || (fila1 == -1) || (fila2 == -1)){
							JOptionPane.showMessageDialog(null,"Debe completar todos los campos para poder guardar el plan docente.");	
						}else{
							String idAsignatura = table.getValueAt(fila, 1).toString();
							a = FTC.getInstancia().buscarAsignatura(idAsignatura);
							
							String idGrupo = table_1.getValueAt(fila1, 1).toString();
							g = FTC.getInstancia().buscarGrupo(idGrupo);
							
							String idProfesor = table_2.getValueAt(fila2, 1).toString();
							p = FTC.getInstancia().buscarProfesor(idProfesor);


							control.crearPlanDocente(semestre,p,a,g);
							JOptionPane.showMessageDialog(null,"Plan docente agregado correctamente.");
							dispose();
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
				scrollPane.setBounds(43, 101, 252, 189);
				contentPanel.add(scrollPane);
				
				table = new JTable();
				scrollPane.setViewportView(table);
				actualizarTablaAsignatura();
				
				JLabel lblSeleccioneLosEstudiantes = new JLabel("Seleccione la Asignatura:");
				lblSeleccioneLosEstudiantes.setFont(new Font("Sylfaen", Font.PLAIN, 18));
				lblSeleccioneLosEstudiantes.setBounds(43, 316, 199, 20);
				contentPanel.add(lblSeleccioneLosEstudiantes);
				
				
				
				JLabel lblProfesor = new JLabel("Seleccione el Profesor:");
				lblProfesor.setFont(new Font("Sylfaen", Font.PLAIN, 18));
				lblProfesor.setBounds(414, 68, 188, 20);
				contentPanel.add(lblProfesor);
				
				JLabel lblEstadoAsignatura = new JLabel("Seleccione el Grupo:");
				lblEstadoAsignatura.setFont(new Font("Sylfaen", Font.PLAIN, 18));
				lblEstadoAsignatura.setBounds(43, 68, 177, 20);
				contentPanel.add(lblEstadoAsignatura);
				
				JScrollPane scrollPane_1 = new JScrollPane();
				scrollPane_1.setBounds(414, 101, 252, 189);
				contentPanel.add(scrollPane_1);
				
				table_1 = new JTable();
				scrollPane_1.setViewportView(table_1);
				actualizarTablaGrupos();
				
				JScrollPane scrollPane_2 = new JScrollPane();
				scrollPane_2.setBounds(43, 349, 252, 189);
				contentPanel.add(scrollPane_2);
				
				table_2 = new JTable();
				scrollPane_2.setViewportView(table_2);;
				actualizarTablaProfesores();
				
		}

			
		public void actualizarTablaAsignatura() {

	        ArrayList<Asignatura> lista = control.obtenerAsignaturas();

	        String[] columnas = {
	                "Nombres",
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
	                    lista.get(i).getId()
	            };
	            modelo.addRow(fila);
	        }

	        table.setModel(modelo);

	        table.getColumnModel().getColumn(1).setMinWidth(0);
	        table.getColumnModel().getColumn(1).setMaxWidth(0);
	        table.getColumnModel().getColumn(1).setWidth(0);
	    }
		
		public void actualizarTablaProfesores() {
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

				table_2.setModel(modelo);

				table_2.getColumnModel().getColumn(1).setMinWidth(0);
				table_2.getColumnModel().getColumn(1).setMaxWidth(0);
				table_2.getColumnModel().getColumn(1).setWidth(0);
			}
			
	    
		public void actualizarTablaGrupos() {
			
			ArrayList <Grupo> lista = control.obtenerGrupos();
			String[] columnas = {"Nombres", "ID"};
			DefaultTableModel modelo = new DefaultTableModel(columnas, 0){
				@Override
		        public boolean isCellEditable(int fila, int columna) {
		            return false;
		        }
		    };
			for(int i=0;i<lista.size();i++){
				Object[] fila = {
						lista.get(i).getNombre(),
						lista.get(i).getId(),
				};
				modelo.addRow(fila);
			}
			table_1.setModel(modelo);
			table_1.getColumnModel().getColumn(1).setMinWidth(0);
			table_1.getColumnModel().getColumn(1).setMaxWidth(0);
			table_1.getColumnModel().getColumn(1).setPreferredWidth(0);
	}
}


