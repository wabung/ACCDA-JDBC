package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexion.Conexion;
import modelos.Country;

public class DaoCountryImpl implements DaoCountry{

	private static DaoCountryImpl instancia;
	
	static {
		instancia = new DaoCountryImpl();
	}
	
	private DaoCountryImpl() {
		
	}
	
	
	public static DaoCountryImpl getInstancia() {
		return instancia;
	}

	@Override
	public List<Country> mostrar() throws SQLException {
		String sql = "SELECT * FROM country";
		
		List<Country> result = new ArrayList<>();
		
		try(Connection conn = Conexion.conectar();
			PreparedStatement pstm = conn.prepareStatement(sql);
			ResultSet rs = pstm.executeQuery()){
			
			Country pais;
			
			while(rs.next()) {
				pais = new Country();
				pais.setCountryCode(rs.getString("Code"));
				pais.setName(rs.getString("Name"));
				pais.setContinent(rs.getString("Continent"));
				pais.setRegion(rs.getString("Region"));
				pais.setSurfaceArea(rs.getDouble("SurfaceArea"));
				pais.setIndepYear(rs.getInt("IndepYear"));
				pais.setPopulation(rs.getInt("Population"));
				pais.setLifeExpectancy(rs.getDouble("LifeExpectancy"));
				pais.setGnp(rs.getDouble("GNP"));
				pais.setGnpOld(rs.getDouble("GNPOld"));
				pais.setLocalName(rs.getString("LocalName"));
				pais.setGovernmentForm(rs.getString("GovernmentForm"));
				pais.setHeadOfState(rs.getString("HeadOfState"));
				pais.setCapital(rs.getInt("Capital"));
				pais.setCode2(rs.getString("Code2"));
				
				result.add(pais);
			}
		}
		return result;
	}



	@Override
	public void borrar(String code) throws SQLException {
		String sql = "DELETE FROM country WHERE Code=?;";
		
		try(Connection conn = Conexion.conectar();
				PreparedStatement pstm = conn.prepareStatement(sql)){

				pstm.setString(1, code);
				
				pstm.executeUpdate();
			}
		
		
	}


	@Override
	public int insertar(Country pais) throws SQLException {
		String sql = "INSERT INTO country (Code, Name, Continent, Region, SurfaceArea, IndepYear, Population, "
				+ "LifeExpectancy, GNP, GNPOld, LocalName, GovernmentForm, HeadOfState, Capital, "
				+ "Code2) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";
		int result;
		
		try(Connection conn = Conexion.conectar();
			PreparedStatement pstm = conn.prepareStatement(sql)){
			
			pstm.setString(1, pais.getCountryCode());
			pstm.setString(2, pais.getName());
			pstm.setString(3, pais.getContinent());
			pstm.setString(4, pais.getRegion());
			pstm.setDouble(5, pais.getSurfaceArea());
			pstm.setInt(6, pais.getIndepYear());
			pstm.setInt(7, pais.getPopulation());
			pstm.setDouble(8, pais.getLifeExpectancy());
			pstm.setDouble(9, pais.getGnp());
			pstm.setDouble(10, pais.getGnpOld());
			pstm.setString(11, pais.getLocalName());
			pstm.setString(12, pais.getGovernmentForm());
			pstm.setString(13, pais.getHeadOfState());
			pstm.setInt(14, pais.getCapital());
			pstm.setString(15, pais.getCode2());
			
			result = pstm.executeUpdate();
		}
		
		
		return result;
		
	}


	@Override
	public int actualizar(Country pais) throws SQLException {
		String sql = "UPDATE country SET Name=?, Continent=?, Region=?, SurfaceArea=?, IndepYear=?, Population=?, "
				+ "LifeExpectancy=?, GNP=?, GNPOld=?, LocalName=?, GovernmentForm=?, HeadOfState=?, Capital=?, "
				+ "Code2=? WHERE Code=?;";
		int result;
		
		try(Connection conn = Conexion.conectar();
			PreparedStatement pstm = conn.prepareStatement(sql)){
			
			pstm.setString(1, pais.getName());
			pstm.setString(2, pais.getContinent());
			pstm.setString(3, pais.getRegion());
			pstm.setDouble(4, pais.getSurfaceArea());
			pstm.setInt(5, pais.getIndepYear());
			pstm.setInt(6, pais.getPopulation());
			pstm.setDouble(7, pais.getLifeExpectancy());
			pstm.setDouble(8, pais.getGnp());
			pstm.setDouble(9, pais.getGnpOld());
			pstm.setString(10, pais.getLocalName());
			pstm.setString(11, pais.getGovernmentForm());
			pstm.setString(12, pais.getHeadOfState());
			pstm.setInt(13, pais.getCapital());
			pstm.setString(14, pais.getCode2());
			pstm.setString(15, pais.getCountryCode());
			
			result = pstm.executeUpdate();
		}
		
		
		return result;
	}
	
	

}
