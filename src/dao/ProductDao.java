package dao;

import model.Product;
import java.util.List;

public interface ProductDao {

    public List<Product> getProducts();
    public boolean addProduct();
    public Product searchProductById(int id);
    public boolean updateProductByBarcode(Product p);
    
}
