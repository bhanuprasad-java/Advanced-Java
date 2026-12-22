package CRUDOperations;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
	static String url = "jdbc:postgresql://localhost:5432/DB";
	static String user = "postgres";
	static String password = "root";
	
//	Connection is an interface from the java.sql package. ⁠ It represents an active session (or session link) between your Java application and the database. ⁠ Through a Connection object you can:
//
//		Create Statement / PreparedStatement objects to execute SQL ⁠
//		Manage transactions (commit(), rollback(), setAutoCommit()) ⁠
//		Retrieve database metadata
//		Close the connection (close()) 
	
//	getConnection() is a static method on the DriverManager class. ⁠ 
//	It's the factory method that establishes the physical connection to the database. ⁠ When you call:
	
//	DriverManager is a class in the java.sql package that acts as the central registry and dispatcher for JDBC drivers.
//	⁠ It maintains a list of all available (loaded) JDBC drivers and matches your connection URL to the right one. ⁠
	
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url, user, password);
	}
}


