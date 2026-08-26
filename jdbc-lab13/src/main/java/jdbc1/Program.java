package jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Program {

	public static void main(String[] args) {

		new MSSQLExample().read();
	}
}

class MSSQLExample {

	public void read() {

		String url = "jdbc:sqlserver://localhost\\SQLEXPRESS:1433;" + "databaseName=qastore;" + "encrypt=true;"
				+ "trustServerCertificate=true;" + "user=bob;" + "password=password123";

		StringBuilder out = new StringBuilder();

		try (Connection conn = DriverManager.getConnection(url)) {
			
//			String query = "SELECT * FROM sale";
//			String query = "SELECT emp_no, description FROM sale WHERE emp_no = 60";
//			String query = "SELECT emp_no, description FROM sale WHERE emp_no = 60 ORDER BY description";


			String sql = "SELECT company_no, company_name, post_code, county " + "FROM company "
					+ "WHERE county=? AND post_code LIKE ?";

			PreparedStatement ps = conn.prepareStatement(sql);

			ps.setString(1, "London");
			ps.setString(2, "N%");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				int id = rs.getInt(1);
				String name = rs.getString(2);

				out.append(String.format("No: %-7d| Company name: %-25s|\n", id, name));
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		System.out.println(out.toString());
	}
}