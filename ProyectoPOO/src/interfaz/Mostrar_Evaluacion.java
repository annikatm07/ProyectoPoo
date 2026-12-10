package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;

import logica.entidades.Asignatura;
import logica.entidades.Estudiante;
import logica.entidades.Evaluacion;

public class Mostrar_Evaluacion extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblValorNota1;
    private JLabel lblValorNota2;
    private JLabel lblValorEstadoAsignatura;
    private JLabel lblValorNombreAsignatura;
    private JLabel lblValorNombreEstudiante;
    private Estudiante estudiante;
    private Evaluacion evaluacion;


	public Mostrar_Evaluacion(Estudiante objetoEstudiante, Evaluacion objetoEvaluacion) {
	        this.estudiante = objetoEstudiante;
	        this.evaluacion = objetoEvaluacion;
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

	        JLabel lblTitulo = new JLabel("Información de la Evaluación");
	        lblTitulo.setFont(new Font("Ravie", Font.PLAIN, 16));
	        lblTitulo.setBounds(230, 16, 400, 20);
	        contentPanel.add(lblTitulo);

	        JPanel panel = new JPanel();
	        panel.setBorder(new LineBorder(SystemColor.controlShadow));
	        panel.setBackground(new Color(230, 230, 250));
	        panel.setBounds(0, 55, 804, 426);
	        contentPanel.add(panel);
	        panel.setLayout(null);

	        JLabel lblInformacion = new JLabel("Información de la Evaluación");
	        lblInformacion.setFont(new Font("Sylfaen", Font.PLAIN, 19));
	        lblInformacion.setBounds(15, 5, 300, 25);
	        panel.add(lblInformacion);

	        JLabel lblNombre = new JLabel("Nombre del estudiante");
	        lblNombre.setForeground(Color.GRAY);
	        lblNombre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
	        lblNombre.setBounds(25, 43, 231, 20);
	        panel.add(lblNombre);

	        lblValorNombreEstudiante = new JLabel("");
	        lblValorNombreEstudiante.setFont(new Font("Sylfaen", Font.PLAIN, 17));
	        lblValorNombreEstudiante.setBounds(35, 76, 400, 20);
	        panel.add(lblValorNombreEstudiante);

	        JLabel lblNota1 = new JLabel("Nota 1");
	        lblNota1.setForeground(Color.GRAY);
	        lblNota1.setFont(new Font("Sylfaen", Font.PLAIN, 17));
	        lblNota1.setBounds(427, 43, 231, 20);
	        panel.add(lblNota1);

	        lblValorNota1 = new JLabel("");
	        lblValorNota1.setFont(new Font("Sylfaen", Font.PLAIN, 17));
	        lblValorNota1.setBounds(427, 76, 322, 20);
	        panel.add(lblValorNota1);

	        JLabel lblNota2 = new JLabel("Nota 2");
	        lblNota2.setForeground(Color.GRAY);
	        lblNota2.setFont(new Font("Sylfaen", Font.PLAIN, 17));
	        lblNota2.setBounds(427, 160, 231, 20);
	        panel.add(lblNota2);

	        lblValorNota2 = new JLabel("");
	        lblValorNota2.setFont(new Font("Sylfaen", Font.PLAIN, 17));
	        lblValorNota2.setBounds(424, 199, 161, 20);
	        panel.add(lblValorNota2);

	        JLabel lblEstadoA = new JLabel("Estado Asignatura");
	        lblEstadoA.setForeground(Color.GRAY);
	        lblEstadoA.setFont(new Font("Sylfaen", Font.PLAIN, 17));
	        lblEstadoA.setBounds(25, 160, 231, 20);
	        panel.add(lblEstadoA);

	        lblValorEstadoAsignatura= new JLabel("");
	        lblValorEstadoAsignatura.setFont(new Font("Sylfaen", Font.PLAIN, 17));
	        lblValorEstadoAsignatura.setBounds(25, 199, 231, 20);
	        panel.add(lblValorEstadoAsignatura);
	        
	        JLabel lblNombreAsignatura = new JLabel("Nombre Asignatura");
	        lblNombreAsignatura.setForeground(Color.GRAY);
	        lblNombreAsignatura.setFont(new Font("Sylfaen", Font.PLAIN, 17));
	        lblNombreAsignatura.setBounds(25, 257, 210, 20);
	        panel.add(lblNombreAsignatura);

	        lblValorNombreAsignatura= new JLabel("");
	        lblValorNombreAsignatura.setFont(new Font("Sylfaen", Font.PLAIN, 17));
	        lblValorNombreAsignatura.setBounds(25, 296, 400, 20);
	        panel.add(lblValorNombreAsignatura);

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
	        lblValorNombreEstudiante.setText(estudiante.getNombre());
	        lblValorNota1.setText(evaluacion.getNota1().toString());
	        lblValorNota2.setText(evaluacion.getNota2().toString());
	        lblValorEstadoAsignatura.setText(evaluacion.getEstadoAsignatura().toString());
	        lblValorNombreAsignatura.setText(evaluacion.getAsignatura().getNombre());
	        
	    }
	}
