package ConnectDB;

import java.sql.Connection;

public class ProgramDriver {
	public static void main(String[] args) {
		// 1. Get a connection from the pool
		System.out.println("The Remaining Connections:" + ConnectionPool.pool.size());
		System.out.println("\nCreating The 1st Connection to data Base");
		Connection con1 = ConnectionPool.getConnectionObject();
		System.out.println(con1);
		System.out.println("\nThe Remaining Connections to be used :" + ConnectionPool.pool.size());
		System.out.println("Connections Being Used :" + (ConnectionPool.poolsize - ConnectionPool.pool.size()));

		System.out.println("\nCreating The 2nd Connection to data Base");
		Connection con2 = ConnectionPool.getConnectionObject();
		System.out.println(con2);

		System.out.println("Connections Being Used :" + (ConnectionPool.poolsize - ConnectionPool.pool.size()));

		System.out.println("\nCreating The 3rd Connection to data Base");

		Connection con3 = ConnectionPool.getConnectionObject();
		System.out.println(con3);
		System.out.println("Connections Being Used :" + (ConnectionPool.poolsize - ConnectionPool.pool.size()));

		System.out.println("\nCreating The 4th Connection to data Base");

		Connection con4 = ConnectionPool.getConnectionObject();
		System.out.println(con4);
		System.out.println("Connections Being Used :" + (ConnectionPool.poolsize - ConnectionPool.pool.size()));

		System.out.println("\nCreating The 5th Connection to data Base");

		Connection con5 = ConnectionPool.getConnectionObject();
		System.out.println(con5);
		System.out.println("Connections Being Used :" + (ConnectionPool.poolsize - ConnectionPool.pool.size()));

		System.out.println("\nCreating 6th Connection");
		Connection con6 = ConnectionPool.getConnectionObject();
		System.out.println(con6);
		System.out.println("Connections Being Used :" + (ConnectionPool.poolsize - ConnectionPool.pool.size()));

		ConnectionPool.returnConnection(con4);
		ConnectionPool.returnConnection(con3);
		ConnectionPool.returnConnection(con6);

		System.out.println("\nConnections Being Used :" + (ConnectionPool.poolsize - ConnectionPool.pool.size()));

	}
}
