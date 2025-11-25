package interfaz;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import metodos.Metodos;
import models.Actor;
import models.Film;

import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;

public class PantallaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tblActores;
	private JTextField txtID;
	private JTextField txtTitulo;
	private JTextField txtYear;




	/**
	 * Create the frame.
	 */
	public PantallaPrincipal() {
		Metodos.ejecutaConsulta();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 551, 483);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		GridBagLayout gbl_contentPane = new GridBagLayout();
		gbl_contentPane.columnWidths = new int[]{0, 0};
		gbl_contentPane.rowHeights = new int[]{0, 0, 0, 0, 0};
		gbl_contentPane.columnWeights = new double[]{1.0, Double.MIN_VALUE};
		gbl_contentPane.rowWeights = new double[]{1.0, 1.0, 1.0, 0.0, Double.MIN_VALUE};
		contentPane.setLayout(gbl_contentPane);
		
		JPanel panelForm = new JPanel();
		GridBagConstraints gbc_panelForm = new GridBagConstraints();
		gbc_panelForm.insets = new Insets(0, 0, 5, 0);
		gbc_panelForm.fill = GridBagConstraints.BOTH;
		gbc_panelForm.gridx = 0;
		gbc_panelForm.gridy = 0;
		contentPane.add(panelForm, gbc_panelForm);
		GridBagLayout gbl_panelForm = new GridBagLayout();
		gbl_panelForm.columnWidths = new int[]{45, 0, 0};
		gbl_panelForm.rowHeights = new int[]{0, 19, 0, 0, 0, 0};
		gbl_panelForm.columnWeights = new double[]{1.0, 1.0, Double.MIN_VALUE};
		gbl_panelForm.rowWeights = new double[]{0.0, 1.0, 1.0, 1.0, 1.0, Double.MIN_VALUE};
		panelForm.setLayout(gbl_panelForm);
		
		JLabel lblTitle = new JLabel("Peliculas");
		lblTitle.setFont(new Font("Tahoma", Font.BOLD, 18));
		GridBagConstraints gbc_lblTitle = new GridBagConstraints();
		gbc_lblTitle.anchor = GridBagConstraints.WEST;
		gbc_lblTitle.insets = new Insets(0, 20, 5, 5);
		gbc_lblTitle.gridx = 0;
		gbc_lblTitle.gridy = 0;
		panelForm.add(lblTitle, gbc_lblTitle);
		
		JLabel lblID = new JLabel("ID:");
		GridBagConstraints gbc_lblID = new GridBagConstraints();
		gbc_lblID.insets = new Insets(0, 0, 5, 5);
		gbc_lblID.gridx = 0;
		gbc_lblID.gridy = 1;
		panelForm.add(lblID, gbc_lblID);
		
		txtID = new JTextField();
		GridBagConstraints gbc_txtID = new GridBagConstraints();
		gbc_txtID.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtID.insets = new Insets(0, 0, 5, 0);
		gbc_txtID.gridx = 1;
		gbc_txtID.gridy = 1;
		panelForm.add(txtID, gbc_txtID);
		txtID.setColumns(10);
		
		JLabel lblNombre = new JLabel("Nombre:");
		GridBagConstraints gbc_lblNombre = new GridBagConstraints();
		gbc_lblNombre.insets = new Insets(0, 0, 5, 5);
		gbc_lblNombre.gridx = 0;
		gbc_lblNombre.gridy = 2;
		panelForm.add(lblNombre, gbc_lblNombre);
		
		txtTitulo = new JTextField();
		txtTitulo.setColumns(10);
		GridBagConstraints gbc_txtTitulo = new GridBagConstraints();
		gbc_txtTitulo.insets = new Insets(0, 0, 5, 0);
		gbc_txtTitulo.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtTitulo.gridx = 1;
		gbc_txtTitulo.gridy = 2;
		panelForm.add(txtTitulo, gbc_txtTitulo);
		
		JLabel lblYear = new JLabel("Año:");
		GridBagConstraints gbc_lblYear = new GridBagConstraints();
		gbc_lblYear.insets = new Insets(0, 0, 5, 5);
		gbc_lblYear.gridx = 0;
		gbc_lblYear.gridy = 3;
		panelForm.add(lblYear, gbc_lblYear);
		
		txtYear = new JTextField();
		txtYear.setColumns(10);
		GridBagConstraints gbc_txtYear = new GridBagConstraints();
		gbc_txtYear.insets = new Insets(0, 0, 5, 0);
		gbc_txtYear.fill = GridBagConstraints.HORIZONTAL;
		gbc_txtYear.gridx = 1;
		gbc_txtYear.gridy = 3;
		panelForm.add(txtYear, gbc_txtYear);
		
		JScrollPane scrollPane = new JScrollPane();
		GridBagConstraints gbc_scrollPane = new GridBagConstraints();
		gbc_scrollPane.insets = new Insets(0, 0, 5, 0);
		gbc_scrollPane.fill = GridBagConstraints.BOTH;
		gbc_scrollPane.gridx = 0;
		gbc_scrollPane.gridy = 1;
		contentPane.add(scrollPane, gbc_scrollPane);
		
		tblActores = new JTable();
		tblActores.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"ID Actor", "Nombre", "Apellido"
			}
		) {
		});
		scrollPane.setViewportView(tblActores);
		
		JPanel panelBotonesDesplazarse = new JPanel();
		GridBagConstraints gbc_panelBotonesDesplazarse = new GridBagConstraints();
		gbc_panelBotonesDesplazarse.insets = new Insets(0, 0, 5, 0);
		gbc_panelBotonesDesplazarse.fill = GridBagConstraints.BOTH;
		gbc_panelBotonesDesplazarse.gridx = 0;
		gbc_panelBotonesDesplazarse.gridy = 2;
		contentPane.add(panelBotonesDesplazarse, gbc_panelBotonesDesplazarse);
		
		JButton btnPrimero = new JButton("Primero");
		btnPrimero.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarPelicula(Metodos.primero());
			}
		});
		panelBotonesDesplazarse.add(btnPrimero);
		
		JButton btnAnterior = new JButton("Anterior");
		btnAnterior.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarPelicula(Metodos.anterior());
			}
		});
		panelBotonesDesplazarse.add(btnAnterior);
		
		JButton btnSiguiente = new JButton("Siguiente");
		btnSiguiente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarPelicula(Metodos.siguiente());
			}
		});
		panelBotonesDesplazarse.add(btnSiguiente);
		
		JButton btnUltimo = new JButton("Ultimo");
		btnUltimo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostrarPelicula(Metodos.ultimo());
			}
		});
		panelBotonesDesplazarse.add(btnUltimo);
		
		JPanel panelBotonesNuevoRegistro = new JPanel();
		GridBagConstraints gbc_panelBotonesNuevoRegistro = new GridBagConstraints();
		gbc_panelBotonesNuevoRegistro.fill = GridBagConstraints.BOTH;
		gbc_panelBotonesNuevoRegistro.gridx = 0;
		gbc_panelBotonesNuevoRegistro.gridy = 3;
		contentPane.add(panelBotonesNuevoRegistro, gbc_panelBotonesNuevoRegistro);
		
		JButton btnNuevo = new JButton("Nuevo");
		btnNuevo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limpiarCampos();
			}
		});
		panelBotonesNuevoRegistro.add(btnNuevo);
		
		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				guardarPelicula();
			}
		});
		panelBotonesNuevoRegistro.add(btnGuardar);
		

		//Mostrar la primera pelicula por predeterminado.
		mostrarPelicula(Metodos.primero());
	}
	
	
	/**
	 * Muestra la película en el índice especificado
	 * @param indice índice de la película en la lista
	 */
	private void mostrarPelicula(Film pelicula) {
		
		if (pelicula != null) {
			txtID.setText(String.valueOf(pelicula.getFilm_id()));
			txtTitulo.setText(pelicula.getTitle());
			txtYear.setText(String.valueOf(pelicula.getRelease_year()));
			
			// Cargar los actores de esta película
			cargarActoresDePelicula(pelicula.getFilm_id());
		}
	}
	
	/**
	 * Carga los actores relacionados con una película en la tabla
	 * @param filmId ID de la película
	 */
	private void cargarActoresDePelicula(int filmId) {
		List<Actor> actores = Metodos.obtenerActoresPorPelicula(filmId);
		DefaultTableModel model = (DefaultTableModel) tblActores.getModel();
		
		// Limpiar la tabla
		model.setRowCount(0);
		
		// Agregar los actores a la tabla
		for (Actor actor : actores) {
			model.addRow(new Object[] {
				actor.getActor_id(),
				actor.getFirst_name(),
				actor.getLast_name()
			});
		}
	}
	
	/**
	 * Método para limpiar los campos
	 */
	private void limpiarCampos() {
		DefaultTableModel model = (DefaultTableModel) tblActores.getModel();
		txtID.setText("");
		txtTitulo.setText("");
		txtYear.setText("");
		model.setRowCount(0);
	}
	
	/**
	 * Método para guardar una pelicula
	 */
	private void guardarPelicula() {	
		if ((txtID.getText() != null) &&
				(txtTitulo.getText() !=null) &&
				(txtYear.getText() != null)) {
			int film_id= Integer.parseInt(txtID.getText());
			String title=  txtTitulo.getText();
			int release_year = Integer.parseInt(txtYear.getText());
			
			// Insertar la pelicula
			Metodos.insertarPelicula(film_id, title, release_year);
			
			JOptionPane.showMessageDialog(this, "Registro de pelicula insertado");
			
			Metodos.ejecutaConsulta();
		}
	}

}
