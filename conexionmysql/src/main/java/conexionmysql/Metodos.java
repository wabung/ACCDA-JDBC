package conexionmysql;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;


public class Metodos {

	/**
	 * Crea un fichero txt de la tabla que escriba el usuario
	 * @param tabla
	 */
	   public static void escribirDatosConsulta(String tabla) {
           Connection conn = new Conexion().conectar();
	        try (

	            Statement stmt = conn.createStatement();
	            ResultSet rs = stmt.executeQuery("SELECT * FROM "+tabla);
	            BufferedWriter writer = new BufferedWriter(new FileWriter(tabla+".txt"))
	        ) {
	            ResultSetMetaData meta = rs.getMetaData();
	            int numCol = meta.getColumnCount();

	            while (rs.next()) {
	                for (int i = 1; i <= numCol; i++) {
	                    writer.write(rs.getString(i) + (i < numCol ? "\t" : ""));
	                }
	                writer.newLine();
	            }
	            System.out.println("Exportación completada a "+tabla+".txt");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
}
