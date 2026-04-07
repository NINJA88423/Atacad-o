package MyPackages.UpdateJTable;


import java.util.List;
import connections.ClienteDAO;
import model.Cliente;
import javax.swing.table.DefaultTableModel;


public class ClienteTable {
    public ClienteTable(DefaultTableModel model){
        ClienteDAO dao = new ClienteDAO();
        List<Cliente> CLIENTES = dao.read();
        if (CLIENTES != null) {
            model.setNumRows(0);
            for(Cliente c : CLIENTES) {
                model.addRow(new Object[] {
                    c.getNome(),
                    c.getCpf().replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4"),
                    c.getTelefone().replaceAll("(\\d{2})(\\d{5})(\\d{4})", "$1 $2-$3"),
                });
            }
        }
    }
}