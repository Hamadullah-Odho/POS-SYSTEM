package dao;

import model.Product;
import java.util.List;

public interface ProductDao {

    public List<Product> getProducts();
    public boolean addProduct(Product p);
    public Product getProductById(int id);
    public Product getProductByBarcode(String barcode);
    public Product getProductByName(String name);
    public boolean updateProductByBarcode(Product p);
    public void updateStock(int productId , int quantity);
    
    
}
