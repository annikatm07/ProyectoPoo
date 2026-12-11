package interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;

import logica.entidades.Estudiante;
import logica.entidades.Grupo;
import logica.enumerados.AnnoAcademico;

public class Mostrar_Grupo extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblValorNombre;
    private JLabel lblValorAnno;
    private JLabel lblValorGrupoA;
    private JLabel lblEstudiantes;
    private Grupo grupo;
    private JTable table;

	
	public Mostrar_Grupo(Grupo objetoGrupo) {
		       this.grupo = objetoGrupo;
		  
		        setTitle("Datos del grupo");
		        setBounds(100, 100, 826, 616);
		        setLocationRelativeTo(null);
		        setModal(true);

		        getContentPane().setLayout(new BorderLayout());

		        contentPanel.setBackground(new Color(230, 230, 250));
		        contentPanel.setBorder(new MatteBorder(2, 2, 2, 2,
		                (Color) SystemColor.controlShadow));

		        getContentPane().add(contentPanel, BorderLayout.CENTER);
		        contentPanel.setLayout(null);

		        JLabel lblTitulo = new JLabel("Información del Grupo");
		        lblTitulo.setFont(new Font("Ravie", Font.PLAIN, 16));
		        lblTitulo.setBounds(190, 16, 450, 20);
		        contentPanel.add(lblTitulo);


		        JPanel panel = new JPanel();
		        panel.setBorder(new LineBorder(SystemColor.controlShadow));
		        panel.setBackground(new Color(230, 230, 250));
		        panel.setBounds(0, 55, 804, 194);
		        contentPanel.add(panel);
		        panel.setLayout(null);

		        JLabel lblInformacion = new JLabel("Información del Grupo");
		        lblInformacion.setFont(new Font("Sylfaen", Font.PLAIN, 19));
		        lblInformacion.setBounds(15, 5, 231, 20);
		        panel.add(lblInformacion);

		        JLabel lblNombre = new JLabel("Nombre del grupo");
		        lblNombre.setForeground(Color.GRAY);
		        lblNombre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		        lblNombre.setBounds(15, 46, 231, 20);
		        panel.add(lblNombre);

		        lblValorNombre = new JLabel("");
		        lblValorNombre.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		        lblValorNombre.setBounds(12, 77, 210, 20);
		        panel.add(lblValorNombre);
		        
		        JLabel lblGrupoA = new JLabel("Tipo de grupo");
		        lblGrupoA.setForeground(Color.GRAY);
		        lblGrupoA.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		        lblGrupoA.setBounds(365, 121, 231, 20);
		        panel.add(lblGrupoA);

		        lblValorGrupoA = new JLabel("");
		        lblValorGrupoA.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		        lblValorGrupoA.setBounds(353, 161, 400, 20);
		        panel.add(lblValorGrupoA);
		        
		        JLabel lblAnno = new JLabel("Año Académico");
		        lblAnno.setForeground(Color.GRAY);
		        lblAnno.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		        lblAnno.setBounds(365, 46, 231, 20);
		        panel.add(lblAnno );

		        lblValorAnno = new JLabel("");
		        lblValorAnno.setFont(new Font("Sylfaen", Font.PLAIN, 17));
		        lblValorAnno.setBounds(363, 77, 400, 20);
		        panel.add(lblValorAnno);


		        JLabel lblEstudiantes = new JLabel("Estudiantes del grupo");
		        lblEstudiantes.setFont(new Font("Sylfaen", Font.PLAIN, 19));
		        lblEstudiantes.setBounds(15, 281, 250, 25);
		        contentPanel.add(lblEstudiantes);

		        JScrollPane scrollPane = new JScrollPane();
		        scrollPane.setBounds(15, 314, 774, 176);
		        contentPanel.add(scrollPane);

		        table = new JTable();

		        String[] columnas = {
		            "Nombre",
		            "Carnet Identidad"
		        };
		        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {

		            @Override
		            public boolean isCellEditable(int fila, int columna) {
		                return false;
		            }
		        };

		        table.setModel(modelo);
		        scrollPane.setViewportView(table);

		        // BOTÓN ATRÁS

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

		        lblValorNombre.setText(grupo.getNombre());
		        lblValorAnno.setText(String.valueOf(grupo.getAnno()));
		        if(grupo.isGrupoDeArrastre()){
		        	lblValorGrupoA.setText("Grupo de arrastre");
		        }else
		        	lblValorGrupoA.setText("Grupo academico");

		        DefaultTableModel modelo =
		                (DefaultTableModel) table.getModel();

		        modelo.setRowCount(0);

		        for (int i = 0; i < grupo.getEstudiantes().size(); i++) {

		            Object[] fila = {
		                grupo.getEstudiantes().get(i).getNombre(),
		                grupo.getEstudiantes().get(i).getCi()      
		            };
		            modelo.addRow(fila);
		        }
		    }

}
