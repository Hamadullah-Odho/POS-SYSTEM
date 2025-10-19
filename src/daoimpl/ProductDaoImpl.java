package daoimpl;

import connection.DBConnection;
import dao.CategoryDao;
import model.Category;
import model.Product;
import dao.ProductDao;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDaoImpl implements ProductDao {

    @Override
    public List<Product> getProducts() {
        
        String query = "Select * From Products";
        List<Product> products = new ArrayList<>();
        CategoryDao categoryDao = new CategoryDaoImpl();
        
        try(Connection con = DBConnection.getConnection()){
            try(PreparedStatement ps = con.prepareStatement(query)){
                try(ResultSet rs = ps.executeQuery()){
                    
                    while(rs.next()){
                        Product product = new Product();
                        Category category = categoryDao.getCategoryById(rs.getInt("category_id"));
                        
                        product.setId(rs.getInt("product_id"));
                        product.setName(rs.getString("name"));
                        product.setBarcode(rs.getString("barcode"));
                        product.setCreateDate(rs.getString("created_at")); 
                        product.setPurchasePrice(rs.getDouble("purchase_price"));
                        product.setSellPrice(rs.getDouble("selling_price"));
                        product.setQuantity(rs.getInt("quantity"));
                        product.setCategory(category);
                        
                        products.add(product);             
                    }
                }
            }
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return products;
    }

    @Override
    public boolean addProduct(Product p) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


    @Override
    public boolean updateProductByBarcode(Product p) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Product getProductById(int id) {
        String query = "Select * From Products WHERE product_id = ?";
        Product product = null;
        CategoryDao categoryDao = new CategoryDaoImpl();
        
        try(Connection con = DBConnection.getConnection()){
            try(PreparedStatement ps = con.prepareStatement(query)){
                ps.setInt(1, id);
                try(ResultSet rs = ps.executeQuery()){
                    
                    if(rs.next()){
                        product = new Product();
                        Category category = categoryDao.getCategoryById(rs.getInt("category_id"));
                        
                        product.setId(rs.getInt("product_id"));
                        product.setName(rs.getString("name"));
                        product.setBarcode(rs.getString("barcode"));
                        product.setCreateDate(rs.getString("created_at"));    
                        product.setPurchasePrice(rs.getDouble("purchase_price"));
                        product.setSellPrice(rs.getDouble("selling_price"));
                        product.setQuantity(rs.getInt("quantity"));
                        product.setCategory(category);
                    }
                }
            }
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return product;
    }
    
    @Override
    public Product getProductByBarcode(String barcode) {
        String query = "Select * From Products WHERE barcode LIKE ?";
        Product product = null;
        CategoryDao categoryDao = new CategoryDaoImpl();
        
        try(Connection con = DBConnection.getConnection()){
            try(PreparedStatement ps = con.prepareStatement(query)){
                ps.setString(1, barcode);
                try(ResultSet rs = ps.executeQuery()){
                    
                    if(rs.next()){
                        product = new Product();
                        Category category = categoryDao.getCategoryById(rs.getInt("category_id"));
                        
                        product.setId(rs.getInt("product_id"));
                        product.setName(rs.getString("name"));
                        product.setBarcode(rs.getString("barcode"));
                        product.setCreateDate(rs.getString("created_at"));    
                        product.setPurchasePrice(rs.getDouble("purchase_price"));
                        product.setSellPrice(rs.getDouble("selling_price"));
                        product.setQuantity(rs.getInt("quantity"));
                        product.setCategory(category);
                    }
                }
            }
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return product;
    }

    @Override
    public void updateStock(int productId, int quantity) {
        String query = "UPDATE products SET quantity = quantity - ? WHERE product_id = ? ;";
        
        try(Connection con = DBConnection.getConnection()){
            try(PreparedStatement ps = con.prepareStatement(query)){
                ps.setInt(1, quantity);
                ps.setInt(2, productId);
                ps.executeUpdate();
            }
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
        
    
    }

    @Override
    public Product getProductByName(String name) {
        String query = "Select * From Products WHERE name = ?";
        Product product = null;
        CategoryDao categoryDao = new CategoryDaoImpl();
        
        try(Connection con = DBConnection.getConnection()){
            try(PreparedStatement ps = con.prepareStatement(query)){
                ps.setString(1, name);
                try(ResultSet rs = ps.executeQuery()){
                    
                    if(rs.next()){
                        product = new Product();
                        Category category = categoryDao.getCategoryById(rs.getInt("category_id"));
                        
                        product.setId(rs.getInt("product_id"));
                        product.setName(rs.getString("name"));
                        product.setBarcode(rs.getString("barcode"));
                        product.setCreateDate(rs.getString("created_at"));    
                        product.setPurchasePrice(rs.getDouble("purchase_price"));
                        product.setSellPrice(rs.getDouble("selling_price"));
                        product.setQuantity(rs.getInt("quantity"));
                        product.setCategory(category);
                    }
                }
            }
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return product;
    }
    
    
    
}
