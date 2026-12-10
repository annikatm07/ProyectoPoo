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
import logica.entidades.Grupo;
import logica.entidades.PlanDocente;
import logica.entidades.Profesor;
import logica.enumerados.Semestre;

public class Mostrar_PlanificacionDocente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private PlanDocente pd;
	private JLabel lblValorSemestre;
	private JLabel lblValor;
	private JLabel lblValorNombreProfesor;
	private JLabel lblValorNombreAsignatura;
	private JLabel lblValorNombreGrupo;

	public Mostrar_PlanificacionDocente(PlanDocente objetoPlanDocente) {
		this.pd = objetoPlanDocente;
		setTitle("Datos del Plan Docente");
		setBounds(100, 100, 826, 616);
		setLocationRelativeTo(null);
		setModal(true);

		getContentPane().setLayout(new BorderLayout());

		contentPanel.setBackground(new Color(230, 230, 250));
		contentPanel.setBorder(new MatteBorder(2, 2, 2, 2,
				(Color) SystemColor.controlShadow));

		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		JLabel lblTitulo = new JLabel("Información del Plan Docente");
		lblTitulo.setFont(new Font("Ravie", Font.PLAIN, 16));
		lblTitulo.setBounds(230, 16, 400, 20);
		contentPanel.add(lblTitulo);

		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(SystemColor.controlShadow));
		panel.setBackground(new Color(230, 230, 250));
		panel.setBounds(0, 55, 804, 426);
		contentPanel.add(panel);
		panel.setLayout(null);

		JLabel lblInformacion = new JLabel("Información del Plan Docente");
		lblInformacion.setFont(new Font("Sylfaen", Font.PLAIN, 19));
		lblInformacion.setBounds(15, 5, 300, 25);
		panel.add(lblInformacion);

		JLabel lblNombreP = new JLabel("Nombre del profesor");
		lblNombreP.setForeground(Color.GRAY);
		lblNombreP.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		lblNombreP.setBounds(25, 89, 231, 20);
		panel.add(lblNombreP);

		lblValorNombreProfesor = new JLabel("");
		lblValorNombreProfesor.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		lblValorNombreProfesor.setBounds(24, 122, 138, 20);
		panel.add(lblValorNombreProfesor);

		JLabel lblNombreG = new JLabel("Nombre del grupo");
		lblNombreG.setForeground(Color.GRAY);
		lblNombreG.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		lblNombreG.setBounds(437, 89, 231, 20);
		panel.add(lblNombreG);

		lblValorNombreGrupo = new JLabel("");
		lblValorNombreGrupo.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		lblValorNombreGrupo.setBounds(437, 119, 240, 20);
		panel.add(lblValorNombreGrupo);

		JLabel lblNombreA = new JLabel("Nombre de la Asignatura");
		lblNombreA.setForeground(Color.GRAY);
		lblNombreA.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		lblNombreA.setBounds(437, 254, 231, 20);
		panel.add(lblNombreA);

		lblValorNombreAsignatura = new JLabel("");
		lblValorNombreAsignatura.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		lblValorNombreAsignatura.setBounds(437, 287, 400, 20);
		panel.add(lblValorNombreAsignatura);


		JLabel lblSemestre = new JLabel("Semestre");
		lblSemestre.setForeground(Color.GRAY);
		lblSemestre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		lblSemestre.setBounds(26, 254, 125, 20);
		panel.add(lblSemestre);

		lblValorSemestre= new JLabel("");
		lblValorSemestre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		lblValorSemestre.setBounds(25, 287, 231, 20);
		panel.add(lblValorSemestre);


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
		lblValorNombreProfesor.setText(pd.getProfesor().getNombre());
		lblValorNombreAsignatura.setText(pd.getAsignatura().getNombre());
		lblValorNombreGrupo.setText(pd.getGrupo().getNombre());
		lblValorSemestre.setText(pd.getSemestre().toString());


	}
}

