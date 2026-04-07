package connections;





import model.Venda;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;


import java.util.List;
import java.util.ArrayList;

import MyPackages.JOPCreator;





public class VendaDAO {
    
    
    private Connection con = new connections.AtacadaoConnection().connect();;
    private PreparedStatement st;
    private ResultSet rs;
    
    private String slqCreate = "INSERT INTO venda (id_cliente, datahora, total) VALUES (?, ?, ?) ";
    private String sqlRead = "SELECT * FROM venda";
    private String sqlDelete = "DELETE FROM venda WHERE id = ?";
    
    
    public void create(Venda venda) {
        try {
            st = con.prepareStatement(slqCreate);
            st.setInt(1, venda.getIdCliente());
            st.setTimestamp(2, Timestamp.valueOf(venda.getDatahora()));
            st.setFloat(3, venda.getTotal());
            st.executeUpdate();
            st.close();
        } catch (SQLException e) {
            new JOPCreator().create("Message.Error", "Não foi possível se conectar com o banco de dados!");
        }
    }
    
    
    public List<Venda> read() {
        try {
            List<Venda> VENDAS = new ArrayList<Venda>();
            st = con.prepareStatement(sqlRead);
            rs = st.executeQuery();
            while (rs.next()) {
                Venda venda = new Venda(
                    rs.getInt("id"),
                    rs.getInt("id_cliente"),
                    rs.getTimestamp("datahora").toLocalDateTime(),
                    rs.getFloat("total"));
                VENDAS.add(venda);
            }
            rs.close();
            st.close();
            return VENDAS;
        } catch (SQLException e) {
            new JOPCreator().create("Message.Error", "Não foi possível se conectar com o banco de dados!");
            System.out.println(e);
            return null;
        }
    }
    public List<Venda> read(String IntervaloTime) {
        try {
            List<Venda> VENDAS = new ArrayList<Venda>();
            st = con.prepareStatement(sqlRead);
            rs = st.executeQuery();
            while (rs.next()) {
                Venda venda = new Venda(
                    rs.getInt("id"),
                    rs.getInt("id_cliente"),
                    rs.getTimestamp("datahora").toLocalDateTime(),
                    rs.getFloat("total"));
                VENDAS.add(venda);
            }
            rs.close();
            st.close();
            return VENDAS;
        } catch (SQLException e) {
            new JOPCreator().create("Message.Error", "Não foi possível se conectar com o banco de dados!");
            System.out.println(e);
            return null;
        }
    }
    
    
    public void delete(int id) {
        try {
            st = con.prepareStatement(sqlDelete);
            st.setInt(1, id);
            st.executeUpdate();
            st.close();
        } catch (SQLException e) {
            new JOPCreator().create("Message.Error", "Não foi possível se conectar com o banco de dados!");
        }
    }
    
    
}