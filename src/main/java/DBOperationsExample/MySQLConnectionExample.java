package DBOperationsExample;

import java.sql.*;

public class MySQLConnectionExample
{
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        // Class.forName("com.mysql.cj.jdbc.Driver");
        /* Loading class `com.mysql.jdbc.Driver'. This is deprecated.
        The new driver class is `com.mysql.cj.jdbc.Driver'.
         The driver is automatically registered via the SPI and manual loading of the driver class is generally unnecessary.

         jdbc:<database-type>://<host>:<port>/<database-name>
         */

        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/example");
        Statement statement = connection.createStatement();

        ResultSet resultSet = statement.executeQuery("Select * FROM sample");

        while (resultSet.next())
        {
            System.out.println(resultSet.getInt("id"));
            System.out.println(resultSet.getString("Name"));
        }

    }
}
