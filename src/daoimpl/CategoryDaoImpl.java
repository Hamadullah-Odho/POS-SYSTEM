package daoimpl;

import PosSystem.connection.DBConnection;
import dao.CategoryDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import model.Category;

public class CategoryDaoImpl implements CategoryDao{

    @Override
    public List<Category> getCategories() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean addCategory(Category c) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Category getCategoryById(int id) {
        String query = "Select * From Categories Where category_id = ?";
        Category category = null;
                
           try(Connection con = DBConnection.getConnection()){
            try(PreparedStatement ps = con.prepareStatement(query)){
                ps.setInt(1, id);
                try(ResultSet rs = ps.executeQuery()){
                    
                    if(rs.next()){
                        category = new Category();
                        category.setId(rs.getInt("category_id"));
                        category.setName(rs.getString("category_name"));
                    }
                }
            }
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }     
        return category;
    }
    
    
}
