package Practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;

public class ConnectionPool {

	static ArrayList<Connection> pool = new ArrayList<Connection>();
	private static final int size = 5;

	static {
		System.out.println("Connection is Ready.");

		for (int i = 1; i <= size; i++) {
			try {
				Connection con = DriverManager
						.getConnection("jdbc:postgresql://localhost:5432/DB?user=postgres&password=root");
				pool.add(con);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	public static Connection getConnectionObject() {

		if (!pool.isEmpty()) {
			return pool.remove(pool.size() - 1);
		} else {
			Connection con = null;
			try {
				con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/DB?user=postgres&password=root");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return con;
		}

	}

	public static void returnConnectionObject(Connection con) {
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
