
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

import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

import controladora.ControladoraGestion;
import logica.entidades.NoDocente;
import logica.enumerados.AreaLaboral;

public class Modificar_NoDocente extends JDialog {

    private final JPanel contentPanel = new JPanel();
    private JTextField textField;
    private JTextField textField_1;
    private JTextField textField_2;
    private JTextField textField_5;
    private JComboBox comboBox;
    private ControladoraGestion control;
    private NoDocente noDocente;

    public Modificar_NoDocente(NoDocente objetoNoDocente) {

        this.noDocente = objetoNoDocente;
        this.control = new ControladoraGestion();

        comboBox = new JComboBox();

        setBounds(100, 100, 826, 616);
        getContentPane().setLayout(new BorderLayout());

        contentPanel.setBackground(new Color(230, 230, 250));
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        JLabel label = new JLabel("Nombre:");
        label.setBounds(44, 93, 69, 20);
        label.setFont(new Font("Sylfaen", Font.PLAIN, 18));
        contentPanel.add(label);

        textField = new JTextField();
        textField.setBounds(44, 131, 274, 26);
        textField.setColumns(10);
        contentPanel.add(textField);

        JLabel label_1 = new JLabel("Carnet de Identidad:");
        label_1.setBounds(44, 211, 152, 20);
        label_1.setFont(new Font("Sylfaen", Font.PLAIN, 18));
        contentPanel.add(label_1);

        textField_1 = new JTextField();
        textField_1.setBounds(44, 247, 274, 26);
        textField_1.setColumns(10);
        contentPanel.add(textField_1);

        JLabel label_2 = new JLabel("Dirección:");
        label_2.setBounds(44, 329, 80, 20);
        label_2.setFont(new Font("Sylfaen", Font.PLAIN, 18));
        contentPanel.add(label_2);

        textField_2 = new JTextField();
        textField_2.setBounds(44, 365, 274, 26);
        textField_2.setColumns(10);
        contentPanel.add(textField_2);

        JLabel lblSalario = new JLabel("Salario:");
        lblSalario.setBounds(482, 211, 125, 20);
        lblSalario.setFont(new Font("Sylfaen", Font.PLAIN, 18));
        contentPanel.add(lblSalario);

        textField_5 = new JTextField();
        textField_5.setBounds(482, 247, 274, 26);
        textField_5.setColumns(10);
        contentPanel.add(textField_5);

        ((AbstractDocument) textField_5.getDocument()).setDocumentFilter(new DocumentFilter() {

            @Override
            public void insertString(FilterBypass fb, int offset, String string,
                    AttributeSet attr) throws BadLocationException {

                replace(fb, offset, 0, string, attr);
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length,
                    String text, AttributeSet attrs) throws BadLocationException {

                String actual = fb.getDocument().getText(0,
                        fb.getDocument().getLength());

                String nuevo = actual.substring(0, offset) + text
                        + actual.substring(offset + length);

                if (nuevo.matches("[0-9]*([.][0-9]*)?")) {
                    fb.replace(offset, length, text, attrs);
                }
            }
        });

        JLabel lblAreaLaboral = new JLabel("Área Laboral:");
        lblAreaLaboral.setBounds(482, 93, 152, 20);
        lblAreaLaboral.setFont(new Font("Sylfaen", Font.PLAIN, 18));
        contentPanel.add(lblAreaLaboral);

        comboBox = new JComboBox();
        comboBox.setFont(new Font("Sylfaen", Font.PLAIN, 17));
        comboBox.setModel(new DefaultComboBoxModel(new String[] {
                "Seleccione un área",
                "Secretaría Docente",
                "Biblioteca",
                "Laboratorio",
        }));
        comboBox.setBounds(482, 129, 274, 26);
        contentPanel.add(comboBox);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setFont(new Font("Sylfaen", Font.PLAIN, 16));
        btnGuardar.setBounds(675, 474, 115, 29);

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {

                String categoria = (String) comboBox.getSelectedItem();
                AreaLaboral areaLaboral = null;

                if (categoria.equals("Secretaría Docente")) {
                    areaLaboral = AreaLaboral.SECRETARIA_DOCENTE;
                }
                else if (categoria.equals("Biblioteca")) {
                    areaLaboral = AreaLaboral.BIBLIOTECA;
                }
                else if (categoria.equals("Laboratorio")) {
                    areaLaboral = AreaLaboral.LABORATORIO;
                }

                String nombre = textField.getText().trim();
                String ci = textField_1.getText().trim();
                String direccion = textField_2.getText().trim();
                String salarioTexto = textField_5.getText().trim();

                if (control.validarEspacio(nombre) == false ||
                        control.validarEspacio(ci) == false ||
                        control.validarEspacio(direccion) == false ||
                        control.validarEspacio(salarioTexto) == false ||
                        comboBox.getSelectedIndex() == 0) {

                    JOptionPane.showMessageDialog(null,
                            "Debe completar todos los campos para modificar el miembro del personal.");
                }else if (control.validarCarnet(ci) == false) {

				    JOptionPane.showMessageDialog(null,
				            "El carnet de identidad debe tener 11 dígitos, solo válidos del 0-9.");

                } else if (control.validarLetras(nombre) == false) {

                    JOptionPane.showMessageDialog(null,
                            "El nombre solo debe contener letras.");
                }else {

                    try {

                        float salario = Float.parseFloat(salarioTexto);

                        if (salario <= 0) {

                            JOptionPane.showMessageDialog(null,
                                    "El salario debe ser mayor que cero.");

                        }
                        else if (salario > 100000) {

                            JOptionPane.showMessageDialog(null,
                                    "El salario máximo es de 100000.");

                        }
                        else {

                            boolean huboCambios = false;

                            if (!nombre.equals(noDocente.getNombre())
                                    || !ci.equals(noDocente.getCi())
                                    || !direccion.equals(noDocente.getDireccion())
                                    || areaLaboral != noDocente.getAreaLaboral()
                                    || Float.compare(salario, noDocente.getSalario()) != 0) {

                                huboCambios = true;
                            }

                            if (!huboCambios) {

                                JOptionPane.showMessageDialog(null,
                                        "No se realizó ningún cambio.");

                            }
                            else {

                                control.modificarNoDocente(nombre, ci,
                                        direccion, areaLaboral, salario,noDocente.getId());

                                JOptionPane.showMessageDialog(null,
                                        "Miembro del personal no docente modificado correctamente.");

                                dispose();
                            }
                        }

                    } catch (NumberFormatException e) {

                        JOptionPane.showMessageDialog(null,
                                "Introduzca un salario válido.");
                    }
                }
            }
        });

        contentPanel.add(btnGuardar);

        JButton button_1 = new JButton("Cancelar");
        button_1.setFont(new Font("Sylfaen", Font.PLAIN, 16));
        button_1.setBounds(529, 474, 115, 29);

        button_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        contentPanel.add(button_1);

        JLabel lblModificarNoDocente = new JLabel("Modificar Personal No Docente");
        lblModificarNoDocente.setFont(new Font("Ravie", Font.PLAIN, 16));
        lblModificarNoDocente.setBounds(241, 16, 342, 20);
        contentPanel.add(lblModificarNoDocente);

        cargarDatos();
    }

    private void cargarDatos() {

        textField.setText(noDocente.getNombre());
        textField_1.setText(noDocente.getCi());
        textField_2.setText(noDocente.getDireccion());

        textField_5.setText(new java.math.BigDecimal(
                Float.toString(noDocente.getSalario())).toPlainString());

        if (noDocente.getAreaLaboral() == AreaLaboral.SECRETARIA_DOCENTE) {
            comboBox.setSelectedItem("Secretaría Docente");
        }
        else if (noDocente.getAreaLaboral() == AreaLaboral.BIBLIOTECA) {
            comboBox.setSelectedItem("Biblioteca");
        }
        else if (noDocente.getAreaLaboral() == AreaLaboral.LABORATORIO) {
            comboBox.setSelectedItem("Laboratorio");
        }
    }
}
