package controller;

import dao.ProductDao;
import dao.SaleDao;
import dao.SaleItemDao;
import daoimpl.ProductDaoImpl;
import daoimpl.SaleDaoImpl;
import daoimpl.SaleItemDaoImpl;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Product;
import model.Sale;
import model.SaleItem;
import model.User;
import session.CurrentSession;
import util.DateAndTimeUtil;
import util.ReceiptPrinter;
import view.AdminView;
import view.PosView;

public class PosSystemController {
    
    private ProductDao productDao;
    private SaleDao saleDao;
    private SaleItemDao saleItemDao;
    private List<Product> products;
    private PosView posView;
    
    public PosSystemController(){}

    public PosSystemController(PosView posView){
        this.posView = posView;
        productDao = new ProductDaoImpl();
        saleDao = new SaleDaoImpl();
        saleItemDao = new SaleItemDaoImpl();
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
    
    // not used 
    public void loadAllProductsToTable(){
        
        products = productDao.getProducts();
        posView.getAllProducts(products);
    }
    
    public List<Product> searchProducts(String search){
        
        products = productDao.getProducts();
        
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
        posView.setSearchField("");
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
    
    
    public void completeSale(){
           
        Sale sale = new Sale();
        
        if(posView.getTotalBill() <= 0) {
            JOptionPane.showMessageDialog(null, "Cart is Empty", "Cart Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        User currentUser = CurrentSession.getCurrentUser();
        sale.setPaymentType(posView.getPaymentType());
        sale.setTotalAmount(posView.getTotalBill());
        sale.setUser(currentUser);
        
        
        int saleId = saleDao.addSale(sale);
        if(saleId > 0){
            sale = saleDao.getSaleById(saleId);
            completeSaleItem(posView.getCartTable(), sale);
        }
        else{
            JOptionPane.showMessageDialog(null, "Failed To Complete Sale", "Sale Error", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public void completeSaleItem(DefaultTableModel cartTable, Sale s){
    
        List<SaleItem> cartItems = new ArrayList<>();
        
        for(int i = 0 ; i < cartTable.getRowCount() ; i++){
            
            Product product = new Product();
            product = productDao.getProductByName(String.valueOf(cartTable.getValueAt(i, 0)));
            double sellPrice = product.getSellPrice();
            double purchasePrice = product.getPurchasePrice();
            int quantity = Integer.parseInt(String.valueOf(cartTable.getValueAt(i, 1)));
            double subTotal = Double.parseDouble(String.valueOf(cartTable.getValueAt(i, 3)));
            
            SaleItem saleItem = new SaleItem();
            saleItem.setSale(s);
            saleItem.setProduct(product);
            saleItem.setsellPrice(sellPrice);
            saleItem.setPurchasePrice(purchasePrice);
            saleItem.setQuantity(quantity);
            saleItem.setSubTotal(subTotal);
   
            cartItems.add(saleItem);
        }
        
        boolean success = saleItemDao.AddSaleItem(cartItems);
     
        if(success){
            printReceipt(cartItems);
        }
        else{
            JOptionPane.showMessageDialog(null, "Failed To Complete Sale", "Sale Item Error", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public void printReceipt(List<SaleItem> cartItems){
           
        int printChoice = JOptionPane.showConfirmDialog(null,"Print Receipt?", "Receipt Confirmation",
                JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
        
        if(printChoice == JOptionPane.YES_OPTION){
            
            String username = CurrentSession.getCurrentUser().getName();
            String dateAndTime = DateAndTimeUtil.getCurrentDate() + " | " + DateAndTimeUtil.getCurrentTime();
            
            PrinterJob job = PrinterJob.getPrinterJob();
            
            job.setPrintable(new ReceiptPrinter(cartItems , username, dateAndTime));
        
            if (job.printDialog()) {
                try {
                    job.print();
                } catch (PrinterException ex) {
                    ex.printStackTrace();
                }
                finally{
                    JOptionPane.showMessageDialog(null, "Sale Completed SuccessFully");
                    posView.emptyCartTable();
                    clearFields();
                }
            }
            
        }
        else{
            JOptionPane.showMessageDialog(null,"Sale Completed SuccessFully");
            posView.emptyCartTable();
        }
        
    }
}


