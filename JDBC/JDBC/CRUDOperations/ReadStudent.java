package CRUDOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReadStudent {
	public static void main(String[] args) {
		String sql = "SELECT * FROM \"Student\" ORDER BY id ASC";
		
		//	ResultSet : Type of the variable — an interface.
		//  .executeQuery : The method that sends the SQL to the database and runs it, returning the result rows.
		try( Connection con = DBConnect.getConnection();
			 PreparedStatement pstmt = con.prepareStatement(sql);
			 ResultSet rs = pstmt.executeQuery()) {
			
			System.out.println("ID | Name | Age | Marks ");
			System.out.println("-------------------------");
			
			while(rs.next()) {  // move to next row, stop at end
				int id = rs.getInt("id");
				String name = rs.getString("name");
				int age = rs.getInt("age");
				double marks = rs.getDouble("marks");
				
				System.out.println(id+ " | "+name+" | "+age+" | "+marks);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
