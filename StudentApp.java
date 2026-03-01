import java.sql.*;
import java.util.*;

public class StudentApp {

    static void updateStudent(Scanner sc) {
    try {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new Name: ");
        String name = sc.nextLine();

        System.out.print("Enter new Age: ");
        int age = sc.nextInt();

        Connection con = DBConnection.getConnection();

        String sql = "UPDATE students SET name = ?, age = ? WHERE id = ?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, name);
        pst.setInt(2, age);
        pst.setInt(3, id);

        int rows = pst.executeUpdate();

        if (rows > 0) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
static void deleteStudent(Scanner sc) {
    try {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM students WHERE id = ?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setInt(1, id);

        int rows = pst.executeUpdate();

        if (rows > 0) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent(sc);
                    break;
                case 4:
                    updateStudent(sc);
                    break;
                case 5:
                    deleteStudent(sc);
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);

        sc.close();
    }

   static void addStudent(Scanner sc) {
    try {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, age);

        ps.executeUpdate();

        System.out.println("Student added successfully to database!");

        con.close();

    } catch (Exception e) {
        System.out.println("Error inserting student!");
        e.printStackTrace();
    }
}
    static void viewStudents() {
    try {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        String sql = "SELECT * FROM students";
        ResultSet rs = st.executeQuery(sql);

        System.out.println("\nID\tName\tAge");

        boolean empty = true;

        while (rs.next()) {
            empty = false;
            System.out.println(
                rs.getInt("id") + "\t" +
                rs.getString("name") + "\t" +
                rs.getInt("age")
            );
        }

        if (empty) {
            System.out.println("No students found.");
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    static void searchStudent(Scanner sc) {
    try {
        System.out.print("Enter Student ID to search: ");
        int searchId = sc.nextInt();

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM students WHERE id = ?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setInt(1, searchId);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            System.out.println("\nStudent Found:");
            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Age: " + rs.getInt("age"));
        } else {
            System.out.println("Student not found!");
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}