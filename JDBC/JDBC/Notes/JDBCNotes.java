package Notes;

public class JDBCNotes {

//	 * ======================================================================================================
//			 * 1. JDBC DATABASE CLASSES & METHODS
//			 * ======================================================================================================
//			 * Name                 | Type      | Simple, Clear Definition
//			 * ---------------------|-----------|-------------------------------------------------------------------
//			 * DriverManager        | Class     | Finds and loads the right database driver for your JDBC URL.
//			 * getConnection()      | Method    | Logs into the database and opens a live communication line.
//			 * Connection           | Interface | The active session/bridge between your Java program and the database.
//			 * close()              | Method    | Shuts down an active Connection and releases database resources.
//			 * SQLException         | Class     | Error thrown whenever a database connection or SQL query fails.
//			 * prepareStatement()   | Method    | Sends a SQL template with ? placeholders to pre-compile.
//			 * PreparedStatement    | Interface | Holds the pre-compiled SQL query, ready for safe values.
//			 * setInt()             | Method    | Fills a ? placeholder in a PreparedStatement with an int value.
//			 * addBatch()           | Method    | Adds a filled-in query to a waiting queue in memory.
//			 * executeBatch()       | Method    | Fires the entire queued list of queries to the DB in one trip.
//			 *
//			 * ======================================================================================================
//			 * 2. CORE JAVA CLASSES, KEYWORDS & METHODS USED
//			 * ======================================================================================================
//			 * Name                   | Type    | Simple, Clear Definition
//			 * -----------------------|---------|-----------------------------------------------------------------
//			 * Class.forName()        | Method  | Dynamically loads a class (like the DB driver) into memory.
//			 * ClassNotFoundException | Class   | Error thrown if Java cannot find the driver .jar on classpath.
//			 * ArrayList              | Class   | Resizable list in memory holding reusable Connection objects.
//			 * add()                  | Method  | Appends a Connection object to the end of the ArrayList pool.
//			 * remove()               | Method  | Takes a Connection out of the ArrayList at a given index.
//			 * size()                 | Method  | Returns the count of Connection objects sitting in the pool.
//			 * isEmpty()              | Method  | Returns true when zero connections remain in the pool.
//			 * static { ... }         | Block   | Setup block that runs automatically once when the class loads.
//			 * printStackTrace()      | Method  | Prints the exact error message and line numbers of an exception.
//			 * ======================================================================================================
//			 */

}
