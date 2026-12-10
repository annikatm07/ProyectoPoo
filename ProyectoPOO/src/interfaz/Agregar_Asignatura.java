
package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.border.EmptyBorder;

import controladora.ControladoraGestion;
import logica.enumerados.AnnoAcademico;
import logica.enumerados.Semestre;

public class Agregar_Asignatura extends JDialog {

    private final JPanel contentPanel = new JPanel();
    private JTextField textNombre;
    private JTextField textHoras;
    private JTextField textId;
    private JComboBox comboAnno;
    private JComboBox comboSemestre;
    private ControladoraGestion control;

    public Agregar_Asignatura() {

        control = new ControladoraGestion();

        setBounds(100, 100, 826, 616);
        getContentPane().setLayout(new BorderLayout());

        contentPanel.setBackground(new Color(230, 230, 250));
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        JLabel lblTitulo = new JLabel("Agregar Asignatura");
        lblTitulo.setFont(new Font("Ravie", Font.PLAIN, 16));
        lblTitulo.setBounds(298, 27, 246, 25);
        contentPanel.add(lblTitulo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblNombre.setBounds(65, 102, 120, 25);
        contentPanel.add(lblNombre);

        textNombre = new JTextField();
        textNombre.setBounds(220, 102, 260, 27);
        contentPanel.add(textNombre);
        textNombre.setColumns(10);

        JLabel lblAnno = new JLabel("Año académico:");
        lblAnno.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblAnno.setBounds(65, 183, 140, 25);
        contentPanel.add(lblAnno);

        comboAnno = new JComboBox();
        comboAnno.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        comboAnno.setModel(new DefaultComboBoxModel(new String[] {
            "Seleccione un año",
            "Primero",
            "Segundo",
            "Tercero",
            "Cuarto",
            "Quinto",
            "Sexto"
        }));
        comboAnno.setBounds(220, 183, 260, 27);
        contentPanel.add(comboAnno);

        JLabel lblSemestre = new JLabel("Semestre:");
        lblSemestre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblSemestre.setBounds(65, 263, 120, 25);
        contentPanel.add(lblSemestre);

        comboSemestre = new JComboBox();
        comboSemestre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        comboSemestre.setModel(new DefaultComboBoxModel(new String[] {
            "Seleccione un semestre",
            "Primero",
            "Segundo"
        }));
        comboSemestre.setBounds(220, 263, 260, 27);
        contentPanel.add(comboSemestre);

        JLabel lblHoras = new JLabel("Horas de clase:");
        lblHoras.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblHoras.setBounds(65, 340, 140, 25);
        contentPanel.add(lblHoras);

        textHoras = new JTextField();
        textHoras.setBounds(220, 340, 260, 27);
        contentPanel.add(textHoras);
        textHoras.setColumns(10);

        JLabel lblId = new JLabel("ID:");
        lblId.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        lblId.setBounds(65, 418, 120, 25);
        contentPanel.add(lblId);

        textId = new JTextField();
        textId.setBounds(220, 418, 260, 27);
        contentPanel.add(textId);
        textId.setColumns(10);

        JButton btnGuardar = new JButton("Guardar");

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String añoTexto = (String) comboAnno.getSelectedItem();
                AnnoAcademico año = null;

                if (añoTexto.equals("Primero")) {
                    año = AnnoAcademico.PRIMERO;
                } else if (añoTexto.equals("Segundo")) {
                    año = AnnoAcademico.SEGUNDO;
                } else if (añoTexto.equals("Tercero")) {
                    año = AnnoAcademico.TERCERO;
                } else if (añoTexto.equals("Cuarto")) {
                    año = AnnoAcademico.CUARTO;
                } else if (añoTexto.equals("Quinto")) {
                    año = AnnoAcademico.QUINTO;
                } else if (añoTexto.equals("Sexto")) {
                    año = AnnoAcademico.SEXTO;
                }

                String semestreTexto =
                        (String) comboSemestre.getSelectedItem();

                Semestre semestre = null;

                if (semestreTexto.equals("Primero")) {
                    semestre = Semestre.PRIMER;
                } else if (semestreTexto.equals("Segundo")) {
                    semestre = Semestre.SEGUNDO;
                }

                String nombre = textNombre.getText().trim();
                String horasTexto = textHoras.getText().trim();
                String id = textId.getText().trim();

                if (control.validarEspacio(nombre) == false ||
                        control.validarEspacio(horasTexto) == false ||
                        control.validarEspacio(id) == false ||
                        comboAnno.getSelectedIndex() == 0 ||
                        comboSemestre.getSelectedIndex() == 0) {

                    JOptionPane.showMessageDialog(Agregar_Asignatura.this,
                            "Debe completar todos los campos");

                } else if (control.validarNumeros(horasTexto) == false) {

                    JOptionPane.showMessageDialog(Agregar_Asignatura.this,
                            "Las horas de clase deben ser un número entero");

                } else if (Integer.parseInt(horasTexto) <= 0) {

                    JOptionPane.showMessageDialog(Agregar_Asignatura.this,
                            "Las horas de clase deben ser mayores que cero");

                } else if (control.validarIdAsignatura(id) == false) {

                    JOptionPane.showMessageDialog(Agregar_Asignatura.this,
                            "Ya existe una asignatura con ese ID");

                } else {

                    int horas = Integer.parseInt(horasTexto);

                    control.crearAsignatura(nombre, año, semestre, horas, id);

                    JOptionPane.showMessageDialog(Agregar_Asignatura.this,
                            "Asignatura agregada correctamente");

                    dispose();
                }
            }
        });

        btnGuardar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
        btnGuardar.setBounds(674, 514, 115, 30);
        contentPanel.add(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        btnCancelar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
        btnCancelar.setBounds(508, 514, 115, 30);
        contentPanel.add(btnCancelar);
    }
}
