import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {

    public static void main(String[] args) {

        String url =
                "jdbc:mysql://localhost:3306/bank_system";

        String username = "root";

        String password = "mysqlmanya@1011";

        try {
            Connection con =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );
            System.out.println(
                    "Database Connected Successfully"
            );
        }
        catch(Exception e) {
            System.out.println(e);

        }
    }
}