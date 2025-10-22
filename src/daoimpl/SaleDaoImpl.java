package daoimpl;

import connection.DBConnection;
import dao.SaleDao;
import dao.UserDao;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.Sale;
import java.sql.Statement;
import model.User;

public class SaleDaoImpl implements SaleDao {

    @Override
    public List<Sale> getSales() {
       
        String query = "SELECT * FROM sales;";
        List<Sale> sales = new ArrayList<>();
        
        try(Connection con = DBConnection.getConnection()){
            try(PreparedStatement ps = con.prepareStatement(query)){
                try(ResultSet rs = ps.executeQuery()){
                
                    while(rs.next()){
                       
                        Sale sale = new Sale();
                        sale.setId(rs.getInt("sale_id"));
                        sale.setUser(new UserDaoImpl().searchUserById(rs.getInt("user_id")));
                        sale.setPaymentType(rs.getString("payment_type"));
                        sale.setTotalAmount(rs.getDouble("total_amount"));
                        sale.setSaleDate(rs.getString("sale_date"));
                        
                        sales.add(sale);
                        
                    }
                }
            }
        
        }
        catch(SQLException e){
          e.printStackTrace();
        }
        
        return sales;
    }

    @Override
    public int addSale(Sale s) {
        String query = "INSERT INTO sales(user_id,total_amount,payment_type) VALUES (?,?,?)";
        int rowAffected = 0;
        int generatedKey = 0;
        try(Connection con = DBConnection.getConnection()){
            try(PreparedStatement ps = con.prepareStatement(query,Statement.RETURN_GENERATED_KEYS)){
                
                ps.setInt(1, s.getUser().getId());
                ps.setDouble(2, s.getTotalAmount());
                ps.setString(3, s.getPaymentType());
                rowAffected += ps.executeUpdate();
                
                if(rowAffected > 0){
                    try(ResultSet rs = ps.getGeneratedKeys()){
                        
                        if(rs.next()){
                            generatedKey = rs.getInt(1);
                        }
                    }
                }
            }
        
        }
        catch(SQLException e){
          e.printStackTrace();
        }
        return generatedKey;
    }
    

    @Override
    public List<Sale> getDailySale(String currentDate) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Sale getSaleByUser(String user) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Sale getSaleById(int saleId) {
        
        String query = "SELECT * FROM sales WHERE sale_id = ?;";
        Sale sale = null ;
                        
        try(Connection con = DBConnection.getConnection()){
            try(PreparedStatement ps = con.prepareStatement(query)){
                ps.setInt(1, saleId);
                try(ResultSet rs = ps.executeQuery()){
                
                    while(rs.next()){
                        sale = new Sale();
                        sale.setId(rs.getInt("sale_id"));
                        sale.setUser(new UserDaoImpl().searchUserById(rs.getInt("user_id")));
                        sale.setPaymentType(rs.getString("payment_type"));
                        sale.setTotalAmount(rs.getDouble("total_amount"));
                        sale.setSaleDate(rs.getString("sale_date"));
                        
                        
                    }
                }
            }
        
        }
        catch(SQLException e){
          e.printStackTrace();
        }
        
        return sale;
    }
    
}
