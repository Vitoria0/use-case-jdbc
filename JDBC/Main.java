import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try(Connection conexao = ConecxaoDB.conexcao()) {
            ProdutoDAO pd = new ProdutoDAO(conexao);

            Produto nvp = new Produto("teste", 1, 1.5, "ativo");
            pd.inserir(nvp);
            List<Produto> produtos = pd.listarProdutos();
            System.out.println(produtos);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
