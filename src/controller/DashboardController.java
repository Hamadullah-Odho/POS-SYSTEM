/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.SaleItemDao;
import daoimpl.SaleItemDaoImpl;
import java.util.List;
import javax.swing.JFrame;
import model.Product;
import session.CurrentSession;
import view.AdminView;
import view.InventoryView;

/**
 *
 * @author ODHO
 */
public class DashboardController {
    
    AdminView adminView;
    SaleItemDao saleItemDao;
    public DashboardController(){
        saleItemDao = new SaleItemDaoImpl();
    }
    
    public DashboardController(AdminView adminView){
        this.adminView = adminView;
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
    
    
    public void showTopSellItems(){
    
        List<Product> topItems = saleItemDao.getTopSellingProduct();
        adminView.setTopSellingItems(topItems);
    }
    
}
