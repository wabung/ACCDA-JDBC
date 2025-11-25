package metodos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import conexion.Conexion;

public class Metodos {
	
	
	/**
	 * Método para obtener un fichero de texto como entrada y vuelque sus datos en las tablas Asignatura y Profesor.
	 * @param fichero El fichero usado para importar los datos.
	 */
    public void extraerDatosFichero(String fichero) {
        
        try (Connection conn = new Conexion().conectar()) {
            BufferedReader lector = new BufferedReader(new FileReader(fichero));
            conn.setAutoCommit(false);
            try {
                String linea;
                int idProfesorActual = -1;
                
                conn.commit();
                
                while ((linea = lector.readLine()) != null) {
                    String elemento = linea.trim();
                    
                    if (elemento.startsWith("Profesor")) {
                        
                        if (idProfesorActual != -1) {
                            conn.commit();
                            System.out.println("Transacción completada para profesor: " + idProfesorActual);
                        }
                    	
                        String[] registro = elemento.split(";");
                        
                        String dni = registro[1];
                        String nombre = registro[2];
                        String especialidad = registro[3];
                        String telefono = registro[4];
                        
                        String sqlProfesor = "INSERT INTO Profesor (DNI, Nombre, Especialidad, Telefono) VALUES (?, ?, ?, ?)";
                        PreparedStatement stmProfesor = conn.prepareStatement(sqlProfesor, PreparedStatement.RETURN_GENERATED_KEYS);
                        
                        stmProfesor.setString(1, dni);
                        stmProfesor.setString(2, nombre);
                        stmProfesor.setString(3, especialidad);
                        stmProfesor.setString(4, telefono);
                        
                        stmProfesor.executeUpdate();
                        
                        ResultSet rs = stmProfesor.getGeneratedKeys();
                        if (rs.next()) {
                            idProfesorActual = rs.getInt(1);
                            System.out.println("Profesor insertado: " + idProfesorActual);
                        }
                        
                        rs.close();
                        stmProfesor.close();
                        
                    } else if (elemento.startsWith("Asignatura")) {
                        String[] registro = elemento.split(";");
                        
                        String codAsignatura = registro[1];
                        String nombreAsignatura = registro[2];
                        
                        String sqlAsignatura = "INSERT INTO Asignatura (CodAsignatura, Nombre, IdProfesor) VALUES (?, ?, ?)";
                        PreparedStatement stmAsignatura = conn.prepareStatement(sqlAsignatura);
                        
                        stmAsignatura.setString(1, codAsignatura);
                        stmAsignatura.setString(2, nombreAsignatura);
                        stmAsignatura.setInt(3, idProfesorActual);
                        
                        stmAsignatura.executeUpdate();
                        System.out.println("Asignatura insertada: " + codAsignatura);
                        
                        stmAsignatura.close();
                    }
                }
                
                if (idProfesorActual != -1) {
                    conn.commit();
                    System.out.println("Transacción final completada para profesor: " + idProfesorActual);
                }
                lector.close();
                System.out.println("Importación completada.");
                
            } catch (Exception e) {
                conn.rollback();
                System.err.println("Error durante la importación. Rollback realizado.");
                e.printStackTrace();
            }
            
        } catch (Exception e) {
            System.err.println("Error de conexión o apertura de fichero.");
            e.printStackTrace();
        }
    }
}
