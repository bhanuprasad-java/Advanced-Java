package CRUDOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteFromStudent {

	public static void main(String[] args) {

		String sql = "DELETE FROM \"Student\" WHERE id = ?";

		try (Scanner sc = new Scanner(System.in);
				Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/DB", "postgres", "root");
				PreparedStatement prsmt = con.prepareStatement(sql);) {

			System.out.println("no of Delete Students : ");
			int no = sc.nextInt();

			for (int i = 1; i <= no; i++) {
				System.out.println("Enter The Student ID to Delete :");
				int id = sc.nextInt();

				prsmt.setInt(1, id);

				prsmt.addBatch();
			}
			int[] rows = prsmt.executeBatch();

			System.out.println(rows.length + "Student Data Hasbeen Deleted From DataBase.");

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
