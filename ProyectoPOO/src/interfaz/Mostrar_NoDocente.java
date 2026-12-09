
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

import logica.entidades.NoDocente;

public class Mostrar_NoDocente extends JDialog {

    private final JPanel contentPanel = new JPanel();
    private NoDocente noDocente;

    private JLabel lblValorNombre;
    private JLabel lblValorDireccion;
    private JLabel lblValorCI;
    private JLabel lblValorArea;
    private JLabel lblValorSalario;

    public Mostrar_NoDocente(NoDocente objetoNoDocente) {

        this.noDocente = objetoNoDocente;

        setTitle("Datos del personal no docente");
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

        JLabel lblInformacionPersonal = new JLabel("Información Personal");
        lblInformacionPersonal.setFont(new Font("Sylfaen", Font.PLAIN, 19));
        lblInformacionPersonal.setBounds(15, 2, 231, 20);
        panel.add(lblInformacionPersonal);

        JLabel lblNombreCompleto = new JLabel("Nombre completo");
        lblNombreCompleto.setForeground(Color.GRAY);
        lblNombreCompleto.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblNombreCompleto.setBounds(15, 38, 231, 20);
        panel.add(lblNombreCompleto);

        lblValorNombre = new JLabel("");
        lblValorNombre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorNombre.setBounds(15, 65, 400, 20);
        panel.add(lblValorNombre);

        JLabel lblDireccion = new JLabel("Dirección");
        lblDireccion.setForeground(Color.GRAY);
        lblDireccion.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblDireccion.setBounds(15, 91, 231, 20);
        panel.add(lblDireccion);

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

        JLabel lblTitulo = new JLabel("Información del Personal No Docente");
        lblTitulo.setFont(new Font("Ravie", Font.PLAIN, 16));
        lblTitulo.setBounds(190, 16, 450, 20);
        contentPanel.add(lblTitulo);

        JPanel panel_1 = new JPanel();
        panel_1.setLayout(null);
        panel_1.setBorder(new LineBorder(SystemColor.controlShadow));
        panel_1.setBackground(new Color(230, 230, 250));
        panel_1.setBounds(0, 194, 804, 161);
        contentPanel.add(panel_1);

        JLabel lblInformacionLaboral = new JLabel("Información Laboral");
        lblInformacionLaboral.setFont(new Font("Sylfaen", Font.PLAIN, 19));
        lblInformacionLaboral.setBounds(15, 5, 231, 20);
        panel_1.add(lblInformacionLaboral);

        JLabel lblAreaLaboral = new JLabel("Área laboral");
        lblAreaLaboral.setForeground(Color.GRAY);
        lblAreaLaboral.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblAreaLaboral.setBounds(15, 41, 231, 20);
        panel_1.add(lblAreaLaboral);

        lblValorArea = new JLabel("");
        lblValorArea.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorArea.setBounds(15, 68, 400, 20);
        panel_1.add(lblValorArea);

        JLabel lblSalario = new JLabel("Salario");
        lblSalario.setForeground(Color.GRAY);
        lblSalario.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblSalario.setBounds(15, 104, 231, 20);
        panel_1.add(lblSalario);

        lblValorSalario = new JLabel("");
        lblValorSalario.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblValorSalario.setBounds(15, 131, 400, 20);
        panel_1.add(lblValorSalario);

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

        lblValorNombre.setText(noDocente.getNombre());
        lblValorDireccion.setText(noDocente.getDireccion());
        lblValorCI.setText(noDocente.getCi());

        lblValorArea.setText(String.valueOf(noDocente.getAreaLaboral()));
        lblValorSalario.setText(String.valueOf(noDocente.getSalario()));
    }
}
