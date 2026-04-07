package MyPackages.UpdateJTable;


import java.util.List;
import connections.UsuarioDAO;
import model.Usuario;
import javax.swing.table.DefaultTableModel;


public class UsuarioTable {
    public UsuarioTable(DefaultTableModel model){
        UsuarioDAO dao = new UsuarioDAO();
        List<Usuario> LISTA = dao.read();
        if (LISTA != null) {
            model.setNumRows(0);
            for(Usuario u : LISTA) {
                model.addRow(new Object[] {
                    u.getNome(),
                    u.getCpf().replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4"),
                    u.getCargo()
                });
            }
        }
    }
}