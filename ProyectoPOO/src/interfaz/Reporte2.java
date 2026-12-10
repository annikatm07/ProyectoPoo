
package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;

import controladora.ControladoraReporte2;
import logica.UtilesDeValidaciones;
import logica.entidades.Grupo;

public class Reporte2 extends JDialog {

    private final JPanel contentPanel = new JPanel();
    private JTextField textField;
    private ControladoraReporte2 reporte2;
    private UtilesDeValidaciones util;
    private JScrollPane scroll;

    public Reporte2(ControladoraReporte2 objetoReporte) {

        this.reporte2 = objetoReporte;
        this.util = UtilesDeValidaciones.getInstancia();

        setBounds(100, 100, 826, 610);
        getContentPane().setLayout(new BorderLayout());

        contentPanel.setBackground(new Color(230, 230, 250));
        contentPanel.setBorder(new MatteBorder(2, 2, 2, 2,
                (Color) SystemColor.controlShadow));

        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        JLabel lblNotasFinalesDel = new JLabel("Notas finales del grupo");
        lblNotasFinalesDel.setFont(new Font("Ravie", Font.PLAIN, 16));
        lblNotasFinalesDel.setBounds(275, 34, 254, 20);
        contentPanel.add(lblNotasFinalesDel);

        JLabel lblIntroduzcaElGrupo = new JLabel(
                "Introduzca el grupo del que desea conocer las notas finales de sus estudiantes :)");
        lblIntroduzcaElGrupo.setFont(new Font("Sylfaen", Font.PLAIN, 18));
        lblIntroduzcaElGrupo.setBounds(26, 83, 594, 20);
        contentPanel.add(lblIntroduzcaElGrupo);

        textField = new JTextField();
        textField.setBounds(26, 119, 259, 26);
        contentPanel.add(textField);
        textField.setColumns(10);

        JLabel lblNewLabel = new JLabel(
                "NOTA: El formato de los nombres de grupo es A1");
        lblNewLabel.setFont(new Font("Sylfaen", Font.PLAIN, 13));
        lblNewLabel.setBounds(26, 161, 376, 20);
        contentPanel.add(lblNewLabel);

        JButton btnNewButton = new JButton("Buscar");

        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {

                String nombre = textField.getText().trim();

                boolean valido = util.validarEspacio(nombre);

                if (valido == false) {

                    JOptionPane.showMessageDialog(Reporte2.this,
                            "Debe introducir un grupo");

                } else {

                    Grupo grupo = reporte2.BuscarGrupo(nombre);

                    if (grupo == null) {

                        JOptionPane.showMessageDialog(Reporte2.this,
                                "El grupo no existe");

                    } else {

                        Object[][] tabla = reporte2.generarReporte(nombre);

                        String[] columnas = {
                                "Estudiante",
                                "Asignatura",
                                "Nota 1",
                                "Nota 2",
                                "Nota final",
                                "Estado de la Asignatura"
                        };

                        if (scroll != null) {
                            contentPanel.remove(scroll);
                        }

                        DefaultTableModel modelo = new DefaultTableModel(
                                tabla, columnas) {

                            @Override
                            public boolean isCellEditable(int row, int column) {
                                return false;
                            }
                        };

                        JTable tablaMostrar = new JTable(modelo);

                        scroll = new JScrollPane(tablaMostrar);
                        scroll.setBounds(30, 200, 750, 280);

                        contentPanel.add(scroll);

                        contentPanel.revalidate();
                        contentPanel.repaint();
                    }
                }
            }
        });

        btnNewButton.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        btnNewButton.setBounds(540, 120, 115, 29);
        contentPanel.add(btnNewButton);

        JButton button = new JButton("Atrás");

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                dispose();
            }
        });

        button.setFont(new Font("Sylfaen", Font.PLAIN, 16));
        button.setBounds(674, 509, 115, 29);
        contentPanel.add(button);
    }
}
