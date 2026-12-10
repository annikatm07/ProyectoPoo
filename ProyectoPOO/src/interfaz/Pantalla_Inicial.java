package interfaz;

import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.border.BevelBorder;
import javax.swing.border.MatteBorder;

import logica.UtilesDeValidaciones;
import controladora.ControladoraGestion;
import controladora.ControladoraReporte1;
import controladora.ControladoraReporte2;
import controladora.ControladoraReporte3;
import controladora.ControladoraReporte4;

public class Pantalla_Inicial extends JFrame {

	private JPanel contentPane;
	
	public Pantalla_Inicial() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 790, 600);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(230, 230, 250));
		contentPane.setBorder(new MatteBorder(2, 2, 2, 2, (Color) SystemColor.controlShadow));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel label = new JLabel("Control App");
		label.setFont(new Font("Ravie", Font.ITALIC, 34));
		label.setBounds(244, 229, 291, 76);
		contentPane.add(label);
		
		JLabel label_1 = new JLabel("Cujae");
		label_1.setFont(new Font("Chiller", Font.ITALIC, 49));
		label_1.setBounds(647, 480, 101, 60);
		contentPane.add(label_1);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBounds(0, 0, 772, 26);
		contentPane.add(menuBar);
		
		JMenu mnReportes = new JMenu("Reportes");
		mnReportes.setBorder(new BevelBorder(BevelBorder.LOWERED, SystemColor.windowBorder, null, null, null));
		mnReportes.setFont(new Font("Ravie", Font.PLAIN, 18));
		menuBar.add(mnReportes);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("1-Mostrar n\u00F3mina");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				Reporte1 ventana = new Reporte1(null, new ControladoraReporte1());
		        ventana.setLocationRelativeTo(null);
		        ventana.setVisible(true);
			}
		});
		mntmNewMenuItem.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnReportes.add(mntmNewMenuItem);
		
		JMenuItem menuItem = new JMenuItem("2-Mostrar notas finales...\r\n");
		menuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				 Reporte2 ventana = new Reporte2(new ControladoraReporte2());
			        ventana.setLocationRelativeTo(null);
			        ventana.setVisible(true);		
			}
		});
		menuItem.setToolTipText("Mostrar las notas finales por asignatura de un grupo de estudiantes");
		menuItem.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnReportes.add(menuItem);
		
		JMenuItem menuItem_1 = new JMenuItem("3-Mostrar estudiantes...");
		menuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				Reporte3 ventana = new Reporte3(null, new ControladoraReporte3());
		        ventana.setLocationRelativeTo(null);
		        ventana.setVisible(true);
			}
		});
		menuItem_1.setToolTipText("Mostrar estudiantes agrupados por cantidad de asignaturas de arrastre");
		menuItem_1.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnReportes.add(menuItem_1);
		
		JMenuItem menuItem_9 = new JMenuItem("4-Mostrar la planificaci\u00F3n...");
		menuItem_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				 Reporte4 ventana = new Reporte4(new ControladoraReporte4());
			        ventana.setLocationRelativeTo(null);
			        ventana.setVisible(true);
			}
		});
		menuItem_9.setToolTipText("Mostrar la planificaci\u00F3n docente por profesor");
		menuItem_9.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnReportes.add(menuItem_9);
		
		JMenu mnGestin = new JMenu("Gesti\u00F3n");
		mnGestin.setBorder(new BevelBorder(BevelBorder.LOWERED, SystemColor.windowBorder, null, null, null));
		mnGestin.setFont(new Font("Ravie", Font.PLAIN, 18));
		menuBar.add(mnGestin);
		
		JMenuItem menuItem_2 = new JMenuItem("Profesor");
		menuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				GestionProfesor ventana= new GestionProfesor(new ControladoraGestion(),new UtilesDeValidaciones());
				ventana.setVisible(true);
				
			}
		});
		menuItem_2.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnGestin.add(menuItem_2);
		
		JMenuItem menuItem_3 = new JMenuItem("Estudiante");
		menuItem_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				GestionEstudiante ventana= new GestionEstudiante(new ControladoraGestion(),new UtilesDeValidaciones());
				ventana.setVisible(true);
			}
		});
		menuItem_3.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnGestin.add(menuItem_3);
		
		JMenuItem menuItem_4 = new JMenuItem("NoDocente");
		menuItem_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				GestionNoDocente ventana= new GestionNoDocente(new ControladoraGestion(),new UtilesDeValidaciones());
				ventana.setVisible(true);
			}
		});
		menuItem_4.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnGestin.add(menuItem_4);
		
		JMenuItem menuItem_5 = new JMenuItem("Grupo");
		menuItem_5.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent arg0) {
			GestionGrupo ventana= new GestionGrupo(new ControladoraGestion(),new UtilesDeValidaciones());
			ventana.setVisible(true);
		}
	});	
		menuItem_5.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnGestin.add(menuItem_5);
		
		JMenuItem menuItem_6 = new JMenuItem("PlanDocente");
		menuItem_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				GestionPlanificacionDocente ventana= new GestionPlanificacionDocente(new ControladoraGestion(),new UtilesDeValidaciones());
				ventana.setVisible(true);
			}
		});
		menuItem_6.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnGestin.add(menuItem_6);
		
		JMenuItem menuItem_7 = new JMenuItem("PlanEstudio");
		menuItem_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				GestionPlanEstudio ventana= new GestionPlanEstudio(new ControladoraGestion(),new UtilesDeValidaciones());
				ventana.setVisible(true);
			}
		});
		menuItem_7.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnGestin.add(menuItem_7);
		
		JMenuItem menuItem_8 = new JMenuItem("Asignatura");
		menuItem_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				GestionAsignatura ventana= new GestionAsignatura(new ControladoraGestion(),new UtilesDeValidaciones());
				ventana.setVisible(true);
			}
		});
		menuItem_8.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnGestin.add(menuItem_8);
		
		JMenuItem mntmEvaluacin = new JMenuItem("Evaluaci\u00F3n");
		mntmEvaluacin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				GestionEvaluacion1 ventana= new GestionEvaluacion1(new ControladoraGestion(),new UtilesDeValidaciones());
				ventana.setVisible(true);	
			}
		});
		mntmEvaluacin.setFont(new Font("Sylfaen", Font.PLAIN, 18));
		mnGestin.add(mntmEvaluacin);
	}
}
