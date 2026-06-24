import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CriadorTabela {
    public static void main(String[] args) {
        try(
                Connection conexao = ConecxaoDB.conexcao();
                Statement stmt = conexao.createStatement()
        ) {
            String comandoSql = "CREATE TABLE produtos(" + "id_produto INTEGER PRIMARY KEY," + "nome_produto TEXT NOT NULL, " + "quantidade INTERGER, " + "preco REAL," + "status TEXT" + ")";
            System.out.println(comandoSql);
            stmt.execute(comandoSql);
            System.out.println("Criado com sucesso");
        } catch (SQLException e)
        {
            e.printStackTrace(); throw new RuntimeException(e);
        }
    }
}
