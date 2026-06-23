package in.kce.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    public static Connection getConnection() {

        try {

            Class.forName("oracle.jdbc.OracleDriver");

            String url = "jdbc:oracle:thin:@//localhost:1521/orclpdb";
            String user = "karthika";
            String pass = "karthika123";

            Connection connection =
                    DriverManager.getConnection(url, user, pass);

            return connection;

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println(e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}