package JavaExperiments;

import java.sql.*;

public class JDBCStudentExample {

	public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_lab";
        String username = "root";
        String password = "12Nov112003))@";

        try {
            // Establish connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database connected successfully!");

            // Create Statement
            try (con;
                 Statement stmt = con.createStatement()) {

                // Insert records
                String insert = "INSERT INTO Student VALUES " +
                    "(1, 'Mansi', 'CSE AIML', 92.5), " +
                    "(2, 'Rahul', 'CSE', 85.0), " +
                    "(3, 'Priya', 'IT', 90.0)";

                int rows = stmt.executeUpdate(insert);

                System.out.println(rows + " records inserted.");

                // Fetch records
                String select = "SELECT * FROM Student";

                try (ResultSet rs = stmt.executeQuery(select)) {

                    System.out.println("\nStudent Records:");

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("id") + " " +
                            rs.getString("name") + " " +
                            rs.getString("course") + " " +
                            rs.getDouble("marks")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}