package controller;

import dao.ProductDao;
import daoimpl.ProductDaoImpl;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import model.Product;
import session.CurrentSession;
import view.AdminView;
import view.PosView;

public class PosSystemController {
    
    private ProductDao productDao;
    private List<Product> products;
    private PosView posView;
    
    public PosSystemController(){}

    public PosSystemController(PosView posView){
        this.posView = posView;
        productDao = new ProductDaoImpl();
        products = productDao.getProducts();
    }
    
    public void dashboard(JFrame frame){
    
        if(CurrentSession.getCurrentUser().getRole().equalsIgnoreCase("Admin")){
            new AdminView().setVisible(true);
            frame.setVisible(false);
        }
        else{
            return;
        }
    }
    
    public void loadAllProductsToTable(){
        
        List<Product> products = productDao.getProducts();
        posView.getAllProducts(products);
    }
    
    public List<Product> searchProduct(String search){
    
        List<Product> foundProducts = new ArrayList<>();
        for(Product p : products){
            if(p.getBarcode().startsWith(search.toLowerCase()) || p.getName().toLowerCase().contains(search.toLowerCase())){
                foundProducts.add(p);
            }
        }
        return foundProducts;
    }
    
    public void addProductToBill(Object[] row){
        posView.addToBill(row);
    }
    
    public void addProductToPosFields(Product product){
        
        posView.setBarcodeField(product.getBarcode());
        posView.setProductBoxItem(product.getName());
        posView.setSellField(String.valueOf(product.getSellPrice()));
        posView.setTotalField(String.valueOf(product.getSellPrice()));
        posView.setStockField(String.valueOf(product.getQuantity()));
    }
    
    public void clearFields(){
        
        posView.setBarcodeField("");
        posView.setName("");
        posView.setStockField("");
        posView.setSellField("");
        posView.setTotalField("");
        posView.setTotalBillField("");
        posView.setItemsField("");
        posView.setDiscountField("");
        posView.setProductBoxEmpty();
    
    }
    
    public void removeProductFromBill(int row){
    
        int choice = JOptionPane.showConfirmDialog(null, "Remove Selected Item?","Remove Confimation"
                ,JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
        
        if(choice == JOptionPane.YES_OPTION){
            posView.removeItemFromBill(row);
            
        }
        else{return;}
    }
       
    
}


