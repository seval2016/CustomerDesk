import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * @author seval
 */
public class app {
    public static void main(String[] args) {

        try {
            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/customerdesk", "root", ""

            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
