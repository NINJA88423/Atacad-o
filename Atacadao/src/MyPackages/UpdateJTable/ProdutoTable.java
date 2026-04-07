package MyPackages.UpdateJTable;


import java.util.List;
import connections.ProdutoDAO;
import model.Produto;
import javax.swing.table.DefaultTableModel;


public class ProdutoTable {
    public ProdutoTable(DefaultTableModel model){
        ProdutoDAO dao = new ProdutoDAO();
        List<Produto> LISTA = dao.read();
        if (LISTA != null) {
            model.setNumRows(0);
            for(Produto p : LISTA) {
                String txt = "";
                if (p.getIsKG()) {txt = "sim";}
                model.addRow(new Object[] {
                    p.getCodigo(),
                    p.getNome(),
                    p.getMarca(),
                    p.getPreco(),
                    txt
                });
            }
        }
    }
}