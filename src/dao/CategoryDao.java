package dao;

import model.Category;
import java.util.List;

public interface CategoryDao {

    public List<Category> getCategories();
    public boolean addCategory(Category c);
    public Category getCategoryById(int id);
}
