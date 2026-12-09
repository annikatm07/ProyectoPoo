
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

import logica.entidades.Profesor;

public class Mostrar_Profesor extends JDialog {

    private final JPanel contentPanel = new JPanel();
    private Profesor profesor;
    private JLabel lblValorNombre;
    private JLabel lblValorDireccion;
    private JLabel lblValorCI;
    private JLabel lblValorCentro;
    private JLabel lblValorSalario;
    private JLabel lblValorOrganismo;
    private JLabel lblValorCategoriaDocente;
    private JLabel lblValorCargo;
    private JLabel lblValorCategoriaCientifica;


    public Mostrar_Profesor(Profesor objetoProfesor) {

        this.profesor = objetoProfesor;

        setTitle("Datos del profesor");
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
        panel.setBounds(0, 50, 804, 148);
        contentPanel.add(panel);
        panel.setLayout(null);

        JLabel lblInformacinPersonal = new JLabel("Información Personal");
        lblInformacinPersonal.setFont(new Font("Sylfaen", Font.PLAIN, 19));
        lblInformacinPersonal.setBounds(15, 2, 231, 20);
        panel.add(lblInformacinPersonal);

        JLabel lblNombreCompleto = new JLabel("Nombre completo");
        lblNombreCompleto.setForeground(Color.GRAY);
        lblNombreCompleto.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblNombreCompleto.setBounds(15, 38, 231, 20);
        panel.add(lblNombreCompleto);

        lblValorNombre = new JLabel("");
        lblValorNombre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorNombre.setBounds(15, 65, 400, 20);
        panel.add(lblValorNombre);

        JLabel lblDireccin = new JLabel("Dirección");
        lblDireccin.setForeground(Color.GRAY);
        lblDireccin.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblDireccin.setBounds(15, 91, 231, 20);
        panel.add(lblDireccin);

        lblValorDireccion = new JLabel("");
        lblValorDireccion.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorDireccion.setBounds(15, 118, 400, 20);
        panel.add(lblValorDireccion);

        JLabel lblCarnetDeIdentidad = new JLabel("Carnet de Identidad");
        lblCarnetDeIdentidad.setForeground(Color.GRAY);
        lblCarnetDeIdentidad.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblCarnetDeIdentidad.setBounds(527, 38, 231, 20);
        panel.add(lblCarnetDeIdentidad);

        lblValorCI = new JLabel("");
        lblValorCI.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorCI.setBounds(527, 65, 231, 20);
        panel.add(lblValorCI);

        JLabel lblInformacinDelProfesor = new JLabel("Información del Profesor");
        lblInformacinDelProfesor.setFont(new Font("Ravie", Font.PLAIN, 16));
        lblInformacinDelProfesor.setBounds(284, 16, 276, 20);
        contentPanel.add(lblInformacinDelProfesor);

        JPanel panel_1 = new JPanel();
        panel_1.setLayout(null);
        panel_1.setBorder(new LineBorder(SystemColor.controlShadow));
        panel_1.setBackground(new Color(230, 230, 250));
        panel_1.setBounds(0, 194, 804, 161);
        contentPanel.add(panel_1);

        JLabel lblInformacinLaboral = new JLabel("Información Laboral");
        lblInformacinLaboral.setFont(new Font("Sylfaen", Font.PLAIN, 19));
        lblInformacinLaboral.setBounds(15, 5, 231, 20);
        panel_1.add(lblInformacinLaboral);

        JLabel lblCentroLaboral = new JLabel("Centro laboral");
        lblCentroLaboral.setForeground(Color.GRAY);
        lblCentroLaboral.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblCentroLaboral.setBounds(15, 41, 231, 20);
        panel_1.add(lblCentroLaboral);

        lblValorCentro = new JLabel("");
        lblValorCentro.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorCentro.setBounds(15, 68, 400, 20);
        panel_1.add(lblValorCentro);

        JLabel lblSalario = new JLabel("Salario");
        lblSalario.setForeground(Color.GRAY);
        lblSalario.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblSalario.setBounds(15, 104, 231, 20);
        panel_1.add(lblSalario);

        lblValorSalario = new JLabel("");
        lblValorSalario.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorSalario.setBounds(15, 131, 400, 20);
        panel_1.add(lblValorSalario);

        JLabel lblOrganismo = new JLabel("Organismo");
        lblOrganismo.setForeground(Color.GRAY);
        lblOrganismo.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblOrganismo.setBounds(527, 52, 231, 20);
        panel_1.add(lblOrganismo);

        lblValorOrganismo = new JLabel("");
        lblValorOrganismo.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorOrganismo.setBounds(527, 79, 231, 20);
        panel_1.add(lblValorOrganismo);

        JPanel panel_2 = new JPanel();
        panel_2.setLayout(null);
        panel_2.setBorder(new LineBorder(SystemColor.controlShadow));
        panel_2.setBackground(new Color(230, 230, 250));
        panel_2.setBounds(0, 351, 804, 155);
        contentPanel.add(panel_2);

        JLabel lblInformacinAcadmicaY = new JLabel(
                "Información académica y administrativa");
        lblInformacinAcadmicaY.setFont(new Font("Sylfaen", Font.PLAIN, 19));
        lblInformacinAcadmicaY.setBounds(15, 5, 400, 20);
        panel_2.add(lblInformacinAcadmicaY);

        JLabel lblCategoriaDocente = new JLabel("Categoría docente");
        lblCategoriaDocente.setForeground(Color.GRAY);
        lblCategoriaDocente.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblCategoriaDocente.setBounds(15, 41, 231, 20);
        panel_2.add(lblCategoriaDocente);

        lblValorCategoriaDocente = new JLabel("");
        lblValorCategoriaDocente.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorCategoriaDocente.setBounds(15, 68, 400, 20);
        panel_2.add(lblValorCategoriaDocente);

        JLabel lblCargoConsejo = new JLabel("Cargo del consejo");
        lblCargoConsejo.setForeground(Color.GRAY);
        lblCargoConsejo.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblCargoConsejo.setBounds(15, 104, 231, 20);
        panel_2.add(lblCargoConsejo);

        lblValorCargo = new JLabel("");
        lblValorCargo.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorCargo.setBounds(15, 131, 400, 20);
        panel_2.add(lblValorCargo);

        JLabel lblCategoriaCientifica = new JLabel("Categoría científica");
        lblCategoriaCientifica.setForeground(Color.GRAY);
        lblCategoriaCientifica.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblCategoriaCientifica.setBounds(527, 41, 231, 20);
        panel_2.add(lblCategoriaCientifica);

        lblValorCategoriaCientifica = new JLabel("");
        lblValorCategoriaCientifica.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorCategoriaCientifica.setBounds(527, 68, 231, 20);
        panel_2.add(lblValorCategoriaCientifica);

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


        lblValorNombre.setText(profesor.getNombre());
        lblValorDireccion.setText(profesor.getDireccion());
        lblValorCI.setText(profesor.getCi());


        lblValorCentro.setText(profesor.getCentroLaboral());
        lblValorSalario.setText(String.valueOf(profesor.getSalario()));
        lblValorOrganismo.setText(profesor.getOrganismoCentro());


        lblValorCategoriaDocente.setText(
                String.valueOf(profesor.getCategoriaDocente()));

        lblValorCargo.setText(
                String.valueOf(profesor.getCargoConsejo()));

        lblValorCategoriaCientifica.setText(
                String.valueOf(profesor.getCategoriaCientifica()));

    }

}
