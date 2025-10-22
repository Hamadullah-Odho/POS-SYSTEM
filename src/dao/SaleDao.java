package dao;

import model.Sale;
import java.util.List;

public interface SaleDao {
    
    public List<Sale> getSales();
    public int addSale(Sale s);
    public List<Sale> getDailySale(String currentDate);
    public Sale getSaleByUser(String user);
    public Sale getSaleById(int saleId);
    
    
}
