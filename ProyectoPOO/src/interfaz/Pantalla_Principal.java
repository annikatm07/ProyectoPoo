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
		setBounds(100, 100, 450, 300);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnReportes = new JMenu("Reportes");
		mnReportes.setToolTipText("Mostrar las notas finales por asignatura de un grupo de estudiantes");
		menuBar.add(mnReportes);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("1- Mostrar nomina");
		mnReportes.add(mntmNewMenuItem);
		
		JMenuItem mntmmostrarNotasFinales = new JMenuItem("2-Mostrar notas finales...\r\n");
		mntmmostrarNotasFinales.setToolTipText("Mostrar las notas finales por asignatura de un grupo de estudiantes");
		mnReportes.add(mntmmostrarNotasFinales);
		
		JMenuItem mntmmostrarEstudiantesAgrupados = new JMenuItem("3-Mostrar estudiantes...");
		mnReportes.add(mntmmostrarEstudiantesAgrupados);
		
		JMenuItem mntmmostrarLaPlanificacin = new JMenuItem("4-Mostrar la planificaci\u00F3n...");
		mntmmostrarLaPlanificacin.setToolTipText("Mostrar la planificaci\u00F3n docente por profesor");
		mnReportes.add(mntmmostrarLaPlanificacin);
		
		JMenu mnAgregar = new JMenu("Agregar");
		menuBar.add(mnAgregar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		mnAgregar.add(scrollPane);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Asignatura");
		mnAgregar.add(mntmNewMenuItem_1);
		
		JMenuItem mntmEstudiante = new JMenuItem("Estudiante");
		mnAgregar.add(mntmEstudiante);
		
		JMenu mnMostrar = new JMenu("Mostrar");
		menuBar.add(mnMostrar);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
	}
}
