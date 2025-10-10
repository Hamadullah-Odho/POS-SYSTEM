package controller;

import dao.ProductDao;
import daoimpl.ProductDaoImpl;
import java.util.List;
import javax.swing.JFrame;
import model.Product;
import session.CurrentSession;
import view.AdminView;
import view.StaffView;
import view.PosView;

public class PosSystemController {
    
    private ProductDao productDao;
    private PosView posView;
    
    public PosSystemController(){}

    public PosSystemController(PosView posView){
        this.posView = posView;
        productDao = new ProductDaoImpl();
    }
    
    public void dashboard(JFrame frame){
    
        if(CurrentSession.getCurrentUser().getRole().equalsIgnoreCase("Admin")){
            new AdminView().setVisible(true);
            frame.setVisible(false);
        }
        else{
            new StaffView().setVisible(true);
            frame.setVisible(false);
        }
    }
    
    public void loadAllProductsToTable(){
        
        List<Product> products = productDao.getProducts();
        posView.getAllProducts(products);
    }
    
    
}


