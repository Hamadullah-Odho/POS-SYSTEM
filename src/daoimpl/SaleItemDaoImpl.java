package daoimpl;

import connection.DBConnection;
import dao.ProductDao;
import dao.SaleDao;
import dao.SaleItemDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Product;
import model.SaleItem;

public class SaleItemDaoImpl implements SaleItemDao{

    @Override
    public List<SaleItem> getSaleItems() {
        
        String query = "SELECT * FROM sale_item;";
        List<SaleItem> saleItems = new ArrayList<>();
        SaleDao saleDao = new SaleDaoImpl();
        ProductDao productDao = new ProductDaoImpl();
        try(Connection con = DBConnection.getConnection()){
            try(PreparedStatement ps = con.prepareStatement(query)){
                try(ResultSet rs = ps.executeQuery()){
                
                    while(rs.next()){
                       
                        SaleItem s = new SaleItem();
                        
                        s.setId(rs.getInt("sale_item_id"));
                        s.setSale(saleDao.getSaleById(rs.getInt("sale_id")));
                        s.setProduct(productDao.getProductById(rs.getInt("product_id")));
                        s.setQuantity(rs.getInt("quantity"));
                        s.setPurchasePrice(rs.getDouble("purchase_price"));
                        s.setsellPrice(rs.getDouble("sell_price"));
                        s.setSubTotal(rs.getDouble("subtotal"));
                        
                        saleItems.add(s);
                        
                    }
                }
            }
        
        }
        catch(SQLException e){
          e.printStackTrace();
        }
        
        return saleItems;
    }

    @Override
    public boolean AddSaleItem(List<SaleItem> sales) {
        ProductDao productDao = new ProductDaoImpl();
        String query = "INSERT INTO sale_item(sale_id,product_id,quantity,purchase_price,sell_price,subtotal)"
                + " VALUES(?,?,?,?,?,?);";
        int[] rowAffected = null;
        
        try(Connection con = DBConnection.getConnection()){
            try(PreparedStatement ps = con.prepareStatement(query)){
                
                for(SaleItem s : sales){
                
                    ps.setInt(1, s.getSale().getId());
                    ps.setInt(2, s.getProduct().getId());
                    ps.setInt(3, s.getQuantity());
                    ps.setDouble(4,s.getPurchasePrice());
                    ps.setDouble(5, s.getsellPrice());
                    ps.setDouble(6, s.getSubTotal());
                    productDao.updateStock(s.getProduct().getId(), s.getQuantity());
                    ps.addBatch();
                
                }
                rowAffected = ps.executeBatch();
                
            }
        
        }
        catch(SQLException e){
          e.printStackTrace();
        }
        return rowAffected.length > 0;
    }

    @Override
    public boolean getDailySaleItemReport(String currentDate) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean searchSaleItemByProduct(int ProductId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Product> getTopSellingProduct() {
   
        String query = "SELECT product_id, SUM(quantity) AS sold_quantity from sale_item GROUP BY product_id ORDER BY sold_quantity DESC LIMIT 25";
        List<Product> items = new ArrayList<>();
        ProductDao productDao = new ProductDaoImpl();
        
        try(Connection con = DBConnection.getConnection()){
            try(PreparedStatement ps = con.prepareStatement(query)){
                try(ResultSet rs = ps.executeQuery()){
                    
                    while(rs.next()){
                        
                        Product product = productDao.getProductById(rs.getInt("product_id"));
                        items.add(product);
                    }
                } 
            }
        
        }
        catch(SQLException e){
          e.printStackTrace();
        }
        return items;
    }
    
    
}
