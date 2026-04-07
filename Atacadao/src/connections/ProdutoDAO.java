package connections;





import model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.List;
import java.util.ArrayList;

import MyPackages.JOPCreator;





public class ProdutoDAO {
    
    
    private Connection con = new connections.AtacadaoConnection().connect();;
    private PreparedStatement st;
    private ResultSet rs;
    
    private String slqCreate = "INSERT INTO produto (codigo, nome, marca, preco, isKG) VALUES (?, ?, ?, ?, ?) ";
    private String sqlRead = "SELECT * FROM produto";
    private String sqlDelete = "DELETE FROM produto WHERE codigo = ?";
    
    
    public void create(Produto produto) {
        try {
            st = con.prepareStatement(sqlRead + " WHERE codigo = ?");
            st.setString(1, produto.getCodigo());
            rs = st.executeQuery();
            if (!rs.next()) {
                st = this.con.prepareStatement(slqCreate);
                st.setString(1, produto.getCodigo());
                st.setString(2, produto.getNome());
                st.setString(3, produto.getMarca()); // pode dar erro
                st.setFloat(4, produto.getPreco());
                st.setBoolean(5, produto.getIsKG());
                st.executeUpdate();
                new JOPCreator().create("Message.Info", "Produto cadastrado com sucesso. O código gerado é: \'" + produto.getCodigo() + "\'");
            } else {
                new JOPCreator().create("Message.Warn", "Já existe um produto com o mesmo código");
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            new JOPCreator().create("Message.Error", "Não foi possível se conectar com o banco de dados!");
        }
    }
    
    
    public List<Produto> read() {
        try {
            List<Produto> PRODUTOS = new ArrayList<Produto>();
            st = con.prepareStatement(sqlRead);
            rs = st.executeQuery();
            while (rs.next()) {
                Produto produto = new Produto(
                    rs.getInt("id"),
                    rs.getString("codigo"),
                    rs.getString("nome"),
                    rs.getString("marca"),
                    rs.getBoolean("IsKG"),
                    rs.getFloat("preco"));
                PRODUTOS.add(produto);
            }
            rs.close();
            st.close();
            return PRODUTOS;
        } catch (SQLException e) {
            new JOPCreator().create("Message.Error", "Não foi possível se conectar com o banco de dados!");
            System.out.println(e);
            return null;
        }
    }
    
    
    public void delete(String codigo) {
        try {
            st = con.prepareStatement(sqlDelete);
            st.setString(1, codigo);
            st.executeUpdate();
            st.close();
        } catch (SQLException e) {
            new JOPCreator().create("Message.Error", "Não foi possível se conectar com o banco de dados!");
        }
    }
    
    
}