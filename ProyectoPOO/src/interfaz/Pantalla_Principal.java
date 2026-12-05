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
			Agregar_Profesor ventana = new Agregar_Profesor();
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
		menuItem_2.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnMostrar.add(menuItem_2);

		JMenuItem menuItem_1 = new JMenuItem("Estudiante");
		menuItem_1.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnMostrar.add(menuItem_1);
		
		JMenuItem menuItem_3 = new JMenuItem("NoDocente");
		menuItem_3.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnMostrar.add(menuItem_3);
		
		JMenuItem menuItem_4 = new JMenuItem("Grupo");
		menuItem_4.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnMostrar.add(menuItem_4);
		
		JMenuItem menuItem_5 = new JMenuItem("Asignatura");
		menuItem_5.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnMostrar.add(menuItem_5);
		
		JMenuItem menuItem_6 = new JMenuItem("Evaluacion");
		menuItem_6.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnMostrar.add(menuItem_6);
		
		JMenuItem menuItem_7 = new JMenuItem("PlanDocente");
		menuItem_7.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnMostrar.add(menuItem_7);
		
		JMenuItem menuItem = new JMenuItem("PlanEstudio");
		menuItem.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnMostrar.add(menuItem);
		
		JMenu mnNewMenu = new JMenu("Modificar");
		mnNewMenu.setBorder(new BevelBorder(BevelBorder.LOWERED, SystemColor.windowBorder, null, null, null));
		mnNewMenu.setFont(new Font("Ravie", Font.PLAIN, 18));
		menuBar.add(mnNewMenu);
		
		JMenuItem menuItem_8 = new JMenuItem("Profesor");
		menuItem_8.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu.add(menuItem_8);
		
		JMenuItem menuItem_9 = new JMenuItem("Estudiante");
		menuItem_9.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu.add(menuItem_9);
		
		JMenuItem menuItem_10 = new JMenuItem("PlanEstudio");
		menuItem_10.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu.add(menuItem_10);
		
		JMenuItem menuItem_11 = new JMenuItem("Evaluacion");
		menuItem_11.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu.add(menuItem_11);
		
		JMenuItem menuItem_12 = new JMenuItem("Asignatura");
		menuItem_12.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu.add(menuItem_12);
		
		JMenuItem menuItem_13 = new JMenuItem("Grupo");
		menuItem_13.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu.add(menuItem_13);
		
		JMenuItem menuItem_14 = new JMenuItem("NoDocente");
		menuItem_14.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu.add(menuItem_14);
		
		JMenuItem menuItem_15 = new JMenuItem("PlanDocente");
		menuItem_15.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu.add(menuItem_15);
		
		
		JMenu mnNewMenu_1 = new JMenu("Eliminar");
		mnNewMenu_1.setBorder(new BevelBorder(BevelBorder.LOWERED, SystemColor.windowBorder, null, null, null));
		mnNewMenu_1.setFont(new Font("Ravie", Font.PLAIN, 18));
		menuBar.add(mnNewMenu_1);
		
		JMenuItem menuItem_16 = new JMenuItem("Profesor");
		menuItem_16.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu_1.add(menuItem_16);
		
		JMenuItem menuItem_17 = new JMenuItem("Estudiante");
		menuItem_17.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu_1.add(menuItem_17);
		
		JMenuItem menuItem_18 = new JMenuItem("PlanEstudio");
		menuItem_18.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu_1.add(menuItem_18);
		
		JMenuItem menuItem_19 = new JMenuItem("Evaluacion");
		menuItem_19.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu_1.add(menuItem_19);
		
		JMenuItem menuItem_20 = new JMenuItem("Asignatura");
		menuItem_20.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu_1.add(menuItem_20);
		
		JMenuItem menuItem_21 = new JMenuItem("Grupo");
		menuItem_21.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu_1.add(menuItem_21);
		
		JMenuItem menuItem_22 = new JMenuItem("NoDocente");
		menuItem_22.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu_1.add(menuItem_22);
		
		JMenuItem menuItem_23 = new JMenuItem("PlanDocente");
		menuItem_23.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnNewMenu_1.add(menuItem_23);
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
