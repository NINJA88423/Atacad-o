package MyPackages.UpdateJTable;


import java.util.List;
import connections.VendaDAO;
import connections.ClienteDAO;
import model.Venda;
import model.Cliente;
import javax.swing.table.DefaultTableModel;


public class VendaTable {
    public VendaTable(DefaultTableModel model){
        VendaDAO vendaDao = new VendaDAO();
        ClienteDAO clienteDao = new ClienteDAO();
        List<Venda> LISTA = vendaDao.read();
        if (LISTA != null) {
            model.setNumRows(0);
            for(Venda v : LISTA) {
                Cliente c = clienteDao.getCliente(v.getIdCliente());
                model.addRow(new Object[] {
                    c.getCpf(),
                    v.getDatahora(),
                    v.getTotal()
                });
            }
        }
    }
}