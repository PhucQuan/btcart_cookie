package murach.cart;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import murach.business.*;
import murach.data.ProductIO;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String url = "/index.jsp";
        
        // Lấy hành động (action) từ form
        String action = request.getParameter("action");
        if (action == null) {
            action = "cart"; // Mặc định là xem giỏ hàng
        }
        
        // --- XỬ LÝ CÁC HÀNH ĐỘNG ---

        if (action.equals("shop")) {
            url = "/index.jsp"; // Quay về trang mua sắm
        } 
        else if (action.equals("cart") || action.equals("add")) {
            // Lấy thông tin sản phẩm và số lượng từ form
            String productCode = request.getParameter("productCode");
            String quantityString = request.getParameter("quantity");

            // Lấy Session và Giỏ hàng hiện tại
            HttpSession session = request.getSession();
            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null) {
                cart = new Cart();
            }

            // Xử lý số lượng (quantity)
            int quantity;
            try {
                quantity = Integer.parseInt(quantityString);
                if (quantity < 0) {
                    quantity = 1;
                }
            } catch (NumberFormatException e) {
                quantity = 1;
            }

            // Nếu có mã sản phẩm -> Xử lý thêm/sửa/xóa
            if (productCode != null) {
                Product product = ProductIO.getProduct(productCode);
                LineItem lineItem = new LineItem();
                lineItem.setProduct(product);
                lineItem.setQuantity(quantity);

                if (quantity > 0) {
                    cart.addItem(lineItem); // Thêm hoặc cập nhật số lượng
                } else {
                    cart.removeItem(lineItem); // Xóa nếu số lượng là 0
                }
            }

            // Lưu giỏ hàng cập nhật vào Session
            session.setAttribute("cart", cart);
            url = "/cart.jsp"; // Chuyển đến trang giỏ hàng
        }
        else if (action.equals("checkout")) {
            url = "/checkout.jsp"; // Chuyển đến trang hóa đơn
        }
        else if (action.equals("process")) {
            // Người dùng nhấn "Process Payment"
            // Xóa session để làm trống giỏ hàng
            HttpSession session = request.getSession();
            session.invalidate(); 
            
            // Chuyển hướng về trang chủ để mua sắm lại từ đầu
            url = "/index.jsp"; 
        }

        // Chuyển tiếp yêu cầu đến trang đích (url)
        getServletContext().getRequestDispatcher(url).forward(request, response);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Chuyển mọi request GET về doPost để xử lý thống nhất
        String action = request.getParameter("action");
        if (action == null) {
            action = "cart"; 
        }
        doPost(request, response);
    }
}