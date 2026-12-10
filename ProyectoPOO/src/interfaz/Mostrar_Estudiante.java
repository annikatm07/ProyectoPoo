package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import controladora.ControladoraGestion;
import logica.entidades.Estudiante;

import javax.swing.border.MatteBorder;

public class Mostrar_Estudiante extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private Estudiante estudiante;
    private JLabel lblValorNombre;
    private JLabel lblValorDireccion;
    private JLabel lblValorCI;
    private JLabel lblValorCentro;
    private JLabel lblValorOrganismo;
    private JLabel lblValorAnnoAcademico;

	public Mostrar_Estudiante(Estudiante objetoEstudiante) {
        this.estudiante = objetoEstudiante;
        setTitle("Datos del estudiante:");
        setBounds(100, 100, 826, 616);
        setLocationRelativeTo(null);
        setModal(true);

        getContentPane().setLayout(new BorderLayout());

        contentPanel.setBackground(new Color(230, 230, 250));
        contentPanel.setBorder(new MatteBorder(2, 2, 2, 2,
                (Color) SystemColor.controlShadow));

        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);


        JPanel panel = new JPanel();
        panel.setBorder(new LineBorder(SystemColor.controlShadow));
        panel.setBackground(new Color(230, 230, 250));
        panel.setBounds(0, 50, 804, 224);
        contentPanel.add(panel);
        panel.setLayout(null);

        JLabel lblInformacinPersonal = new JLabel("Información Personal");
        lblInformacinPersonal.setFont(new Font("Sylfaen", Font.PLAIN, 19));
        lblInformacinPersonal.setBounds(15, 13, 231, 20);
        panel.add(lblInformacinPersonal);

        JLabel lblNombreCompleto = new JLabel("Nombre completo");
        lblNombreCompleto.setForeground(Color.GRAY);
        lblNombreCompleto.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblNombreCompleto.setBounds(15, 50, 231, 20);
        panel.add(lblNombreCompleto);

        lblValorNombre = new JLabel("");
        lblValorNombre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorNombre.setBounds(15, 83, 400, 20);
        panel.add(lblValorNombre);

        JLabel lblDireccin = new JLabel("Dirección");
        lblDireccin.setForeground(Color.GRAY);
        lblDireccin.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblDireccin.setBounds(15, 151, 231, 20);
        panel.add(lblDireccin);

        lblValorDireccion = new JLabel("");
        lblValorDireccion.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorDireccion.setBounds(15, 184, 400, 20);
        panel.add(lblValorDireccion);

        JLabel lblCarnetDeIdentidad = new JLabel("Carnet de Identidad");
        lblCarnetDeIdentidad.setForeground(Color.GRAY);
        lblCarnetDeIdentidad.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblCarnetDeIdentidad.setBounds(495, 50, 231, 20);
        panel.add(lblCarnetDeIdentidad);

        lblValorCI = new JLabel("");
        lblValorCI.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorCI.setBounds(505, 83, 231, 20);
        panel.add(lblValorCI);

        JLabel lblInformacinDelEstudiante = new JLabel("Información del Estudiante");
        lblInformacinDelEstudiante.setFont(new Font("Ravie", Font.PLAIN, 16));
        lblInformacinDelEstudiante.setBounds(215, 16, 345, 20);
        contentPanel.add(lblInformacinDelEstudiante);

        JPanel panel_1 = new JPanel();
        panel_1.setLayout(null);
        panel_1.setBorder(new LineBorder(SystemColor.controlShadow));
        panel_1.setBackground(new Color(230, 230, 250));
        panel_1.setBounds(0, 274, 804, 246);
        contentPanel.add(panel_1);

        JLabel lblCentroLaboral = new JLabel("Centro laboral");
        lblCentroLaboral.setForeground(Color.GRAY);
        lblCentroLaboral.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblCentroLaboral.setBounds(15, 149, 231, 20);
        panel_1.add(lblCentroLaboral);
        
        lblValorCentro = new JLabel("");
        lblValorCentro.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorCentro.setBounds(15, 182, 400, 20);
        panel_1.add(lblValorCentro);
        
        JLabel lblAnnoAcademico = new JLabel("Año Academico");
        lblAnnoAcademico.setForeground(Color.GRAY);
        lblAnnoAcademico.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblAnnoAcademico.setBounds(12, 45, 231, 20);
        panel_1.add(lblAnnoAcademico);
        
        lblValorAnnoAcademico = new JLabel("");
        lblValorAnnoAcademico.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorAnnoAcademico.setBounds(15, 79, 271, 20);
        panel_1.add(lblValorAnnoAcademico);
        

        JLabel lblOrganismo = new JLabel("Organismo");
        lblOrganismo.setForeground(Color.GRAY);
        lblOrganismo.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblOrganismo.setBounds(483, 45, 231, 20);
        panel_1.add(lblOrganismo);

        lblValorOrganismo = new JLabel("");
        lblValorOrganismo.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorOrganismo.setBounds(483, 79, 231, 20);
        panel_1.add(lblValorOrganismo);
        
                JLabel lblInformacinAcadmicaY = new JLabel("Información académica:");
                lblInformacinAcadmicaY.setBounds(15, 13, 400, 20);
                panel_1.add(lblInformacinAcadmicaY);
                lblInformacinAcadmicaY.setFont(new Font("Sylfaen", Font.PLAIN, 19));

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
        lblValorNombre.setText(estudiante.getNombre());
        lblValorDireccion.setText(estudiante.getDireccion());
        lblValorCI.setText(estudiante.getCi());
        lblValorCentro.setText(estudiante.getCentroLaboral());
        lblValorOrganismo.setText(estudiante.getOrganismoCentro());
        lblValorAnnoAcademico.setText(String.valueOf(estudiante.getAnno()));
	}
}
