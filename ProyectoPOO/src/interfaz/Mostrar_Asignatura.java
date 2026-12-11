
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
import javax.swing.border.MatteBorder;
import javax.swing.border.LineBorder;

import logica.entidades.Asignatura;

public class Mostrar_Asignatura extends JDialog {

    private final JPanel contentPanel = new JPanel();
    private Asignatura asignatura;

    private JLabel lblValorNombre;
    private JLabel lblValorAnno;
    private JLabel lblValorSemestre;
    private JLabel lblValorHoras;

    public Mostrar_Asignatura(Asignatura objetoAsignatura) {

        this.asignatura = objetoAsignatura;

        setTitle("Datos de la asignatura");
        setBounds(100, 100, 826, 616);
        setLocationRelativeTo(null);
        setModal(true);

        getContentPane().setLayout(new BorderLayout());

        contentPanel.setBackground(new Color(230, 230, 250));
        contentPanel.setBorder(new MatteBorder(2, 2, 2, 2,
                (Color) SystemColor.controlShadow));

        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        JLabel lblTitulo = new JLabel("Información de la Asignatura");
        lblTitulo.setFont(new Font("Ravie", Font.PLAIN, 16));
        lblTitulo.setBounds(230, 16, 400, 20);
        contentPanel.add(lblTitulo);

        JPanel panel = new JPanel();
        panel.setBorder(new LineBorder(SystemColor.controlShadow));
        panel.setBackground(new Color(230, 230, 250));
        panel.setBounds(0, 55, 804, 390);
        contentPanel.add(panel);
        panel.setLayout(null);

        JLabel lblInformacion = new JLabel("Información de la Asignatura");
        lblInformacion.setFont(new Font("Sylfaen", Font.PLAIN, 19));
        lblInformacion.setBounds(15, 5, 300, 25);
        panel.add(lblInformacion);

        JLabel lblNombre = new JLabel("Nombre");
        lblNombre.setForeground(Color.GRAY);
        lblNombre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblNombre.setBounds(15, 48, 231, 20);
        panel.add(lblNombre);

        lblValorNombre = new JLabel("");
        lblValorNombre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorNombre.setBounds(15, 75, 400, 20);
        panel.add(lblValorNombre);

        JLabel lblAnno = new JLabel("Año académico");
        lblAnno.setForeground(Color.GRAY);
        lblAnno.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblAnno.setBounds(15, 138, 231, 20);
        panel.add(lblAnno);

        lblValorAnno = new JLabel("");
        lblValorAnno.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorAnno.setBounds(15, 165, 400, 20);
        panel.add(lblValorAnno);

        JLabel lblSemestre = new JLabel("Semestre");
        lblSemestre.setForeground(Color.GRAY);
        lblSemestre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblSemestre.setBounds(15, 222, 231, 20);
        panel.add(lblSemestre);

        lblValorSemestre = new JLabel("");
        lblValorSemestre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorSemestre.setBounds(15, 249, 400, 20);
        panel.add(lblValorSemestre);

        JLabel lblHoras = new JLabel("Horas de clase");
        lblHoras.setForeground(Color.GRAY);
        lblHoras.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblHoras.setBounds(15, 303, 231, 20);
        panel.add(lblHoras);

        lblValorHoras = new JLabel("");
        lblValorHoras.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorHoras.setBounds(15, 330, 400, 20);
        panel.add(lblValorHoras);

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

        lblValorNombre.setText(asignatura.getNombre());

        lblValorAnno.setText(asignatura.getAnno().toString());

        lblValorSemestre.setText(asignatura.getSemestre().toString());

        lblValorHoras.setText(String.valueOf(asignatura.getHorasClase()));
    }
}
