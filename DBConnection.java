import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;
        try {
            // 👇 THIS LINE IS THE KEY FIX
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db",
                "root",
                "Root@2026"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}