package model.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection{
    private final static String url = "jdbc:postgresql://localhost:5432/ContactListDB";
    private final static String user = "postgres";
    private final static String password = "1111";

    public static Connection makeConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
