package dao;

import model.Product;
import java.util.List;

public interface ProductDao {

    public List<Product> getProducts();
    public boolean addProduct();
    public Product getProductById(int id);
    public Product getProductByBarcode(String barcode);
    public boolean updateProductByBarcode(Product p);
    
}
