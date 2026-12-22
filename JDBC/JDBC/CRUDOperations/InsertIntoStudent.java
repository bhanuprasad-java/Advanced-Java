package CRUDOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertIntoStudent {
	public static void main(String[] args) {
//		Becuse in Student "S" is Capital we will need to use Quotes unless postgresql will convert into small letters.
//		/ we use this slash to tell to the java the comming Quotes are not the Ending Quotes.
		String sql = "INSERT INTO \"Student\" (id, name, age, marks) VALUES (?, ?, ?, ?)";

		// String name = "hello"; // name is of type String
		// int age = 25; // age is of type int
		// Connection con = ...; // con is of type Connection

		// PreparedSatement : Type of the variable — an interface

		try (Scanner sc = new Scanner(System.in);
				Connection con = DBConnect.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql)) {

			int rows = 0;

			System.out.println("Enter the no Students data to be Enterd :");
			int no = sc.nextInt();

			for (int i = 1; i <= no; i++) {

				System.out.println("Enter Student ID :");
				int id = sc.nextInt();

				System.out.println("Enter Student Name :");
				String name = sc.next();

				System.out.println("Enter Student Age :");
				int age = sc.nextInt();

				System.out.println("Enter Marks :");
				double marks = sc.nextDouble();

				pstmt.setInt(1, id);
				pstmt.setString(2, name);
				pstmt.setInt(3, age);
				pstmt.setDouble(4, marks);

				rows += pstmt.executeUpdate();
			}
			System.out.println(rows + " student recor inserted Secessfully...");

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}