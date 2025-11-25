package mainApp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Iterator;

import conexion.Conexion;

public class MainApp {

	public static void main(String[] args) {
		//Conectar a la base de datos
		Connection conn = new Conexion().conectar();
		
		//Declarar sentencia SQL
		String sql = "INSERT INTO categorias (id, categoria, descripcion) " +
	             "VALUES(?, ?, ?)";

		PreparedStatement stmt;
		try {
			//Preparar la sentencia
			stmt = conn.prepareStatement(sql);
			
			conn.setAutoCommit(false);
			
			//Ajusto cuantos lotes de sentencia voy a usar
			int lotesSentencias = 5;
			
			//Bucle de 20 inserts
			for (int i=0; i<20; i++) {
				stmt.setInt(1, (400+i));
				stmt.setString(2, ("categoria"+i));
				stmt.setString(3, ("descripcion"+i));
				
				//Agregar el lote
				stmt.addBatch();
				
				//Se ejecuta por cada 4 sentencias, acaba en un total de 5 lotes
				if ((i + 1) % lotesSentencias == 0) {
					//Registramos el resultado
	                int[] count = stmt.executeBatch();
	                
	                //Comprobar si hay error en los resultados
	                for (int result : count) {
	                	//Hacer rollback si hay error
	                    if (result == PreparedStatement.EXECUTE_FAILED) {
	                        conn.rollback();
	                        System.out.println("Error en una consulta del lote " + ((i + 1) / lotesSentencias));
	                        return;
	                    }
	                }
	                System.out.println("Lote " + ((i + 1) / lotesSentencias) + " ejecutado correctamente");
	            }
			}

			//Commit para registrar los cambios
			conn.commit();
			System.out.println("Se han introducido todos los lotes");

		} catch (Exception e) {
			//Hacer rollback si hay error
			try {
				conn.rollback()	;
				System.out.println("Hubo en error en las consultas. Rollback realizado.");
			} catch (SQLException e2) {
				e2.printStackTrace();
			}
			e.printStackTrace();
		}
	}

}
