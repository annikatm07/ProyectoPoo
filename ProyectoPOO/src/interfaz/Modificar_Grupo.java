package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import controladora.ControladoraGestion;
import logica.UtilesDeValidaciones;
import logica.entidades.Estudiante;
import logica.entidades.Grupo;
import logica.enumerados.AnnoAcademico;

public class Modificar_Grupo extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JComboBox comboBox;
	private JTextField textField;
	private ControladoraGestion control;
	private JRadioButton rdbtnGrupoDeArrastre;
	private JRadioButton rdbtnGrupoAcademico;
	private ButtonGroup grupoTipo;
	private JTable table;
	private Grupo grupo;
	private ArrayList<Estudiante> marcados;

	public Modificar_Grupo(Grupo objetoGrupo) {
		setModal(true);
		this.control = new ControladoraGestion();
		this.grupo = objetoGrupo;
		this.marcados = new ArrayList<>(grupo.getEstudiantes());
		setForeground(new Color(230, 230, 250));
		setBounds(100, 100, 785, 620);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblAgregarGrupo = new JLabel("Modificar Grupo");
			lblAgregarGrupo.setBounds(279, 32, 199, 22);
			lblAgregarGrupo.setFont(new Font("Ravie", Font.PLAIN, 16));
			contentPanel.add(lblAgregarGrupo);
		}
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(31, 127, 274, 26);
		contentPanel.add(textField);

		JLabel label = new JLabel("Nombre:");
		label.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		label.setBounds(31, 100, 69, 20);
		contentPanel.add(label);

		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Selecionar Categor\u00EDa", "Primero", "Segundo", "Tercero", "Cuarto", "Quinto", "Sexto"}));
		comboBox.setBounds(426, 129, 273, 22);
		contentPanel.add(comboBox);

		JButton btnAceptar = new JButton("Aceptar");
		btnAceptar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {

				String categoria = (String) comboBox.getSelectedItem();
				boolean grupoArrastre = rdbtnGrupoDeArrastre.isSelected();
				ArrayList<Estudiante> estudiantes = new ArrayList <Estudiante>();
				AnnoAcademico annoAcademico = null;
				boolean haySeleccion = buscarEstudiantesSeleccionados(estudiantes);

				if (categoria.equals("Primero")){
					annoAcademico = AnnoAcademico.PRIMERO;
				}
				else if (categoria.equals("Segundo")){
					annoAcademico = AnnoAcademico.SEGUNDO;
				}
				else if  (categoria.equals("Tercero")) {
					annoAcademico = AnnoAcademico.TERCERO;
				}
				else if (categoria.equals("Cuarto")) {
					annoAcademico = AnnoAcademico.CUARTO;
				}
				else if (categoria.equals("Quinto")) {
					annoAcademico = AnnoAcademico.QUINTO;
				}
				else if (categoria.equals("Sexto")) {
					annoAcademico = AnnoAcademico.SEXTO;
				}

				String nombre = textField.getText().trim();
				if (UtilesDeValidaciones.getInstancia().validarEspacio(nombre) == false || comboBox.getSelectedIndex() == 0 ||
						(!rdbtnGrupoAcademico.isSelected() && !rdbtnGrupoDeArrastre.isSelected()) || !haySeleccion){

					JOptionPane.showMessageDialog(null,"Debe completar todos los campos para poder guardar el grupo.");	
				}else{
					boolean huboCambios = false;
					if (!nombre.equals(grupo.getNombre()) || annoAcademico != grupo.getAnno() || cambiaronMarcados(obtenerEstudiantesSeleccionados()) ) {
						huboCambios = true;	
					}
					if (!huboCambios) {
						JOptionPane.showMessageDialog(null, "No se realizó ningún cambio.");
					}else{
						estudiantes = obtenerEstudiantesSeleccionados();
						control.modificarGrupo(grupo.getId(),nombre,annoAcademico,grupoArrastre,estudiantes);
						JOptionPane.showMessageDialog(null,"Grupo modificado correctamente.");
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

		JLabel lblAoAcadmico = new JLabel("A\u00F1o Acad\u00E9mico:\r\n");
		lblAoAcadmico.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		lblAoAcadmico.setBounds(428, 100, 152, 20);
		contentPanel.add(lblAoAcadmico);

		rdbtnGrupoAcademico = new JRadioButton("Grupo Academico");
		rdbtnGrupoAcademico.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				actualizarTablaGAcademico();
			}
		});
		rdbtnGrupoAcademico.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		rdbtnGrupoAcademico.setBounds(31, 209, 170, 25);
		contentPanel.add(rdbtnGrupoAcademico);

		rdbtnGrupoDeArrastre = new JRadioButton("Grupo de Arrastre");
		rdbtnGrupoDeArrastre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				actualizarTablaGArrastre();	
			}
		});
		
		rdbtnGrupoDeArrastre.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		rdbtnGrupoDeArrastre.setBounds(257, 208, 170, 25);
		contentPanel.add(rdbtnGrupoDeArrastre);

		grupoTipo = new ButtonGroup();
		grupoTipo.add(rdbtnGrupoAcademico);
		grupoTipo.add(rdbtnGrupoDeArrastre);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(43, 319, 646, 173);
		contentPanel.add(scrollPane);

		table = new JTable();
		scrollPane.setViewportView(table);
		cargarTabla(control.obtenerEstudiantes());

		JLabel lblSeleccioneLosEstudiantes = new JLabel("Seleccione los estudiantes:");
		lblSeleccioneLosEstudiantes.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		lblSeleccioneLosEstudiantes.setBounds(43, 286, 199, 20);
		contentPanel.add(lblSeleccioneLosEstudiantes);;
		cargarDatos();
	}

	private boolean buscarEstudiantesSeleccionados(ArrayList<Estudiante> estudiantes) {
		DefaultTableModel modelo = (DefaultTableModel) table.getModel();
		ArrayList<Estudiante> disponibles = control.obtenerEstudiantes();
		boolean haySeleccion = false;
		for (int i = 0; i < modelo.getRowCount(); i++) {
			Boolean seleccionado = (Boolean) modelo.getValueAt(i, 0);
			if (Boolean.TRUE.equals(seleccionado)) {
				haySeleccion = true;
				String idTabla = String.valueOf(modelo.getValueAt(i, 3));
				for (Estudiante e : disponibles) {
					if (String.valueOf(e.getId()).equals(idTabla)) {
						estudiantes.add(e);
						break;
					}
				}
			}
		}
		return haySeleccion;
	}
	
	private boolean cambiaronMarcados(ArrayList<Estudiante> seleccionados) {
	    ArrayList<Estudiante> originales = grupo.getEstudiantes();
	    if (seleccionados.size() != originales.size()) {
	        return true;
	    }
	    for (Estudiante original : originales) {
	        boolean encontrado = false;
	        for (Estudiante seleccionado : seleccionados) {
	            if (original.getId() == seleccionado.getId()) {
	                encontrado = true;
	                break;
	            }
	        }

	        if (!encontrado) {
	            return true;
	        }
	    }

	    return false;
	}

	public ArrayList<Estudiante> obtenerEstudiantesSeleccionados() {
	    ArrayList<Estudiante> estudiantes = new ArrayList<>();
	    DefaultTableModel modelo = (DefaultTableModel) table.getModel();
	    ArrayList<Estudiante> todos = control.obtenerEstudiantes();
	    for (int i = 0; i < modelo.getRowCount(); i++) {
	        Boolean seleccionado = (Boolean) modelo.getValueAt(i, 0);
	        if (Boolean.TRUE.equals(seleccionado)) {
	            String idTabla = String.valueOf(modelo.getValueAt(i, 3));
	            for (Estudiante e : todos) {
	                if (String.valueOf(e.getId()).equals(idTabla)) {
	                    estudiantes.add(e);
	                    break;
	                }
	            }
	        }
	    }
	    return estudiantes;
	}

	public void actualizarTablaGAcademico(){
		ArrayList<Estudiante> lista = control.obtenerEstudiantesSinGrupoAcademico();
		cargarTabla(lista);
	}

	public void actualizarTablaGArrastre(){
		ArrayList<Estudiante> lista = control.obtenerEstudiantesSinGrupoArrastre();
		cargarTabla(lista);
	}
	
	public void cargarTabla(ArrayList<Estudiante> lista) {
	    String[] columnas = {
	        "Seleccionar",
	        "Nombres",
	        "Carnet de identidad",
	        "ID"
	    };
	    DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
	        @Override
	        public Class<?> getColumnClass(int columna) {
	            if (columna == 0) {
	                return Boolean.class;
	            }
	            return String.class;
	        }

	        @Override
	        public boolean isCellEditable(int fila, int columna) {
	            return columna == 0;
	        }
	    };
	    for (int i = 0; i < lista.size(); i++) {
	        Object[] fila = {
	            false,
	            lista.get(i).getNombre(),
	            lista.get(i).getCi(),
	            String.valueOf(lista.get(i).getId())
	        };
	        modelo.addRow(fila);
	    }
	    table.setModel(modelo);
	    table.getColumnModel().getColumn(3).setMinWidth(0);
	    table.getColumnModel().getColumn(3).setMaxWidth(0);
	    table.getColumnModel().getColumn(3).setPreferredWidth(0);
	}
	public void cargarTablaM(ArrayList<Estudiante> lista, ArrayList<Estudiante> seleccionados) {
		String[] columnas = {
				"Seleccionar",
				"Nombres",
				"Carnet de identidad",
				"ID"
		};
		DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {

			@Override
			public Class<?> getColumnClass(int columna) {
				if (columna == 0) {
					return Boolean.class;
				}
				return String.class;
			}

			@Override
			public boolean isCellEditable(int fila, int columna) {
				return columna == 0;
			}
		};

		for (Estudiante e : lista) {
			boolean marcado = false;
			for (Estudiante seleccionado : seleccionados) {
				if (e.getId() == seleccionado.getId()) {
					marcado = true;
					break;
				}
			}
			Object[] fila = {
					marcado,
					e.getNombre(),
					e.getCi(),
					String.valueOf(e.getId())
			};
			modelo.addRow(fila);
		}
		table.setModel(modelo);
		table.getColumnModel().getColumn(3).setMinWidth(0);
		table.getColumnModel().getColumn(3).setMaxWidth(0);
		table.getColumnModel().getColumn(3).setPreferredWidth(0);
	}
	
	private void cargarDatos() {
	    marcados = new ArrayList<>(grupo.getEstudiantes());
	    ArrayList<Estudiante> disponibles;
	    
	    if (grupo.isGrupoDeArrastre()) {
	        rdbtnGrupoDeArrastre.setSelected(true);
	        disponibles = control.obtenerEstudiantesSinGrupoArrastre();
	    } else {
	        rdbtnGrupoAcademico.setSelected(true);
	        disponibles = control.obtenerEstudiantesSinGrupoAcademico();
	    }
	    for (Estudiante e : marcados) {
	        disponibles.add(e);
	    }
	    cargarTablaM(disponibles, marcados);

	    textField.setText(grupo.getNombre());

	    if (grupo.getAnno() == AnnoAcademico.PRIMERO) {
	        comboBox.setSelectedItem("Primero");
	    } else if (grupo.getAnno() == AnnoAcademico.SEGUNDO) {
	        comboBox.setSelectedItem("Segundo");
	    } else if (grupo.getAnno() == AnnoAcademico.TERCERO) {
	        comboBox.setSelectedItem("Tercero");
	    } else if (grupo.getAnno() == AnnoAcademico.CUARTO) {
	        comboBox.setSelectedItem("Cuarto");
	    } else if (grupo.getAnno() == AnnoAcademico.QUINTO) {
	        comboBox.setSelectedItem("Quinto");
	    } else if (grupo.getAnno() == AnnoAcademico.SEXTO) {
	        comboBox.setSelectedItem("Sexto");
	    }
	}
}
