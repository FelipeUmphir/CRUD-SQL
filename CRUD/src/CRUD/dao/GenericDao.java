package CRUD.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GenericDao {

    private Connection c;

    public Connection getConnection() throws ClassNotFoundException, SQLException {

        String hostName = "localhost";
        String dbName = "ExemploCRUD";
        String user = "sa";
        String senha = "12345678";
        Class.forName("net.sourceforge.jtds.jdbc.Driver");
        c = DriverManager.getConnection(String.format(
            "jdbc:jtds:sqlserver://%s:1433;databaseName=%s", hostName, dbName), user, senha);

        return c;
    }
}