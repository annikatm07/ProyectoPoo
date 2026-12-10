
package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.BevelBorder;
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
import logica.entidades.PlanEstudio;
import controladora.ControladoraGestion;

public class GestionPlanEstudio extends JDialog {

    private final JPanel contentPanel = new JPanel();
    private JTextField textField;
    private JTable table;
    private UtilesDeValidaciones util;
    private ControladoraGestion control;
    private JButton btnModificar;
    private JButton btnMostrar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    public GestionPlanEstudio(ControladoraGestion objetoControl,
            UtilesDeValidaciones objetoUtil) {

        this.util = objetoUtil;
        this.control = objetoControl;

        setBounds(100, 100, 826, 616);
        getContentPane().setLayout(new BorderLayout());

        contentPanel.setBackground(new Color(230, 230, 250));
        contentPanel.setBorder(new MatteBorder(2, 2, 2, 2,
                (Color) new Color(160, 160, 160)));

        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        {
            JLabel lblGestion = new JLabel("Gestión de Plan de Estudio");
            lblGestion.setFont(new Font("Ravie", Font.PLAIN, 16));
            lblGestion.setBounds(259, 16, 342, 20);
            contentPanel.add(lblGestion);
        }

        {
            JLabel lblPlanes = new JLabel("Planes de estudio generados");
            lblPlanes.setFont(new Font("Sylfaen", Font.PLAIN, 18));
            lblPlanes.setBounds(29, 96, 250, 20);
            contentPanel.add(lblPlanes);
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

                    JOptionPane.showMessageDialog(GestionPlanEstudio.this,
                            "Debe introducir el nombre de un plan de estudio");

                } else {

                    DefaultTableModel modelo =
                            (DefaultTableModel) table.getModel();

                    modelo.setRowCount(0);

                    ArrayList<PlanEstudio> lista =
                            control.obtenerPlanesEstudio();

                    int encontrados = 0;

                    for (int i = 0; i < lista.size(); i++) {

                        PlanEstudio plan = lista.get(i);

                        if (plan.getNombre().equalsIgnoreCase(nombre)) {

                            Object[] fila = {
                                    plan.getNombre(),
                                    plan.getId()
                            };

                            modelo.addRow(fila);
                            encontrados++;
                        }
                    }

                    btnLimpiar.setEnabled(true);

                    if (encontrados == 0) {

                        JOptionPane.showMessageDialog(GestionPlanEstudio.this,
                                "No existe ningún plan de estudio con ese nombre");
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

        String[] columnas = {"Nombre del plan", "ID"};

        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        table.setModel(modelo);

        scrollPane.setViewportView(table);
        contentPanel.add(scrollPane);

        actualizarTabla();

        JButton btnAgregar = new JButton("+ Agregar");
        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {

                Agregar_PlanEstudio ventana = new Agregar_PlanEstudio();

                ventana.setModal(true);
                ventana.setVisible(true);

                actualizarTabla();
            }
        });

        btnAgregar.setBorder(new BevelBorder(BevelBorder.LOWERED,
                new Color(255, 255, 255), Color.WHITE,
                new Color(192, 192, 192), Color.LIGHT_GRAY));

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

                    PlanEstudio plan =
                            FTC.getInstancia().buscarPlanEstudio(id);

                    if (plan != null) {

                        Modificar_PlanEstudio ventana =
                                new Modificar_PlanEstudio(plan);

                        ventana.setModal(true);
                        ventana.setVisible(true);

                        actualizarTabla();
                    }
                }
            }
        });

        btnModificar.setForeground(Color.WHITE);
        btnModificar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
        btnModificar.setBorder(new BevelBorder(BevelBorder.LOWERED,
                new Color(255, 255, 255), Color.WHITE,
                new Color(192, 192, 192), Color.LIGHT_GRAY));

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

                    PlanEstudio seleccionado =
                            FTC.getInstancia().buscarPlanEstudio(id);

                    if (seleccionado != null) {

                        Mostrar_PlanEstudio ventana =
                                new Mostrar_PlanEstudio(seleccionado);

                        ventana.setVisible(true);
                    }
                }
            }
        });

        btnMostrar.setForeground(Color.WHITE);
        btnMostrar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
        btnMostrar.setBorder(new BevelBorder(BevelBorder.LOWERED,
                new Color(255, 255, 255), Color.WHITE,
                new Color(192, 192, 192), Color.LIGHT_GRAY));

        btnMostrar.setBackground(new Color(148, 0, 211));
        btnMostrar.setBounds(434, 431, 115, 29);
        contentPanel.add(btnMostrar);
        btnMostrar.setEnabled(false);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {

                int fila = table.getSelectedRow();

                if (fila == -1) {

                    JOptionPane.showMessageDialog(GestionPlanEstudio.this,
                            "Debe seleccionar un plan de estudio");

                } else {

                    int opcion = JOptionPane.showConfirmDialog(
                            GestionPlanEstudio.this,
                            "¿Estás seguro de que deseas eliminar este plan de estudio?",
                            "Confirmar eliminación",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE
                    );

                    if (opcion == JOptionPane.YES_OPTION) {

                        String id = table.getValueAt(fila, 1).toString();

                        control.eliminarPlanEstudio(id);

                        DefaultTableModel modelo =
                                (DefaultTableModel) table.getModel();

                        modelo.removeRow(fila);
                    }
                }
            }
        });

        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
        btnEliminar.setBorder(new BevelBorder(BevelBorder.LOWERED,
                new Color(255, 255, 255), Color.WHITE,
                new Color(192, 192, 192), Color.LIGHT_GRAY));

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

                actualizarTabla();

                btnLimpiar.setEnabled(false);
                textField.setText("");
            }
        });

        btnLimpiar.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        btnLimpiar.setBounds(555, 135, 115, 29);
        contentPanel.add(btnLimpiar);
        btnLimpiar.setEnabled(false);

        table.getSelectionModel().addListSelectionListener(
                new ListSelectionListener() {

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

        ArrayList<PlanEstudio> lista = control.obtenerPlanesEstudio();

        String[] columnas = {"Nombre del plan", "ID"};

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
