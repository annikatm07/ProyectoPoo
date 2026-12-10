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
import logica.entidades.Asignatura;
import logica.entidades.Estudiante;
import logica.entidades.Evaluacion;
import controladora.ControladoraGestion;

public class GestionEvaluacion extends JDialog {

    private final JPanel contentPanel = new JPanel();
    private JTextField textField;
    private JTable table;
    private UtilesDeValidaciones util;
    private ControladoraGestion control;
    private JButton btnModificar;
    private JButton btnMostrar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JButton btnAgregar;
    private Estudiante estudiante;

    public GestionEvaluacion(Estudiante e, ControladoraGestion controlG, UtilesDeValidaciones objetoUtil) {

        setModal(true);
        this.util = objetoUtil;
        this.estudiante = e;
        this.control = controlG;

        // Diagnóstico (puedes quitarlo después)
        System.out.println("GestionEvaluacion -> estudiante=" + e);
        System.out.println("GestionEvaluacion -> control=" + controlG);

        setBounds(100, 100, 826, 616);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBackground(new Color(230, 230, 250));
        contentPanel.setBorder(new MatteBorder(2, 2, 2, 2, new Color(160, 160, 160)));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        JLabel lblGestinDeEstudiantes = new JLabel("Gestión de Evaluaciones");
        lblGestinDeEstudiantes.setFont(new Font("Ravie", Font.PLAIN, 16));
        lblGestinDeEstudiantes.setBounds(277, 16, 262, 20);
        contentPanel.add(lblGestinDeEstudiantes);

        JLabel lblNewLabel = new JLabel("Seleccione una asignatura :");
        lblNewLabel.setFont(new Font("Sylfaen", Font.PLAIN, 18));
        lblNewLabel.setBounds(29, 96, 240, 20);
        contentPanel.add(lblNewLabel);

        textField = new JTextField();
        textField.setBounds(29, 136, 243, 26);
        contentPanel.add(textField);
        textField.setColumns(10);

        JButton button = new JButton("Buscar");
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                String nombre = textField.getText().trim();
                boolean valido = util.validarEspacio(nombre);
                if (!valido) {
                    JOptionPane.showMessageDialog(GestionEvaluacion.this,
                            "Debe introducir el nombre de una asignatura");
                } else {
                    DefaultTableModel modelo = (DefaultTableModel) table.getModel();
                    modelo.setRowCount(0);
                    ArrayList<Asignatura> lista = control.obtenerAsignaturas();
                    if (lista == null) lista = new ArrayList<>();
                    int encontrados = 0;
                    for (int i = 0; i < lista.size(); i++) {
                        Asignatura asignatura = lista.get(i);
                        if (asignatura.getNombre().equalsIgnoreCase(nombre)) {
                            Object[] fila = {
                                    asignatura.getNombre(),
                                    asignatura.getAnno(),
                                    asignatura.getSemestre(),
                                    asignatura.getHorasClase(),
                                    asignatura.getId()
                            };
                            modelo.addRow(fila);
                            encontrados++;
                        }
                    }
                    btnLimpiar.setEnabled(true);
                    if (encontrados == 0) {
                        JOptionPane.showMessageDialog(GestionEvaluacion.this,
                                "No existe ninguna asignatura con ese nombre");
                    }
                }
            }
        });
        button.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        button.setBounds(379, 135, 115, 29);
        contentPanel.add(button);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(29, 208, 727, 146);
        contentPanel.add(scrollPane);

        table = new JTable();
        scrollPane.setViewportView(table);

        // ✅ actualizarTabla al final, cuando table ya existe
        actualizarTabla();

        btnAgregar = new JButton("+ Agregar");
        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                Agregar_Evaluacion ventana = new Agregar_Evaluacion(estudiante);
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
                    String id = table.getValueAt(fila, 3).toString();
                    Evaluacion evaluacion = control.buscarEvaluacion(estudiante, id);
                    if (evaluacion != null) {
                        Modificar_Evaluacion ventana = new Modificar_Evaluacion(estudiante, evaluacion);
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
                    String id = table.getValueAt(fila, 3).toString();
                    Evaluacion seleccionado = control.buscarEvaluacion(estudiante, id);
                    if (seleccionado != null) {
                        Mostrar_Evaluacion ventana = new Mostrar_Evaluacion(estudiante, seleccionado);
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
                    JOptionPane.showMessageDialog(GestionEvaluacion.this, "Debe seleccionar una evaluación");
                } else {
                    int opcion = JOptionPane.showConfirmDialog(
                            GestionEvaluacion.this,
                            "¿Estás seguro de que deseas eliminar esta evaluación?",
                            "Confirmar eliminación",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE);
                    if (opcion == JOptionPane.YES_OPTION) {
                        // ✅ Ahora toma el id de la fila seleccionada, no el índice 2 fijo
                        String id = table.getValueAt(fila, 3).toString();
                        control.eliminarEvaluacion(estudiante, id);
                        actualizarTabla();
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

        JButton button_1 = new JButton("Atrás");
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
                // ✅ Simplificado: solo refresca la tabla y limpia el campo
                textField.setText("");
                actualizarTabla();
                btnLimpiar.setEnabled(false);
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
                    } else {
                        btnModificar.setEnabled(false);
                        btnMostrar.setEnabled(false);
                        btnEliminar.setEnabled(false);
                    }
                }
            }
        });
    }

    public void actualizarTabla() {
        // ✅ Guardas defensivas
        if (table == null) {
            System.err.println("ERROR: table es null en actualizarTabla()");
            return;
        }
        if (control == null) {
            System.err.println("ERROR: control es null en actualizarTabla()");
            return;
        }
        if (estudiante == null) {
            System.err.println("ERROR: estudiante es null en actualizarTabla()");
            return;
        }

        ArrayList<Evaluacion> lista = control.obtenerEvaluaciones(estudiante);
        if (lista == null) {
            lista = new ArrayList<>();
        }

        String[] columnas = {"Asignatura", "Nota1", "Nota2", "Id"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        for (int i = 0; i < lista.size(); i++) {
            Evaluacion ev = lista.get(i);
            Object[] fila = {
                    (ev.getAsignatura() != null) ? ev.getAsignatura().getNombre() : "",
                    ev.getNota1(),
                    ev.getNota2(),
                    ev.getId()
            };
            modelo.addRow(fila);
        }

        table.setModel(modelo);

        if (table.getColumnModel().getColumnCount() > 3) {
            table.getColumnModel().getColumn(3).setMinWidth(0);
            table.getColumnModel().getColumn(3).setMaxWidth(0);
            table.getColumnModel().getColumn(3).setPreferredWidth(0);
        }
    }
}