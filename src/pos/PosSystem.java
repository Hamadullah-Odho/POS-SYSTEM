package pos;

import com.formdev.flatlaf.FlatDarkLaf;
import java.awt.Color;
import java.awt.Insets;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import view.LoginView;
import view.PosView;

public class PosSystem {

    public static void main(String[] args)throws UnsupportedLookAndFeelException {
    
        UIManager.setLookAndFeel(new FlatDarkLaf());
        
        UIManager.put("Component.background", Color.WHITE);
        UIManager.put("PasswordField.background", Color.WHITE);
        UIManager.put("TextField.background", Color.WHITE);
        UIManager.put("Component.arc", 15);
        UIManager.put("TextComponent.arc", 15);
        UIManager.put("TextField.selectionBackground", new Color(153,51,255));
        UIManager.put("TextField.margin", new Insets(0,10,0,10));
        UIManager.put("PasswordField.margin", new Insets(0,10,0,10));
        UIManager.put("JLabel.margin", new Insets(0,5,0,5));
        
        UIManager.put("Button.background", Color.WHITE);
        UIManager.put("Button.foreground", Color.BLACK);
        UIManager.put("Button.arc", 15);
        UIManager.put("Button.margin", new Insets(0, 15, 0, 15));
        
        UIManager.put("Button.hoverBackground",new Color(153,51,255));
        UIManager.put("Button.PressedBackground",new Color(153,0,153));
        new PosView().setVisible(true);
        

        
        
    }
}
