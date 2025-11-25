package dao;

import java.sql.SQLException;
import java.util.List;

import modelos.City;

public interface DaoCity {
	int insertar(City ciudad) throws SQLException;
	List<City> mostrar() throws SQLException;
	int actualizar(City ciudad) throws SQLException;
	void borrar(int id) throws SQLException;
}
