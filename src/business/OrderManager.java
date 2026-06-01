package business;

import java.sql.*;

public class OrderManager {
    private final String url = "jdbc:postgresql://localhost:5432/shop_db";
    private final String user = "postgres";
    private final String password = "nguyenrikkei";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    // 1. Thêm sản phẩm (Kiểm tra trùng tên)
    public void addProduct(String name, double price) {
        String sql = "INSERT INTO products (name, price) VALUES (?, ?)";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.executeUpdate();
            System.out.println(">>> Thêm sản phẩm thành công!");
        } catch (SQLException e) {
            System.out.println(">>> Lỗi: Sản phẩm đã tồn tại hoặc dữ liệu sai!");
        }
    }

    // 2. Cập nhật khách hàng
    public void updateCustomer(int id, String name, String email) {
        String sql = "UPDATE customers SET name = ?, email = ? WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, id);
            if (ps.executeUpdate() > 0) System.out.println(">>> Cập nhật khách hàng thành công!");
            else System.out.println(">>> Không tìm thấy ID khách hàng.");
        } catch (SQLException e) {
            System.out.println(">>> Lỗi: Email có thể đã được sử dụng!");
        }
    }

    // 3. Tạo đơn hàng (Tính tổng tiền từ Product ID và số lượng)
    public void createOrder(int customerId, int productId, int quantity) {
        String getPriceSql = "SELECT price FROM products WHERE id = ?";
        String insertOrderSql = "INSERT INTO orders (customer_id, total_amount, order_date) VALUES (?, ?, CURRENT_DATE)";

        try (Connection conn = getConnection()) {
            // Lấy giá sản phẩm
            PreparedStatement psPrice = conn.prepareStatement(getPriceSql);
            psPrice.setInt(1, productId);
            ResultSet rs = psPrice.executeQuery();

            if (rs.next()) {
                double price = rs.getDouble("price");
                double total = price * quantity;

                // Tạo đơn hàng
                PreparedStatement psOrder = conn.prepareStatement(insertOrderSql);
                psOrder.setInt(1, customerId);
                psOrder.setDouble(2, total);
                psOrder.executeUpdate();
                System.out.println(">>> Tạo đơn hàng thành công! Tổng tiền: " + total);
            } else {
                System.out.println(">>> Lỗi: Sản phẩm không tồn tại.");
            }
        } catch (SQLException e) {
            System.out.println(">>> Lỗi DB: " + e.getMessage());
        }
    }

    // 4. Liệt kê toàn bộ đơn hàng (Join với Customer để lấy tên)
    public void listAllOrders() {
        String sql = "SELECT o.id, c.name, o.order_date, o.total_amount " +
                "FROM orders o JOIN customers c ON o.customer_id = c.id";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- DANH SÁCH ĐƠN HÀNG ---");
            while (rs.next()) {
                System.out.printf("Đơn #%d | Khách: %-15s | Ngày: %s | Tổng: %.2f\n",
                        rs.getInt("id"), rs.getString("name"), rs.getDate("order_date"), rs.getDouble("total_amount"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
