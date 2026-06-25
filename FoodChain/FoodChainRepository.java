import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class FoodChainRepository {

    // Helper class representing an Order row
    public static class OrderData {
        public int orderId;
        public String customerName;
        public String restaurantName;
        public String foodName;
        public String category;
        public int quantity;
        public double price;
        public double totalAmount;
        public String deliveryPartner;
        public String source;
        public String destination;
        public String deliveryStatus;
        public double rating;
        public Timestamp orderDate;

        public OrderData() {}

        public OrderData(int orderId, String customerName, String restaurantName, String foodName, String category,
                         int quantity, double price, double totalAmount, String deliveryPartner, String source,
                         String destination, String deliveryStatus, double rating, Timestamp orderDate) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.restaurantName = restaurantName;
            this.foodName = foodName;
            this.category = category;
            this.quantity = quantity;
            this.price = price;
            this.totalAmount = totalAmount;
            this.deliveryPartner = deliveryPartner;
            this.source = source;
            this.destination = destination;
            this.deliveryStatus = deliveryStatus;
            this.rating = rating;
            this.orderDate = orderDate;
        }
    }

    /**
     * Inserts a new order into the database.
     */
    public void insertOrder(OrderData order) throws SQLException {
        String sql = "INSERT INTO foodchain (order_id, customer_name, restaurant_name, food_name, category, quantity, " +
                     "price, total_amount, delivery_partner, source, destination, delivery_status, rating, order_date) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, order.orderId);
            pstmt.setString(2, order.customerName);
            pstmt.setString(3, order.restaurantName);
            pstmt.setString(4, order.foodName);
            pstmt.setString(5, order.category);
            pstmt.setInt(6, order.quantity);
            pstmt.setDouble(7, order.price);
            pstmt.setDouble(8, order.totalAmount);
            pstmt.setString(9, order.deliveryPartner);
            pstmt.setString(10, order.source);
            pstmt.setString(11, order.destination);
            pstmt.setString(12, order.deliveryStatus);
            pstmt.setDouble(13, order.rating);
            pstmt.setTimestamp(14, order.orderDate != null ? order.orderDate : new Timestamp(System.currentTimeMillis()));
            
            pstmt.executeUpdate();
        }
    }

    /**
     * Retrieves all orders from the database.
     */
    public List<OrderData> selectAllOrders() throws SQLException {
        String sql = "SELECT * FROM foodchain ORDER BY order_date DESC";
        List<OrderData> orders = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                orders.add(mapRowToOrder(rs));
            }
        }
        return orders;
    }

    /**
     * Searches for a single order by ID.
     */
    public OrderData selectOrderById(int orderId) throws SQLException {
        String sql = "SELECT * FROM foodchain WHERE order_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, orderId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToOrder(rs);
                }
            }
        }
        return null;
    }

    /**
     * Updates an existing order in the database.
     */
    public void updateOrder(OrderData order) throws SQLException {
        String sql = "UPDATE foodchain SET customer_name = ?, restaurant_name = ?, food_name = ?, category = ?, " +
                     "quantity = ?, price = ?, total_amount = ?, delivery_partner = ?, source = ?, destination = ?, " +
                     "delivery_status = ?, rating = ?, order_date = ? WHERE order_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, order.customerName);
            pstmt.setString(2, order.restaurantName);
            pstmt.setString(3, order.foodName);
            pstmt.setString(4, order.category);
            pstmt.setInt(5, order.quantity);
            pstmt.setDouble(6, order.price);
            pstmt.setDouble(7, order.totalAmount);
            pstmt.setString(8, order.deliveryPartner);
            pstmt.setString(9, order.source);
            pstmt.setString(10, order.destination);
            pstmt.setString(11, order.deliveryStatus);
            pstmt.setDouble(12, order.rating);
            pstmt.setTimestamp(13, order.orderDate);
            pstmt.setInt(14, order.orderId);
            
            pstmt.executeUpdate();
        }
    }

    /**
     * Deletes an order from the database by ID.
     */
    public void deleteOrder(int orderId) throws SQLException {
        String sql = "DELETE FROM foodchain WHERE order_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, orderId);
            pstmt.executeUpdate();
        }
    }

    // --- Report Methods ---

    public int getTotalOrders() throws SQLException {
        String sql = "SELECT COUNT(*) FROM foodchain";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }

    public double getTotalRevenue() throws SQLException {
        String sql = "SELECT COALESCE(SUM(total_amount), 0) FROM foodchain";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getDouble(1);
            }
        }
        return 0.0;
    }

    public int getDeliveredCount() throws SQLException {
        String sql = "SELECT COUNT(*) FROM foodchain WHERE LOWER(delivery_status) = 'delivered'";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }

    public int getPendingCount() throws SQLException {
        String sql = "SELECT COUNT(*) FROM foodchain WHERE LOWER(delivery_status) = 'pending'";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }

    public String getHighestRatedRestaurant() throws SQLException {
        String sql = "SELECT restaurant_name, COALESCE(AVG(rating), 0) as avg_rating " +
                     "FROM foodchain GROUP BY restaurant_name ORDER BY avg_rating DESC, restaurant_name ASC LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getString("restaurant_name") + " (Rating: " + String.format("%.2f", rs.getDouble("avg_rating")) + ")";
            }
        }
        return "N/A";
    }

    // --- Helper mapping method ---
    private OrderData mapRowToOrder(ResultSet rs) throws SQLException {
        return new OrderData(
            rs.getInt("order_id"),
            rs.getString("customer_name"),
            rs.getString("restaurant_name"),
            rs.getString("food_name"),
            rs.getString("category"),
            rs.getInt("quantity"),
            rs.getDouble("price"),
            rs.getDouble("total_amount"),
            rs.getString("delivery_partner"),
            rs.getString("source"),
            rs.getString("destination"),
            rs.getString("delivery_status"),
            rs.getDouble("rating"),
            rs.getTimestamp("order_date")
        );
    }
}
