package MyPackages;




import javax.swing.JButton;

import java.util.List;




public class CadastroMetodo {
    
    
    private JButton botaoCadastrar;
    
    
    private String RegraNome = "^[A-Za-zÀ-ÿ ]{3,}$";
    private String RegraCpf = "\\d{11}";
    private String RegraTelefone = "\\d{9}|\\d{11}";
    
    private String RegraLogin = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
    private String RegraSenha = "\\w{8,20}";
    
    private String RegraNomeProduto = "^.+$";
    private String RegraPreco = "\\d{1,},\\d{2}|\\d{1,}.\\d{2}";
    
    
    public CadastroMetodo(JButton botaoCadastrar) {
        this.botaoCadastrar = botaoCadastrar;
    }
    
    
    public void CadastroCliente(String nome, String cpf, String telefone) {
        if (nome.matches(RegraNome) && cpf.matches(RegraCpf) && telefone.matches(RegraTelefone)) {
            botaoCadastrar.setEnabled(true);
        } else {
            botaoCadastrar.setEnabled(false);
        }
    }
    
    
    public void CadastroUsuario(String nome, String cpf, String telefone, String login, String senha) {
        if (nome.matches(RegraNome) && cpf.matches(RegraCpf) && telefone.matches(RegraTelefone) && login.matches(RegraLogin) && senha.matches(RegraSenha)) {
            botaoCadastrar.setEnabled(true);
        } else {
            botaoCadastrar.setEnabled(false);
        }
    }
    
    
    public void CadastroProduto(String nome, String preco) {
        if (nome.matches(RegraNomeProduto) && preco.matches(RegraPreco)) {
            botaoCadastrar.setEnabled(true);
        } else {
            botaoCadastrar.setEnabled(false);
        }
    }
    
    
    public void EntraUsuario(String login, String senha) {
        if (login.matches(RegraLogin) && senha.matches(RegraSenha)) {
            botaoCadastrar.setEnabled(true);
        } else {
            botaoCadastrar.setEnabled(false);
        }
    }
    
    
}