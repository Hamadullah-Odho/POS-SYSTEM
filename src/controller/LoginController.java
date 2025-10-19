package controller;

import model.User;
import dao.UserDao;
import daoimpl.UserDaoImpl;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import session.CurrentSession;
import view.AdminView;
import view.LoginView;
import view.PosView;

public class LoginController {
    
    private UserDao userdao;
    private JFrame loginView;
    private JFrame currentFrame;
    
    public LoginController(){}
    public LoginController(JFrame loginView){
        userdao = new UserDaoImpl();
        this.loginView = loginView;
    }
    public LoginController(JFrame loginView ,JFrame currentFrame){
        userdao = new UserDaoImpl();
        this.loginView = loginView;
        this.currentFrame = currentFrame;
    }
    
    public boolean login(String username , String password){
            
        User user = userdao.searchUserByName(username);
        
        if(user != null && user.getPassword().equals(password)){
            CurrentSession.setCurrentUser(user);
            
            if(user.getRole().equalsIgnoreCase("Admin")){
                new AdminView().setVisible(true);
                loginView.setVisible(false);
            }
            else{
                new PosView().setVisible(true);
                loginView.setVisible(false);
            }
            return true;
        }
        
        else{
            JOptionPane.showMessageDialog(null, "Enter Correct Crenditials");
        }
        return false;
    }
    
    public void logout(String selectedItem){
        
        if(selectedItem.equalsIgnoreCase("Logout")){
            int choice = JOptionPane.showConfirmDialog(null, "Are you Sure you want to logout?",
                "LOGOUT", JOptionPane.YES_NO_OPTION , JOptionPane.QUESTION_MESSAGE);

            if(choice == JOptionPane.YES_OPTION){
                CurrentSession.setCurrentUser(null);
                loginView.setVisible(true);
                currentFrame.dispose();
            }
            else{
                return;
            }
        }
    }
    
    
}
