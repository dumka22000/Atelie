import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Database {

    private static final String URL =
            "jdbc:mysql://localhost:3306/atelie?useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

   
    public static boolean testConnection() {
        try (Connection c = getConnection()) {
            System.out.println("Подключение к базе atelie установлено");
            return true;
        } catch (SQLException e) {
            System.out.println("Ошибка подключения: " + e.getMessage());
            return false;
        }
    }
}
