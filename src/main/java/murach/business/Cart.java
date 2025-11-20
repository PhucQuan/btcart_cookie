package murach.business;
import java.io.Serializable;
import java.util.ArrayList;

public class Cart implements Serializable {
    private ArrayList<LineItem> items;

    public Cart() {
        items = new ArrayList<>();
    }

    public ArrayList<LineItem> getItems() { return items; }
    public int getCount() { return items.size(); }

    // Thêm sản phẩm vào giỏ
    public void addItem(LineItem item) {
        String code = item.getProduct().getCode();
        int quantity = item.getQuantity();
        
        // Kiểm tra xem sản phẩm đã có trong giỏ chưa
        for (int i = 0; i < items.size(); i++) {
            LineItem lineItem = items.get(i);
            if (lineItem.getProduct().getCode().equals(code)) {
                // Nếu có rồi thì cộng dồn số lượng
                lineItem.setQuantity(quantity);
                return;
            }
        }
        // Chưa có thì thêm mới
        items.add(item);
    }

    // Xóa sản phẩm
    public void removeItem(LineItem item) {
        String code = item.getProduct().getCode();
        for (int i = 0; i < items.size(); i++) {
            LineItem lineItem = items.get(i);
            if (lineItem.getProduct().getCode().equals(code)) {
                items.remove(i);
                return;
            }
        }
    }
    
    // Tính tổng tiền của cả giỏ hàng
    public double getInvoiceAmount() {
        double total = 0;
        for (LineItem item : items) {
            total += item.getTotal();
        }
        return total;
    }

    // Định dạng tiền tệ cho tổng tiền
    public String getInvoiceAmountCurrencyFormat() {
        java.text.NumberFormat currency = java.text.NumberFormat.getCurrencyInstance();
        return currency.format(this.getInvoiceAmount());
    }
    
}