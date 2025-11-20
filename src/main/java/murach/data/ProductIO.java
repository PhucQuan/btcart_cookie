package murach.data;
import murach.business.Product;

public class ProductIO {
    // Giả lập lấy dữ liệu từ DB dựa trên mã sản phẩm
    public static Product getProduct(String productCode) {
        Product p = new Product();
        p.setCode(productCode);
        
        if (productCode.equalsIgnoreCase("8601")) {
            p.setDescription("86 (the band) - True Life Songs and Pictures");
            p.setPrice(14.95);
        } else if (productCode.equalsIgnoreCase("pf01")) {
            p.setDescription("Paddlefoot - The first CD");
            p.setPrice(12.95);
        } else if (productCode.equalsIgnoreCase("pf02")) {
            p.setDescription("Paddlefoot - The second CD");
            p.setPrice(14.95);
        } else if (productCode.equalsIgnoreCase("jr01")) {
            p.setDescription("Joe Rut - Genuine Wood Grained Finish");
            p.setPrice(14.95);
        } else {
            p.setDescription("Unknown");
            p.setPrice(0.00);
        }
        return p;
    }
}