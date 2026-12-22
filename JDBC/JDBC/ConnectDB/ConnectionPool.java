package ConnectDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;

class ConnectionPool {
	private static final int size = 5;
	static final int poolsize = size;
	public static ArrayList<Connection> pool = new ArrayList<Connection>();

	// Runs once when the class is loaded into memory
	static {
		System.out.println("Craeate Cnnection Pool");

		try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		for (int i = 1; i <= size; i++) {
			try {
				Connection con = DriverManager
						.getConnection("jdbc:postgresql://localhost:5432/DB?user=postgres&password=root");
				pool.add(con);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		System.out.println("Conn Pool Created");
	}

	public static Connection getConnectionObject() {
		if (!pool.isEmpty()) {
			return pool.remove(pool.size() - 1);
		} else {
			Connection con = null;

			try {
				con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/DB?user=postgres&password=root");
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return con;
		}

		// Return the connection back to the pool instead of closing it

	}

	public static void returnConnection(Connection con) {
		if (pool.size() < size) {
			pool.add(con);
		} else {
			try {
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}
}
