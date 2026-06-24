import org.jetbrains.annotations.NotNull;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    private final Connection CONEXCAO_DB;

    public ProdutoDAO(Connection conecxao){
        this.CONEXCAO_DB = conecxao;
    }

    public void inserir(@NotNull Produto produto){
        String sqlquery = "INSERT into produtos (nome_produto, quantidade, preco, status) VALUES (?,?,?,?)";
        try(PreparedStatement bd = CONEXCAO_DB.prepareStatement(sqlquery)){
            bd.setString(1, produto.getNome());
            bd.setInt(2, produto.getQuantidade());
            bd.setDouble(3, produto.getPreco());
            bd.setString(4, produto.getStatus());
            bd.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void atualizar(@NotNull Produto produto) {
        String sqlQuery =
                "UPDATE produtos " +
                        "SET nome_produto = ?, " +
                        "    quantidade = ?, " +
                        "    preco = ?, " +
                        "    status = ? " +
                        "WHERE id_produto = ?";

        try (PreparedStatement bd = CONEXCAO_DB.prepareStatement(sqlQuery)) {

            bd.setString(1, produto.getNome());
            bd.setInt(2, produto.getQuantidade());
            bd.setDouble(3, produto.getPreco());
            bd.setString(4, produto.getStatus());
            bd.setInt(5, produto.getId());

            int linhasAfetadas = bd.executeUpdate();

            System.out.println("Linhas atualizadas: " + linhasAfetadas);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deletarTodos(){
        String sqlQuery = "DELETE from produtos";
        try (PreparedStatement bd = CONEXCAO_DB.prepareStatement(sqlQuery)) {
            bd.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void excluir(@NotNull int id){
        String sqlquery = "DELETE into produtos WHERE id_produto = ?";
        try(PreparedStatement bd = CONEXCAO_DB.prepareStatement(sqlquery)){
            bd.setInt(2, id);
            bd.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Produto consultarPorId(@NotNull int id){
        String sqlquery = "SELECT into produtos WHERE id_produto = ?";
        try(PreparedStatement bd = CONEXCAO_DB.prepareStatement(sqlquery); ResultSet rs = bd.executeQuery()) {
            bd.setInt(1,id);
            if(rs.next()){
                Produto produto = new Produto();
                produto.setId(rs.getInt("id_produto"));
                produto.setNome(rs.getString("nome_produto"));
                produto.setQuantidade(rs.getInt("quantidade"));
                produto.setPreco(rs.getDouble("preco"));
                produto.setStatus(rs.getString("status"));
                return produto;
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Produto> listarProdutos(){
        List<Produto> produtos = new ArrayList<>();
        String sqlQuery = "SELECT * FROM produtos";
        try(PreparedStatement bd = CONEXCAO_DB.prepareStatement(sqlQuery); ResultSet rs = bd.executeQuery()) {
            while (rs.next()) {
                Produto produto = new Produto();
                produto.setId(rs.getInt("id_produto"));
                produto.setNome(rs.getString("nome_produto"));
                produto.setQuantidade(rs.getInt("quantidade"));
                produto.setPreco(rs.getDouble("preco"));
                produto.setStatus(rs.getString("status"));
                produtos.add(produto);
            }
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return produtos;
    }

}
