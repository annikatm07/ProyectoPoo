
package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.border.MatteBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;

import logica.entidades.PlanEstudio;

public class Mostrar_PlanEstudio extends JDialog {

    private final JPanel contentPanel = new JPanel();
    private PlanEstudio plan;

    private JLabel lblValorNombre;
    private JLabel lblValorID;
    private JTable table;

    public Mostrar_PlanEstudio(PlanEstudio objetoPlan) {

        this.plan = objetoPlan;

        setTitle("Datos del plan de estudio");
        setBounds(100, 100, 826, 616);
        setLocationRelativeTo(null);
        setModal(true);

        getContentPane().setLayout(new BorderLayout());

        contentPanel.setBackground(new Color(230, 230, 250));
        contentPanel.setBorder(new MatteBorder(2, 2, 2, 2,
                (Color) SystemColor.controlShadow));

        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        JLabel lblTitulo = new JLabel("Información del Plan de Estudio");
        lblTitulo.setFont(new Font("Ravie", Font.PLAIN, 16));
        lblTitulo.setBounds(190, 16, 450, 20);
        contentPanel.add(lblTitulo);


        JPanel panel = new JPanel();
        panel.setBorder(new LineBorder(SystemColor.controlShadow));
        panel.setBackground(new Color(230, 230, 250));
        panel.setBounds(0, 55, 804, 115);
        contentPanel.add(panel);
        panel.setLayout(null);

        JLabel lblInformacion = new JLabel("Información del Plan");
        lblInformacion.setFont(new Font("Sylfaen", Font.PLAIN, 19));
        lblInformacion.setBounds(15, 5, 231, 20);
        panel.add(lblInformacion);

        JLabel lblNombre = new JLabel("Nombre del plan");
        lblNombre.setForeground(Color.GRAY);
        lblNombre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblNombre.setBounds(15, 42, 231, 20);
        panel.add(lblNombre);

        lblValorNombre = new JLabel("");
        lblValorNombre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorNombre.setBounds(15, 69, 400, 20);
        panel.add(lblValorNombre);


        JLabel lblAsignaturas = new JLabel("Asignaturas del plan");
        lblAsignaturas.setFont(new Font("Sylfaen", Font.PLAIN, 19));
        lblAsignaturas.setBounds(15, 190, 250, 25);
        contentPanel.add(lblAsignaturas);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(15, 230, 774, 230);
        contentPanel.add(scrollPane);

        table = new JTable();

        String[] columnas = {
            "Nombre",
            "Año",
            "Semestre",
            "Horas"
        };

        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        table.setModel(modelo);
        scrollPane.setViewportView(table);

        // BOTÓN ATRÁS

        JButton button = new JButton("Atrás");
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                dispose();
            }
        });

        button.setFont(new Font("Sylfaen", Font.PLAIN, 16));
        button.setBounds(674, 522, 115, 29);
        contentPanel.add(button);

        cargarDatos();
    }

    private void cargarDatos() {

        lblValorNombre.setText(plan.getNombre());

        DefaultTableModel modelo =
                (DefaultTableModel) table.getModel();

        modelo.setRowCount(0);

        for (int i = 0; i < plan.getAsignaturas().size(); i++) {

            Object[] fila = {
                plan.getAsignaturas().get(i).getNombre(),
                plan.getAsignaturas().get(i).getAnno(),
                plan.getAsignaturas().get(i).getSemestre(),
                plan.getAsignaturas().get(i).getHorasClase()
            };

            modelo.addRow(fila);
        }
    }
}
