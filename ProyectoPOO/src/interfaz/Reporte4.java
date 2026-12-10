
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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JScrollPane;

import logica.entidades.PlanDocente;
import logica.entidades.Profesor;
import controladora.ControladoraReporte4;
import logica.UtilesDeValidaciones;

public class Reporte4 extends JDialog {

    private final JPanel contentPanel = new JPanel();
    private JTextField textField;
    private JScrollPane scrollPane;
    private JTable tablaPlanes;
    private ControladoraReporte4 reporte4;
    private UtilesDeValidaciones util;

    public Reporte4(ControladoraReporte4 objetoReporte) {

        this.reporte4 = objetoReporte;
        this.util = UtilesDeValidaciones.getInstancia();

        setBounds(100, 100, 825, 617);
        getContentPane().setLayout(new BorderLayout());

        contentPanel.setBackground(new Color(230, 230, 250));
        contentPanel.setBorder(new MatteBorder(2, 2, 2, 2,
                (Color) SystemColor.controlShadow));

        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        JLabel lblBsquedaDePlanes = new JLabel(
                "Búsqueda de Planes Docentes");
        lblBsquedaDePlanes.setFont(new Font("Ravie", Font.PLAIN, 16));
        lblBsquedaDePlanes.setBounds(257, 30, 335, 20);
        contentPanel.add(lblBsquedaDePlanes);

        JLabel lblNewLabel = new JLabel(
                "Introduzca el nombre del profesor cuyos Planes Docentes desea conocer :)");
        lblNewLabel.setFont(new Font("Sylfaen", Font.PLAIN, 18));
        lblNewLabel.setBounds(40, 98, 568, 20);
        contentPanel.add(lblNewLabel);

        textField = new JTextField();
        textField.setBounds(40, 134, 313, 26);
        contentPanel.add(textField);
        textField.setColumns(10);

        JButton btnBuscar = new JButton("Buscar");

        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {

                String nombre = textField.getText().trim();
                boolean valido = util.validarEspacio(nombre);

                if (valido == false) {

                    JOptionPane.showMessageDialog(Reporte4.this,
                            "Debe introducir el nombre de un profesor");

                } else {

                    valido = util.validarLetras(nombre);

                    if (valido == false) {

                        JOptionPane.showMessageDialog(Reporte4.this,
                                "Un nombre no puede contener números");

                    } else {

                        ArrayList<Profesor> profesores =
                                reporte4.buscarProfesores(nombre);

                        DefaultTableModel modelo =
                                (DefaultTableModel) tablaPlanes.getModel();

                        modelo.setRowCount(0);

                        if (profesores.isEmpty()) {

                            JOptionPane.showMessageDialog(Reporte4.this,
                                    "No existe ningún profesor con ese nombre");

                        } else {

                            int encontrados = 0;

                            for (int i = 0; i < profesores.size(); i++) {

                                Profesor profesor = profesores.get(i);

                                ArrayList<PlanDocente> planes =
                                        reporte4.reportePorProfesor(profesor);

                                for (int j = 0; j < planes.size(); j++) {

                                    PlanDocente plan = planes.get(j);

                                    modelo.addRow(new Object[] {
                                            profesor.getNombre(),
                                            profesor.getId(),
                                            plan.getSemestre(),
                                            plan.getAsignatura().getNombre(),
                                            plan.getGrupo().getNombre()
                                    });

                                    encontrados++;
                                }
                            }

                            if (encontrados == 0) {

                                JOptionPane.showMessageDialog(Reporte4.this,
                                        "Los profesores encontrados no tienen planes docentes");
                            }
                        }
                    }
                }
            }
        });

        btnBuscar.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        btnBuscar.setBounds(550, 134, 115, 29);
        contentPanel.add(btnBuscar);

        JButton btnAtrs = new JButton("Atrás");
        btnAtrs.setFont(new Font("Sylfaen", Font.PLAIN, 16));
        btnAtrs.setBounds(660, 516, 115, 29);

        btnAtrs.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                dispose();
            }
        });

        contentPanel.add(btnAtrs);

        // TABLA NO EDITABLE

        tablaPlanes = new JTable();

        tablaPlanes.setModel(new DefaultTableModel(
                new Object[][] {},
                new String[] {
                        "Profesor",
                        "ID",
                        "Semestre",
                        "Asignatura",
                        "Grupo"
                }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });

        scrollPane = new JScrollPane(tablaPlanes);
        scrollPane.setBounds(40, 200, 735, 280);
        contentPanel.add(scrollPane);
    }
}
