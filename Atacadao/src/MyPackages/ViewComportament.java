package MyPackages;

import java.awt.Frame;
import javax.swing.JFrame;





public class ViewComportament {
    
    
    public void Create(JFrame oldFrame, JFrame newFrame) {
        
        newFrame.setVisible(true);
        newFrame.setLocationRelativeTo(null);
        oldFrame.setEnabled(false);
        
        newFrame.setDefaultCloseOperation(newFrame.DISPOSE_ON_CLOSE);
        
        newFrame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                oldFrame.setState(Frame.NORMAL);
                oldFrame.setEnabled(true);
                oldFrame.requestFocus(); 
            }
        });
        
    }
    
    
    public void Change(JFrame oldFrame, JFrame newFrame) {
        
        newFrame.setVisible(true);
        newFrame.setLocationRelativeTo(null);
        oldFrame.dispose();
        
    }
    
    
}