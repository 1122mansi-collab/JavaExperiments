package JavaExperiments;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class JDBCStudentUserInput {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/java_lab";
        String username = "root";
        String password = "12Nov112003))@";

        try (Scanner sc = new Scanner(System.in);
             Connection con = DriverManager.getConnection(url, username, password);
             Statement stmt = con.createStatement()) {

            System.out.println("Database connected successfully!");

            System.out.print("How many student records do you want to insert? ");
            int count = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            for (int i = 0; i < count; i++) {
                System.out.println("\n--- Enter Student " + (i + 1) + " ---");
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Name: ");
                String name = sc.nextLine().replace("'", "''");

                System.out.print("Course: ");
                String course = sc.nextLine().replace("'", "''");

                System.out.print("Marks: ");
                double marks = sc.nextDouble();
                sc.nextLine();

                String insertSql = "INSERT INTO Student (id, name, course, marks) VALUES ("
                        + id + ", '" + name + "', '" + course + "', " + marks + ")";

                int rows = stmt.executeUpdate(insertSql);
                System.out.println(rows + " record inserted.");
            }

            String selectSql = "SELECT id, name, course, marks FROM Student ORDER BY id";
            try (ResultSet rs = stmt.executeQuery(selectSql)) {
                System.out.println("\nAll Student Records in Database:");
                System.out.printf("%-6s %-18s %-14s %-6s%n", "ID", "Name", "Course", "Marks");
                System.out.println("--------------------------------------------------");

                while (rs.next()) {
                    System.out.printf("%-6d %-18s %-14s %-6.1f%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("course"),
                            rs.getDouble("marks"));
                }
            }

        } catch (SQLException e) {
            System.err.println("SQL error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}