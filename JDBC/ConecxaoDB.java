import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConecxaoDB {

    private static final String URL_JDBC =
            "jdbc:sqlite:meu_banco_de_dados.db";

    public static Connection conexcao() {
        try {

            Class.forName("org.sqlite.JDBC");

            System.out.println("Driver SQLite carregado!");

            return DriverManager.getConnection(URL_JDBC);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}