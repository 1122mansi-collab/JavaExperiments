
package JavaExperiments;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class JDBCLab39To49Suite {

    private static final String URL = "jdbc:mysql://localhost:3306/java_lab";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "12Nov112003))@";

    static class Student {
        private final int id;
        private final String name;
        private final String course;
        private final double marks;

        Student(int id, String name, String course, double marks) {
            this.id = id;
            this.name = name;
            this.course = course;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return String.format("ID: %d | Name: %s | Course: %s | Marks: %.1f", id, name, course, marks);
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in);
             Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {

            System.out.println("Connected to java_lab successfully.");
            ensureAccountTable(con);

            while (true) {
                System.out.println("\n=== JDBC Lab 39-49 Menu ===");
                System.out.println("1. Add Student (Create)");
                System.out.println("2. Display All Students into ArrayList (Read & Object Mapping)");
                System.out.println("3. Search Student by ID");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Show ResultSetMetaData & DatabaseMetaData");
                System.out.println("7. Transaction Demo: Transfer Balance (Commit / Rollback)");
                System.out.println("8. Exit");
                System.out.print("Choose an option: ");

                int choice = sc.nextInt();
                sc.nextLine();

                try {
                    switch (choice) {
                        case 1 -> addStudent(con, sc);
                        case 2 -> displayStudentsAsList(con);
                        case 3 -> searchStudentById(con, sc);
                        case 4 -> updateStudent(con, sc);
                        case 5 -> deleteStudent(con, sc);
                        case 6 -> showMetadata(con);
                        case 7 -> transferBalanceTransaction(con, sc);
                        case 8 -> {
                            System.out.println("Exiting...");
                            return;
                        }
                        default -> System.out.println("Invalid option. Try 1-8.");
                    }
                } catch (SQLException e) {
                    printSqlExceptionDetails(e);
                }
            }

        } catch (SQLException e) {
            printSqlExceptionDetails(e);
        }
    }

    private static void ensureAccountTable(Connection con) throws SQLException {
        String createSql = """
                CREATE TABLE IF NOT EXISTS StudentAccount (
                    account_id INT PRIMARY KEY,
                    holder_name VARCHAR(50),
                    balance DOUBLE
                )
                """;
        String seedSql = """
                INSERT IGNORE INTO StudentAccount (account_id, holder_name, balance) VALUES
                (10, 'Mansi', 5000.0),
                (20, 'Rahul', 2000.0)
                """;
        try (Statement st = con.createStatement()) {
            st.executeUpdate(createSql);
            st.executeUpdate(seedSql);
        }
    }

    private static void addStudent(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        String sql = "INSERT INTO Student (id, name, course, marks) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, course);
            ps.setDouble(4, marks);
            int rows = ps.executeUpdate();
            System.out.println(rows + " student record added.");
        }
    }

    private static void displayStudentsAsList(Connection con) throws SQLException {
        String sql = "SELECT id, name, course, marks FROM Student ORDER BY id";
        List<Student> students = new ArrayList<>();

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getDouble("marks")
                );
                students.add(s);
            }
        }

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n--- Mapped Student ArrayList (" + students.size() + " records) ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void searchStudentById(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID to search: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sql = "SELECT id, name, course, marks FROM Student WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student s = new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("course"),
                            rs.getDouble("marks")
                    );
                    System.out.println("Found: " + s);
                } else {
                    System.out.println("No student found with ID " + id);
                }
            }
        }
    }

    private static void updateStudent(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter New Course: ");
        String course = sc.nextLine();
        System.out.print("Enter New Marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        String sql = "UPDATE Student SET course = ?, marks = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, course);
            ps.setDouble(2, marks);
            ps.setInt(3, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " record(s) updated.");
        }
    }

    private static void deleteStudent(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sql = "DELETE FROM Student WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " record(s) deleted.");
        }
    }

    private static void showMetadata(Connection con) throws SQLException {
        DatabaseMetaData dbmd = con.getMetaData();
        System.out.println("\n--- DatabaseMetaData ---");
        System.out.println("Product Name: " + dbmd.getDatabaseProductName());
        System.out.println("Product Version: " + dbmd.getDatabaseProductVersion());
        System.out.println("Driver Name: " + dbmd.getDriverName());
        System.out.println("Driver Version: " + dbmd.getDriverVersion());

        String sql = "SELECT id, name, course, marks FROM Student";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            ResultSetMetaData rsmd = rs.getMetaData();
            int colCount = rsmd.getColumnCount();
            System.out.println("\n--- ResultSetMetaData (Student) ---");
            System.out.println("Column Count: " + colCount);
            for (int i = 1; i <= colCount; i++) {
                System.out.printf("Col %d: %s | Type: %s | Table: %s%n",
                        i,
                        rsmd.getColumnName(i),
                        rsmd.getColumnTypeName(i),
                        rsmd.getTableName(i));
            }
        }
    }

    private static void transferBalanceTransaction(Connection con, Scanner sc) throws SQLException {
        System.out.print("From Account ID (e.g., 10): ");
        int fromId = sc.nextInt();
        System.out.print("To Account ID (e.g., 20): ");
        int toId = sc.nextInt();
        System.out.print("Amount to transfer: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        String debitSql = "UPDATE StudentAccount SET balance = balance - ? WHERE account_id = ? AND balance >= ?";
        String creditSql = "UPDATE StudentAccount SET balance = balance + ? WHERE account_id = ?";

        boolean previousAutoCommit = con.getAutoCommit();
        con.setAutoCommit(false);

        try (PreparedStatement debitPs = con.prepareStatement(debitSql);
             PreparedStatement creditPs = con.prepareStatement(creditSql)) {

            debitPs.setDouble(1, amount);
            debitPs.setInt(2, fromId);
            debitPs.setDouble(3, amount);
            int debited = debitPs.executeUpdate();

            if (debited == 0) {
                throw new SQLException("Insufficient balance or invalid source account ID: " + fromId);
            }

            creditPs.setDouble(1, amount);
            creditPs.setInt(2, toId);
            int credited = creditPs.executeUpdate();

            if (credited == 0) {
                throw new SQLException("Invalid destination account ID: " + toId);
            }

            con.commit();
            System.out.println("Transaction committed successfully!");

        } catch (SQLException e) {
            try {
                con.rollback();
                System.out.println("Transaction rolled back.");
            } catch (SQLException rollbackEx) {
                printSqlExceptionDetails(rollbackEx);
            }
            throw e;
        } finally {
            con.setAutoCommit(previousAutoCommit);
        }
    }

    private static void printSqlExceptionDetails(SQLException e) {
        System.err.println("\n--- SQLException Details ---");
        System.err.println("Message   : " + e.getMessage());
        System.err.println("SQLState  : " + e.getSQLState());
        System.err.println("Error Code: " + e.getErrorCode());
    }
}