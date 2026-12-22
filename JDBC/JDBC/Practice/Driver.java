package Practice;

import java.sql.Connection;

class Driver {

	public static void main(String[] args) {

		Connection con1 = ConnectionPool.getConnectionObject();
		System.out.println(con1);
		System.out.println("remining Connections " + ConnectionPool.pool.size());

		Connection con2 = ConnectionPool.getConnectionObject();
		System.out.println(con2);
		System.out.println("remining Connections " + ConnectionPool.pool.size());

		Connection con3 = ConnectionPool.getConnectionObject();
		System.out.println(con3);
		System.out.println("remining Connections " + ConnectionPool.pool.size());

		Connection con4 = ConnectionPool.getConnectionObject();
		System.out.println(con4);
		System.out.println("remining Connections " + ConnectionPool.pool.size());

		Connection con5 = ConnectionPool.getConnectionObject();
		System.out.println(con5);
		System.out.println("remining Connections " + ConnectionPool.pool.size());

		Connection con6 = ConnectionPool.getConnectionObject();
		System.out.println(con6);
		System.out.println("remining Connections " + ConnectionPool.pool.size());

		Connection con7 = ConnectionPool.getConnectionObject();
		System.out.println(con7);
		System.out.println("remining Connections " + ConnectionPool.pool.size());

		ConnectionPool.returnConnectionObject(con5);
		ConnectionPool.returnConnectionObject(con2);
		ConnectionPool.returnConnectionObject(con4);

		System.out.println("remining Connections " + ConnectionPool.pool.size());

	}

}
