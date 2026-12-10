
package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

import controladora.ControladoraGestion;
import logica.entidades.Asignatura;
import logica.enumerados.AnnoAcademico;
import logica.enumerados.Semestre;

public class Modificar_Asignatura extends JDialog {

    private final JPanel contentPanel = new JPanel();

    private JTextField textNombre;
    private JTextField textHoras;

    private JComboBox comboAnno;
    private JComboBox comboSemestre;

    private ControladoraGestion control;
    private Asignatura asignatura;

    public Modificar_Asignatura(Asignatura objetoAsignatura) {

        this.asignatura = objetoAsignatura;
        this.control = new ControladoraGestion();

        setBounds(100, 100, 826, 616);
        setLocationRelativeTo(null);
        setModal(true);

        getContentPane().setLayout(new BorderLayout());

        contentPanel.setBackground(new Color(230, 230, 250));
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        JLabel lblTitulo = new JLabel("Modificar Asignatura");
        lblTitulo.setFont(new Font("Ravie", Font.PLAIN, 16));
        lblTitulo.setBounds(275, 16, 300, 20);
        contentPanel.add(lblTitulo);

        // NOMBRE

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(44, 86, 100, 20);
        lblNombre.setFont(new Font("Sylfaen", Font.PLAIN, 18));
        contentPanel.add(lblNombre);

        textNombre = new JTextField();
        textNombre.setBounds(44, 124, 274, 26);
        textNombre.setColumns(10);
        contentPanel.add(textNombre);

        // HORAS DE CLASE

        JLabel lblHoras = new JLabel("Horas de clase:");
        lblHoras.setBounds(44, 212, 150, 20);
        lblHoras.setFont(new Font("Sylfaen", Font.PLAIN, 18));
        contentPanel.add(lblHoras);

        textHoras = new JTextField();
        textHoras.setBounds(44, 248, 274, 26);
        textHoras.setColumns(10);
        contentPanel.add(textHoras);

        // AÑO ACADÉMICO

        JLabel lblAnno = new JLabel("Año académico:");
        lblAnno.setBounds(483, 86, 180, 20);
        lblAnno.setFont(new Font("Sylfaen", Font.PLAIN, 18));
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
        comboAnno.setBounds(483, 124, 274, 26);
        contentPanel.add(comboAnno);

        // SEMESTRE

        JLabel lblSemestre = new JLabel("Semestre:");
        lblSemestre.setBounds(483, 212, 150, 20);
        lblSemestre.setFont(new Font("Sylfaen", Font.PLAIN, 18));
        contentPanel.add(lblSemestre);

        comboSemestre = new JComboBox();
        comboSemestre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        comboSemestre.setModel(new DefaultComboBoxModel(new String[] {
                "Seleccione un semestre",
                "Primero",
                "Segundo"
        }));
        comboSemestre.setBounds(483, 248, 274, 26);
        contentPanel.add(comboSemestre);

        // BOTÓN GUARDAR

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
        btnGuardar.setBounds(675, 474, 115, 29);

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {

                String nombre = textNombre.getText().trim();
                String horasTexto = textHoras.getText().trim();

                // CONVERTIR AÑO ACADÉMICO

                String añoTexto = (String) comboAnno.getSelectedItem();

                AnnoAcademico año = null;

                if (añoTexto.equals("Primero")) {
                    año = AnnoAcademico.PRIMERO;
                }
                else if (añoTexto.equals("Segundo")) {
                    año = AnnoAcademico.SEGUNDO;
                }
                else if (añoTexto.equals("Tercero")) {
                    año = AnnoAcademico.TERCERO;
                }
                else if (añoTexto.equals("Cuarto")) {
                    año = AnnoAcademico.CUARTO;
                }
                else if (añoTexto.equals("Quinto")) {
                    año = AnnoAcademico.QUINTO;
                }
                else if (añoTexto.equals("Sexto")) {
                    año = AnnoAcademico.SEXTO;
                }

                // CONVERTIR SEMESTRE

                String semestreTexto = (String) comboSemestre.getSelectedItem();

                Semestre semestre = null;

                if (semestreTexto.equals("Primero")) {
                    semestre = Semestre.PRIMER;
                }
                else if (semestreTexto.equals("Segundo")) {
                    semestre = Semestre.SEGUNDO;
                }

                // VALIDACIONES

                if (control.validarEspacio(nombre) == false ||
                        control.validarEspacio(horasTexto) == false ||
                        comboAnno.getSelectedIndex() == 0 ||
                        comboSemestre.getSelectedIndex() == 0) {

                    JOptionPane.showMessageDialog(null,
                            "Debe completar todos los campos para modificar la asignatura.");

                }
                else if (control.validarNumeros(horasTexto) == false) {

                    JOptionPane.showMessageDialog(null,
                            "Las horas de clase deben ser un número entero.");

                }
                else if (Integer.parseInt(horasTexto) <= 0) {

                    JOptionPane.showMessageDialog(null,
                            "Las horas de clase deben ser mayores que cero.");

                }
                else {

                    int horas = Integer.parseInt(horasTexto);

                    boolean huboCambios = false;

                    if (!nombre.equals(asignatura.getNombre())
                            || año != asignatura.getAnno()
                            || semestre != asignatura.getSemestre()
                            || horas != asignatura.getHorasClase()) {

                        huboCambios = true;
                    }

                    if (huboCambios == false) {

                        JOptionPane.showMessageDialog(null,
                                "No se realizó ningún cambio.");

                    }
                    else {

                        control.modificarAsignatura(nombre, año, semestre,
                                horas, asignatura.getId());

                        JOptionPane.showMessageDialog(null,
                                "Asignatura modificada correctamente.");

                        dispose();
                    }
                }
            }
        });

        contentPanel.add(btnGuardar);

        // BOTÓN CANCELAR

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
        btnCancelar.setBounds(529, 474, 115, 29);

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        contentPanel.add(btnCancelar);

        cargarDatos();
    }

    // CARGAR DATOS DE LA ASIGNATURA

    private void cargarDatos() {

        textNombre.setText(asignatura.getNombre());
        textHoras.setText(String.valueOf(asignatura.getHorasClase()));

        if (asignatura.getAnno() == AnnoAcademico.PRIMERO) {
            comboAnno.setSelectedItem("Primero");
        }
        else if (asignatura.getAnno() == AnnoAcademico.SEGUNDO) {
            comboAnno.setSelectedItem("Segundo");
        }
        else if (asignatura.getAnno() == AnnoAcademico.TERCERO) {
            comboAnno.setSelectedItem("Tercero");
        }
        else if (asignatura.getAnno() == AnnoAcademico.CUARTO) {
            comboAnno.setSelectedItem("Cuarto");
        }
        else if (asignatura.getAnno() == AnnoAcademico.QUINTO) {
            comboAnno.setSelectedItem("Quinto");
        }
        else if (asignatura.getAnno() == AnnoAcademico.SEXTO) {
            comboAnno.setSelectedItem("Sexto");
        }

        if (asignatura.getSemestre() == Semestre.PRIMER) {
            comboSemestre.setSelectedItem("Primero");
        }
        else if (asignatura.getSemestre() == Semestre.SEGUNDO) {
            comboSemestre.setSelectedItem("Segundo");
        }
    }
}
