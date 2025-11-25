package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexion.Conexion;
import modelos.City;

public class DaoCityImpl implements DaoCity{

	private static DaoCityImpl instancia;
	
	static {
		instancia = new DaoCityImpl();
	}
	
	private DaoCityImpl() {
		
	}
	
	
	public static DaoCityImpl getInstancia() {
		return instancia;
	}



	@Override
	public int insertar(City ciudad) throws SQLException {
		
		String sql = "INSERT INTO city (ID, Name, CountryCode, District, Population) VALUES (?, ?, ?, ?, ?);";
		int result;
		
		try(Connection conn = Conexion.conectar();
			PreparedStatement pstm = conn.prepareStatement(sql)){
			
			pstm.setInt(1, ciudad.getIdCity());
			pstm.setString(2, ciudad.getName());
			pstm.setString(3, ciudad.getCountryCode());
			pstm.setString(4, ciudad.getDistrict());
			pstm.setFloat(5, ciudad.getPopulation());
			
			result = pstm.executeUpdate();
		}
		
		
		return result;
	}

	@Override
	public List<City> mostrar() throws SQLException {
		String sql = "SELECT * FROM city";
		
		List<City> result = new ArrayList<>();
		
		try(Connection conn = Conexion.conectar();
			PreparedStatement pstm = conn.prepareStatement(sql);
			ResultSet rs = pstm.executeQuery()){
			
			City ciudad;
			
			while(rs.next()) {
				ciudad = new City();
				ciudad.setIdCity(rs.getInt("id"));
				ciudad.setName(rs.getString("name"));
				ciudad.setCountryCode(rs.getString("countryCode"));
				ciudad.setDistrict(rs.getString("district"));
				ciudad.setPopulation(rs.getInt("population"));
				
				result.add(ciudad);
			}
		}
		
		return result;
	}

	@Override
	public int actualizar(City ciudad) throws SQLException {
		String sql = "UPDATE city SET Name=?, CountryCode=?, District=?, Population=? WHERE ID=?;";
		int result;
		
		try(Connection conn = Conexion.conectar();
				PreparedStatement pstm = conn.prepareStatement(sql)){
				
				pstm.setString(1, ciudad.getName());
				pstm.setString(2, ciudad.getCountryCode());
				pstm.setString(3, ciudad.getDistrict());
				pstm.setInt(4, ciudad.getPopulation());
				pstm.setInt(5, ciudad.getIdCity());
				
				result = pstm.executeUpdate();
			}
		
		return result;
	}

	@Override
	public void borrar(int id) throws SQLException {
		String sql = "DELETE FROM city WHERE ID=?;";
		
		try(Connection conn = Conexion.conectar();
				PreparedStatement pstm = conn.prepareStatement(sql)){
				

				pstm.setInt(1, id);
				
				pstm.executeUpdate();
			}
		
		
	}

}
