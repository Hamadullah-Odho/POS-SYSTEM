package dao;

import model.SaleItem;
import java.util.List;

public interface SaleItemDao {
    
    public List<SaleItem> getSaleItems();
    public boolean AddSaleItem(List<SaleItem> sales);
    public boolean getDailySaleItemReport(String currentDate);
    public boolean searchSaleItemByProduct(int ProductId);
    
}
