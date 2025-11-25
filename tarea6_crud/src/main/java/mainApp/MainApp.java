package mainApp;

import java.sql.SQLException;
import java.util.List;

import dao.DaoCityImpl;
import dao.DaoCountryImpl;
import modelos.City;
import modelos.Country;

public class MainApp {

	public static void main(String[] args) {
		DaoCityImpl daoCity = DaoCityImpl.getInstancia();
		DaoCountryImpl daoCountry = DaoCountryImpl.getInstancia();

		
		// Insertar una ciudad
		try {
			City nuevaCity = new City();
			nuevaCity.setName("Ciudad Test");
			nuevaCity.setCountryCode("ESP");
			nuevaCity.setDistrict("Test District");
			nuevaCity.setPopulation(100000);
			
			int resultado = daoCity.insertar(nuevaCity);
			System.out.println("Ciudad insertada: " + (resultado > 0 ? "Se ha insertado correctamente" : "La inserción ha fallado"));
		} catch (SQLException e) {
			System.out.println("Error insertando ciudad: " + e.getMessage());
		}
		
		// Listar las ciudades
		try {
			List<City> ciudades = daoCity.mostrar();
			System.out.println("\nListado de ciudades:");
			for (City city : ciudades) {
				System.out.println("   - ID: " + city.getIdCity() + " | " + city.getName() + 
						 " (" + city.getCountryCode() + ") | Población: " + city.getPopulation());
			}
			System.out.println("   Total de ciudades: " + ciudades.size());
		} catch (SQLException e) {
			System.out.println("Error listando ciudades: " + e.getMessage());
		}
		
		// Actualizar una ciudad
		try {
			City cityActualizar = new City();
			cityActualizar.setIdCity(1); // ID de una ciudad existente
			cityActualizar.setName("Kabul Updated");
			cityActualizar.setCountryCode("AFG");
			cityActualizar.setDistrict("Kabol");
			cityActualizar.setPopulation(1900000);
			
			int resultado = daoCity.actualizar(cityActualizar);
			System.out.println("\nCiudad actualizada: " + (resultado > 0 ? "Se ha actualizado correctamente" : "La actualización ha fallado"));
		} catch (SQLException e) {
			System.out.println("\nError actualizando ciudad: " + e.getMessage());
		}
		
		// Borrar una ciudad
		
		try {
			daoCity.borrar(4080);
			System.out.println("\nCiudad borrada");
		} catch (SQLException e) {
			System.out.println("\nError borrando ciudad: " + e.getMessage());
		}

	}

}
