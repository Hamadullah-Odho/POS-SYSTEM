package controller;

import dao.ProductDao;
import daoimpl.ProductDaoImpl;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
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
    
    public List<Product> searchProducts(String search){
    
        List<Product> foundProducts = new ArrayList<>();
        for(Product p : products){
            if(p.getBarcode().startsWith(search.toLowerCase()) || 
               p.getName().toLowerCase().contains(search.toLowerCase())){
               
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
        posView.setTotalBillField("0");
        posView.setItemsField("0");
        posView.setDiscountField("0");
        posView.setQtyField("1");
        posView.setTotalQtyField("0");
        posView.setDiscountField("0");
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
    
    public void getProductByBarcode(String barcode){
    
        Product product = productDao.getProductByBarcode(barcode);
        
        if(product == null) {
            clearFields();
            posView.setBarcodeField(barcode);
            return;
        }
        addProductToPosFields(product);
        
    }
    
    public void BillSystemDetails(DefaultTableModel productTable){
        
        int qty = 0;
        double totalAmount = 0;
        int items = 0;
        double discount = 0;
        
        for(int i = 0 ; i < productTable.getRowCount() ; i++){ 
            items += 1;
            qty += Integer.parseInt(String.valueOf(productTable.getValueAt(i,1))); 
            totalAmount += Double.parseDouble(String.valueOf(productTable.getValueAt(i, 3)));
            
        }
       
        
        Object[] details = {
            items,
            qty,
            discount,
            totalAmount
        };
        
        posView.setBillSystem(details);
        
    }
    
    
}


