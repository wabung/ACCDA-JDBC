package mainApp;

import java.sql.CallableStatement;
import java.sql.Connection;

import conexion.Conexion;

public class MainApp {

	public static void main(String[] args) {
		try (Connection conn = Conexion.conectar(); 
			CallableStatement stmt = conn.prepareCall("CALL iva_nota(?);");) {
			// Establecer el valor IN
			stmt.setDouble(1, 2.1);

			// Ejecuta el procedimiento
			stmt.execute();

			System.out.println("Procedure ejecutado correctamente. Los productos se han actualizado.");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
