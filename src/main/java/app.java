import core.Helper;
import view.LoginUI;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * @author seval
 */
public class app {
    public static void main(String[] args) {

        Helper.setTheme();
        LoginUI login = new LoginUI();

    }
}
