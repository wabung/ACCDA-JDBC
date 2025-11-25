package dao;

import java.sql.SQLException;
import java.util.List;

import modelos.Country;

public interface DaoCountry {
	int insertar(Country pais) throws SQLException;
	List<Country> mostrar() throws SQLException;
	int actualizar(Country pais) throws SQLException;
	void borrar(String code) throws SQLException;
}
