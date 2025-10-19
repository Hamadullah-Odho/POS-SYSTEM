package daoimpl;

import connection.DBConnection;
import dao.ProductDao;
import dao.SaleItemDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import model.SaleItem;

public class SaleItemDaoImpl implements SaleItemDao{

    @Override
    public List<SaleItem> getSaleItems() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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
                    ps.setDouble(6, s.getPurchasePrice());
                    ps.addBatch();
                    productDao.updateStock(s.getProduct().getId(), s.getQuantity());
                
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
    
}
