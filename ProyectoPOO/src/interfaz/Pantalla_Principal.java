package interfaz;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.SystemColor;

import javax.swing.border.MatteBorder;

import java.awt.Color;

import javax.swing.UIManager;
import javax.swing.JLabel;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.AbstractListModel;
import javax.swing.JPopupMenu;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JMenuItem;

import java.awt.List;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;

import logica.entidades.*;
import controladora.ControladoraReporte1;
import controladora.ControladoraReporte2;
import controladora.ControladoraReporte4;
public class Pantalla_Principal extends JFrame {

	private JPanel contentPane;


	
	public Pantalla_Principal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		setBounds(100, 100, 826, 610);

		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(SystemColor.activeCaptionBorder);
		setJMenuBar(menuBar);
		
		JMenu mnReportes = new JMenu("Reportes");
		mnReportes.setBorder(new BevelBorder(BevelBorder.LOWERED, SystemColor.windowBorder, null, null, null));
		mnReportes.setFont(new Font("Ravie", Font.PLAIN, 18));
		menuBar.add(mnReportes);
		
		JMenuItem mntmmostrarNmina = new JMenuItem("1-Mostrar n\u00F3mina");
		mntmmostrarNmina.addActionListener(new ActionListener() {
			    public void actionPerformed(ActionEvent arg0) {
			        Reporte1 ventana = new Reporte1(null, new ControladoraReporte1());
			        ventana.setLocationRelativeTo(null);
			        ventana.setVisible(true);
			    }
			});
		
		mntmmostrarNmina.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnReportes.add(mntmmostrarNmina);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("2-Mostrar notas finales...\r\n");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				 Reporte2 ventana = new Reporte2(new ControladoraReporte2());
			        ventana.setLocationRelativeTo(null);
			        ventana.setVisible(true);	
			}
		});

		mntmNewMenuItem.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mntmNewMenuItem.setToolTipText("Mostrar las notas finales por asignatura de un grupo de estudiantes");
		mnReportes.add(mntmNewMenuItem);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("3-Mostrar estudiantes...");
		mntmNewMenuItem_1.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mntmNewMenuItem_1.setToolTipText("Mostrar estudiantes agrupados por cantidad de asignaturas de arrastre");
		mnReportes.add(mntmNewMenuItem_1);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("4-Mostrar la planificaci\u00F3n...");
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				 Reporte4 ventana = new Reporte4(new ControladoraReporte4());
			        ventana.setLocationRelativeTo(null);
			        ventana.setVisible(true);
			}
		});
		mntmNewMenuItem_2.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		
		  
		mntmNewMenuItem_2.setToolTipText("Mostrar la planificaci\u00F3n docente por profesor");
		mnReportes.add(mntmNewMenuItem_2);
		
		JMenu mnAgregar = new JMenu("Agregar");
		mnAgregar.setBorder(new BevelBorder(BevelBorder.LOWERED, SystemColor.windowBorder, null, null, null));
		mnAgregar.setFont(new Font("Ravie", Font.PLAIN, 18));
		menuBar.add(mnAgregar);
		
		JMenuItem mntmProfesor = new JMenuItem("Profesor");
		mntmProfesor.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mntmProfesor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			Agregar_Profesor1 ventana = new Agregar_Profesor1();
			ventana.setVisible(true);
			}
		});
		mnAgregar.add(mntmProfesor);

		JMenuItem mntmEstudiante = new JMenuItem("Estudiante");
		mntmEstudiante.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnAgregar.add(mntmEstudiante);
		
		JMenuItem mntmNodocente = new JMenuItem("NoDocente");
		mntmNodocente.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnAgregar.add(mntmNodocente);
		
		JMenuItem mntmGrupo = new JMenuItem("Grupo");
		mntmGrupo.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnAgregar.add(mntmGrupo);
		
		
		JMenuItem mntmPlandocente = new JMenuItem("PlanDocente");
		mntmPlandocente.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnAgregar.add(mntmPlandocente);
		
		JMenuItem mntmPlanestudio = new JMenuItem("PlanEstudio");
		mntmPlanestudio.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnAgregar.add(mntmPlanestudio);
		
		JMenuItem mntmAsignatura = new JMenuItem("Asignatura");
		mntmAsignatura.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnAgregar.add(mntmAsignatura);
		
		JMenuItem mntmEvaluacin = new JMenuItem("Evaluaci\u00F3n\r\n");
		mntmEvaluacin.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnAgregar.add(mntmEvaluacin);
		
		JMenu mnMostrar = new JMenu("Mostrar");
		mnMostrar.setBorder(new BevelBorder(BevelBorder.LOWERED, SystemColor.windowBorder, null, null, null));
		mnMostrar.setFont(new Font("Ravie", Font.PLAIN, 18));
		menuBar.add(mnMostrar);
		
		JMenuItem menuItem_2 = new JMenuItem("Profesor");
		mnMostrar.add(menuItem_2);

		JMenuItem menuItem_1 = new JMenuItem("Estudiante");
		mnMostrar.add(menuItem_1);
		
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
		contentPane.setBackground(new Color(230, 230, 250));
		contentPane.setBorder(new MatteBorder(2, 2, 2, 2, (Color) SystemColor.controlShadow));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		JLabel lblNewLabel = new JLabel("Cujae");
		lblNewLabel.setFont(new Font("Chiller", Font.ITALIC, 49));
		lblNewLabel.setBounds(689, 464, 101, 60);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Control App");
		lblNewLabel_1.setFont(new Font("Ravie", Font.ITALIC, 34));
		lblNewLabel_1.setBounds(266, 196, 291, 76);
		contentPane.add(lblNewLabel_1);
	}
	private static void addPopup(Component component, final JPopupMenu popup) {
		component.addMouseListener(new MouseAdapter() {
			public void mousePressed(MouseEvent e) {
				if (e.isPopupTrigger()) {
					showMenu(e);
				}
			}
			public void mouseReleased(MouseEvent e) {
				if (e.isPopupTrigger()) {
					showMenu(e);
				}
			}
			private void showMenu(MouseEvent e) {
				popup.show(e.getComponent(), e.getX(), e.getY());
			}
		});
	}
}
