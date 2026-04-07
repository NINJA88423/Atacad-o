package MyPackages;
import javax.swing.JOptionPane;




public class JOPCreator {
    
    
    
    
    public void create(String comment) {
        
        
        // Sair?
        if (comment.equals("Sair?")) {
            String[] opcoes = {"sim", "não"};
            int opcao = JOptionPane.showOptionDialog(
                null, 
                "Tem certeza que quer sair do sistema de caixa?", 
                "", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.QUESTION_MESSAGE, 
                null, 
                opcoes, 
                opcoes[1]);
            if (opcao == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
        
        
    }
    
    
    
    
    public void create(String comment, String text) {
        
        
        //Message
        if (comment.equals("Message.Error")) {
            JOptionPane.showMessageDialog(
                null,
                text,
                "ERROR!", 
                JOptionPane.ERROR_MESSAGE);
        }
        if (comment.equals("Message.Warn")) {
            JOptionPane.showMessageDialog(
                null,
                text,
                "ERROR!", 
                JOptionPane.WARNING_MESSAGE);
        }
        if (comment.equals("Message.Info")) {
            JOptionPane.showMessageDialog(
                null,
                text,
                "ERROR!", 
                JOptionPane.INFORMATION_MESSAGE);
        }
        
        
    }
    
    
    
    
    public int createYesNo(String text) {
        
        
        String[] opcoes = {"Sim", "Não"};
        int num = JOptionPane.showOptionDialog(
            null, 
            text, 
            "", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.QUESTION_MESSAGE, 
            null, 
            opcoes, 
            opcoes[1]);
        return num;
        
        
    }
    
    
    
    
    public String createString(String comment) {
        
        
        String texto = "";
        
        
        //InserirDesconto
        if (comment.equals("InserirDesconto")) {
            while (true) {
                texto = JOptionPane.showInputDialog("Insere um valor em real para\nser descontado no desconto:");
                try {
                    if (!texto.matches("\\d{1,},\\d{2}|\\d{1,}.\\d{2}")) {
                        JOptionPane.showMessageDialog(
                            null,
                            "Coloque um valor válido",
                            "ERROR!", 
                            JOptionPane.WARNING_MESSAGE);
                    } else {break;}
                } catch(NullPointerException e) {
                    return "";
                }
            }
        }
        
        
        return texto;
        
        
    }
    
    
    
    
}