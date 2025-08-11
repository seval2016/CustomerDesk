package core;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * @author seval
 */
public class Database {
    //singleton design patterns

    public static Database instance=null;
    private Connection conn;

    private final String DB_URL = "jdbc:mysql://localhost:3306/customers";
    private final String DB_USER = "root";
    private final String DB_PASS = "12345";


    private Database() {
        try {
            this.conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Connection getConn() {
        return conn;
    }

    public static Connection getInstance() {
        try {
            if (instance == null || instance.getConn().isClosed()) {
                instance = new Database();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return  instance.getConn();

    }

}
