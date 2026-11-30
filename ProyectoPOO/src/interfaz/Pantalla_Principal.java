
package interfaz;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JToolBar;
import java.awt.Color;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JTabbedPane;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;

public class Pantalla_Principal extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Pantalla_Principal frame = new Pantalla_Principal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Pantalla_Principal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 841, 645);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnReportes = new JMenu("Reportes");
		mnReportes.setToolTipText("Mostrar las notas finales por asignatura de un grupo de estudiantes");
		menuBar.add(mnReportes);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("1-Mostrar nomina");
		mnReportes.add(mntmNewMenuItem);
		
		JMenuItem mntmmostrarNotasFinales = new JMenuItem("2-Mostrar notas finales...\r\n");
		mntmmostrarNotasFinales.setToolTipText("Mostrar las notas finales por asignatura de un grupo de estudiantes");
		mnReportes.add(mntmmostrarNotasFinales);
		
		JMenuItem mntmmostrarEstudiantesAgrupados = new JMenuItem("3-Mostrar estudiantes...");
		mntmmostrarEstudiantesAgrupados.setToolTipText("Mostrar estudiantes agrupados por cantidad de asignaturas de arrastre");
		mnReportes.add(mntmmostrarEstudiantesAgrupados);
		
		JMenuItem mntmmostrarLaPlanificacin = new JMenuItem("4-Mostrar la planificaci\u00F3n...");
		mntmmostrarLaPlanificacin.setToolTipText("Mostrar la planificaci\u00F3n docente por profesor");
		mnReportes.add(mntmmostrarLaPlanificacin);
		
		JMenu mnAgregar = new JMenu("Agregar");
		menuBar.add(mnAgregar);
		
		JMenuItem mntmEstudiante = new JMenuItem("Estudiante");
		mnAgregar.add(mntmEstudiante);
		
		JMenuItem mntmProfesor = new JMenuItem("Profesor");
		mnAgregar.add(mntmProfesor);
		
		JMenuItem mntmNodocente = new JMenuItem("NoDocente");
		mnAgregar.add(mntmNodocente);
		
		JMenuItem mntmGrupo = new JMenuItem("Grupo");
		mnAgregar.add(mntmGrupo);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Asignatura");
		mnAgregar.add(mntmNewMenuItem_1);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Evaluacion");
		mnAgregar.add(mntmNewMenuItem_2);
		
		JMenuItem mntmPlandocente = new JMenuItem("PlanDocente");
		mnAgregar.add(mntmPlandocente);
		
		JMenuItem mntmPlanestudio = new JMenuItem("PlanEstudio");
		mnAgregar.add(mntmPlanestudio);
		
		JMenu mnMostrar = new JMenu("Mostrar");
		menuBar.add(mnMostrar);
		
		JMenuItem menuItem_1 = new JMenuItem("Estudiante");
		mnMostrar.add(menuItem_1);
		
		JMenuItem menuItem_2 = new JMenuItem("Profesor");
		mnMostrar.add(menuItem_2);
		
		JMenuItem menuItem_3 = new JMenuItem("NoDocente");
		mnMostrar.add(menuItem_3);
		
		JMenuItem menuItem_4 = new JMenuItem("Grupo");
		mnMostrar.add(menuItem_4);
		
		JMenuItem menuItem_5 = new JMenuItem("Asignatura");
		mnMostrar.add(menuItem_5);
		
		JMenuItem menuItem_6 = new JMenuItem("Evaluacion");
		mnMostrar.add(menuItem_6);
		
		JMenuItem menuItem_7 = new JMenuItem("PlanDocente");
		mnMostrar.add(menuItem_7);
		
		JMenuItem menuItem = new JMenuItem("PlanEstudio");
		mnMostrar.add(menuItem);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
	}
}

