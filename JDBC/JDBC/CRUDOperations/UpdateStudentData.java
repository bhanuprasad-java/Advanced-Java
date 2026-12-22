package CRUDOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateStudentData {

	public static void main(String[] args) {

		String url = "jdbc:postgresql://localhost:5432/DB";
		String user = "postgres";
		String password = "root";

		try (Scanner sc = new Scanner(System.in); Connection con = DriverManager.getConnection(url, user, password)) {

			System.out.println("Enter the Student ID to update:");
			int id = sc.nextInt();

			System.out.println("Enter 1 for Name update\nEnter 2 for Age update\nEnter 3 for Marks update");
			int choice = sc.nextInt();

			String sql = "";

			switch (choice) {
			case 1:
				sql = "UPDATE public.\"Student\" SET name = ? WHERE id = ?";
				System.out.println("Enter new Name:");
				sc.nextLine(); // Consume leftover newline from nextInt()
				String name = sc.nextLine();

				try (PreparedStatement prsmt = con.prepareStatement(sql)) {
					prsmt.setString(1, name);
					prsmt.setInt(2, id);
					printResult(prsmt.executeUpdate(), id);
				}
				break;

			case 2:
				sql = "UPDATE public.\"Student\" SET age = ? WHERE id = ?";
				System.out.println("Enter new Age:");
				int age = sc.nextInt();

				try (PreparedStatement prsmt = con.prepareStatement(sql)) {
					prsmt.setInt(1, age);
					prsmt.setInt(2, id);
					printResult(prsmt.executeUpdate(), id);
				}
				break;

			case 3:
				sql = "UPDATE public.\"Student\" SET marks = ? WHERE id = ?";
				System.out.println("Enter new Marks:");
				double marks = sc.nextDouble(); // Change to setInt if marks is an integer column

				try (PreparedStatement prsmt = con.prepareStatement(sql)) {
					prsmt.setDouble(1, marks);
					prsmt.setInt(2, id);
					printResult(prsmt.executeUpdate(), id);
				}
				break;

			default:
				System.out.println("Invalid choice! Please select 1, 2, or 3.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// Helper method to avoid repeating the result check in every case
	private static void printResult(int rows, int id) {
		if (rows > 0) {
			System.out.println("Student ID " + id + " updated successfully!");
		} else {
			System.out.println("No student found with ID: " + id);
		}
	}
}
