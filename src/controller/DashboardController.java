/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.ProductDao;
import dao.SaleDao;
import dao.SaleItemDao;
import daoimpl.ProductDaoImpl;
import daoimpl.SaleDaoImpl;
import daoimpl.SaleItemDaoImpl;
import java.util.List;
import javax.swing.JFrame;
import model.Product;
import model.Sale;
import model.SaleItem;
import session.CurrentSession;
import util.DateAndTimeUtil;
import view.AdminView;
import view.InventoryView;

/**
 *
 * @author ODHO
 */
public class DashboardController {
    
    AdminView adminView;
    SaleItemDao saleItemDao;
    SaleDao saleDao;
    ProductDao productDao;
    public DashboardController(){
        saleItemDao = new SaleItemDaoImpl();
        saleDao = new SaleDaoImpl();
        productDao = new ProductDaoImpl();
    }
    
    public DashboardController(AdminView adminView){
        this.adminView = adminView;
        saleItemDao = new SaleItemDaoImpl();
        saleDao = new SaleDaoImpl();
        productDao = new ProductDaoImpl();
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
    
    public void openInventory(JFrame frame){
    
        if(CurrentSession.getCurrentUser().getRole().equalsIgnoreCase("Admin")){
            new InventoryView().setVisible(true);
            frame.setVisible(false);
        }
        else{
            return;
        }
    }
    
    public void openReports(JFrame frame){
        
        if(CurrentSession.getCurrentUser().getRole().equalsIgnoreCase("Admin")){
            new InventoryView().setVisible(true);
            frame.setVisible(false);
        }
        else{
            return;
        }
    }
    
    public void openEmployees(JFrame frame){
        
        if(CurrentSession.getCurrentUser().getRole().equalsIgnoreCase("Admin")){
            new InventoryView().setVisible(true);
            frame.setVisible(false);
        }
        else{
            return;
        }
    }
    
    public void openReturnManagement(JFrame frame){
        
        if(CurrentSession.getCurrentUser().getRole().equalsIgnoreCase("Admin")){
            new InventoryView().setVisible(true);
            frame.setVisible(false);
        }
        else{
            return;
        }
    }
    
    
    public void showDashboardDetails(){
    
        // top selling items
        List<Product> topItems = saleItemDao.getTopSellingProduct();
        adminView.setTopSellingItems(topItems);
        
        // active sell
        // current sales
        List<Sale> sales = saleDao.getSales();
        double activeSell = 0;
        int currentSales = 0;
        for(Sale s : sales){
            
            if(s.getSaleDate().substring(0,10).equalsIgnoreCase(DateAndTimeUtil.getCurrentDate())){
                activeSell++;
                currentSales++;
            }
            
        }
        adminView.setCurrentSaleField(String.valueOf(currentSales));
        adminView.setActiveSellField(String.valueOf(activeSell));
        adminView.setTotalSaleField(String.valueOf(sales.size()));
        
        // itemsold field
        List<SaleItem> itemSold = saleItemDao.getSaleItems();
        int totalSold = 0;
        for(SaleItem s : itemSold){
            if(s.getSale().getSaleDate().substring(0,10).equalsIgnoreCase(DateAndTimeUtil.getCurrentDate())){
                totalSold++;
            }
        }
        adminView.setTotalItemField(String.valueOf(totalSold));
        
        showDashboardHelper();
    }
    
    public void showDashboardHelper(){
        
        // profit field
        
        List<SaleItem> items = saleItemDao.getSaleItems();
        double totalPurchasePrice = 0;
        double totalSalePrice = 0;
        double profit = 0;
        for(SaleItem s : items){
            
            if(s.getSale().getSaleDate().substring(0,10).equalsIgnoreCase(DateAndTimeUtil.getCurrentDate())){
                totalPurchasePrice += s.getPurchasePrice();
                totalSalePrice += s.getsellPrice();
            }
        }
        profit = totalSalePrice - totalPurchasePrice;
        adminView.setProfitField(String.valueOf(profit));
        
        // show low qty items
        List<Product> products = productDao.getProducts();
        int lowQtyProducts = 0;
        for(Product p : products){
            if(p.getQuantity() < 20){
                lowQtyProducts++;
            }
        }
        adminView.setLowQuantityField(String.valueOf(lowQtyProducts));
        
        
        
    }
    
}
