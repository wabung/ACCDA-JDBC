package metodos;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import conexion.Conexion;
import models.Actor;
import models.Film;

public class Metodos {

	public static ResultSet rs = null;
	
	
	/**
	 * Ejecuta una consulta de los atributos del registro de una pelicula
	 * 
	 */
	public static void ejecutaConsulta() {
		Connection conn = new Conexion().conectar();
		try{
			Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
			rs = stmt.executeQuery("SELECT film_id, title, release_year FROM film");
			rs.next();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Rellena la pelicula con los datos obtenidos de una consulta
	 * @return Devuelve la pelicula obtenida
	 * @throws SQLException
	 */
	private static Film rellenarPelicula() throws SQLException {
		int filmId = rs.getInt("film_id");
		String title = rs.getString("title");
		int releaseYear = rs.getInt("release_year");
		
		Film film = new Film(filmId, title, releaseYear);
		
		return film;
	}

	
	/**
	 * Obtiene los datos de la primera película
	 * 
	 * @return Siguiente pelicula obtenida.
	 */
	public static Film siguiente() {
			try {
				if (rs.next()) {
					return rellenarPelicula();
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return null;
	}
	
	/**
	 * Obtiene los datos de la siguiente pelicula
	 * 
	 * @return Primera pelicula obtenida.
	 */
	public static Film primero() {
			try {
				if (rs.first()) {
					return rellenarPelicula();
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return null;
	}
	
	/**
	 * Obtiene los datos de la anterior pelicula
	 * 
	 * @return Anterior pelicula obtenida.
	 */
	public static Film anterior() {
			try {
				if (rs.previous()) {
					return rellenarPelicula();
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return null;
	}
	
	/**
	 * Obtiene los datos de la ultima pelicula
	 * 
	 * @return Ultima pelicula obtenida.
	 */
	public static Film ultimo() {
			try {
				if (rs.last()) {
					return rellenarPelicula();
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return null;
	}
	
	
	/**
	 * Obtiene todos los actores relacionados con una película
	 *
	 * @param filmId ID de la película
	 * @return Lista de objetos Actor relacionados con la película
	 */
	public static List<Actor> obtenerActoresPorPelicula(int filmId) {
		List<Actor> actores = new ArrayList<>();
		Connection conn = new Conexion().conectar();
		try (
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(
						"SELECT a.actor_id, a.first_name, a.last_name " +
						"FROM actor a " +
						"INNER JOIN film_actor fa ON a.actor_id = fa.actor_id " +
						"WHERE fa.film_id = " + filmId +
						" ORDER BY a.last_name, a.first_name"
				);
				) {
					while (rs.next()) {
						Actor actor = rellenarActorSeleccionado(rs);
						actores.add(actor);
					}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return actores;
	}

	/**
	 * Rellena el actor seleccionado desde la consulta
	 * @param rs
	 * @return Actor seleccionado
	 * @throws SQLException
	 */
	private static Actor rellenarActorSeleccionado(ResultSet rs) throws SQLException {
		int actorId = rs.getInt("actor_id");
		String firstName = rs.getString("first_name");
		String lastName = rs.getString("last_name");
		
		Actor actor = new Actor(actorId, firstName, lastName);
		return actor;
	}
	
	/**
	 * Inserta una pelicula en la tabla film
	 * @param film_id
	 * @param title
	 * @param release_year
	 */
	public static void insertarPelicula(int film_id, String title, int release_year) {
		Connection conn = new Conexion().conectar();
		try (
				Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
				ResultSet rs = stmt.executeQuery(
						"Select * from film"
				);
				) {
					rs.moveToInsertRow();
					rs.updateInt("film_id", film_id);
					rs.updateString("title", title);
					rs.updateInt("release_year", release_year);
					rs.updateInt("language_id", 1);
					rs.insertRow();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
