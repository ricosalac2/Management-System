import java.util.ArrayList;
import java.util.List;

public class Sale {
    private int saleId;
    private String saleDate;
    private double totalAmount;
    private String cashierName;
    private List<SaleItem> items;

    public Sale(String cashierName) {
        this.cashierName = cashierName;
        this.items = new ArrayList<>();
        this.totalAmount = 0;
    }

    // Polymorphism: iba yung compute pag may discount, iba pag wala
    public void addItem(SaleItem item) {
        items.add(item);
        calculateTotal();
    }

    public void calculateTotal() {
        totalAmount = 0;
        for (SaleItem item : items) {
            totalAmount += item.getSubtotal();
        }
    }

    public int getSaleId() { return saleId; }
    public void setSaleId(int saleId) { this.saleId = saleId; }

    public String getSaleDate() { return saleDate; }
    public void setSaleDate(String saleDate) { this.saleDate = saleDate; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getCashierName() { return cashierName; }
    public void setCashierName(String cashierName) { this.cashierName = cashierName; }

    public List<SaleItem> getItems() { return items; }
}

