import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class FoodChainService {

    private final FoodChainRepository repository;

    public FoodChainService() {
        this.repository = new FoodChainRepository();
    }

    /**
     * Places a new order: attempts to save it in PostgreSQL.
     */
    public boolean placeOrder(FoodChainRepository.OrderData order) {
        try {
            repository.insertOrder(order);
            System.out.println("Synchronized successfully: Order inserted into PostgreSQL database.");
            return true;
        } catch (SQLException e) {
            System.err.println("Database Synchronization Warning: Failed to insert order into PostgreSQL.");
            System.err.println("Error details: " + e.getMessage());
            return false;
        }
    }

    /**
     * Reads all orders from PostgreSQL and returns them.
     */
    public List<FoodChainRepository.OrderData> getAllOrders() {
        try {
            return repository.selectAllOrders();
        } catch (SQLException e) {
            System.err.println("Database Error: Failed to retrieve orders from PostgreSQL.");
            System.err.println("Error details: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    /**
     * Searches for an order in PostgreSQL by ID.
     */
    public FoodChainRepository.OrderData getOrderById(int orderId) {
        try {
            return repository.selectOrderById(orderId);
        } catch (SQLException e) {
            System.err.println("Database Error: Failed to search order in PostgreSQL.");
            System.err.println("Error details: " + e.getMessage());
            return null;
        }
    }

    /**
     * Updates an order in PostgreSQL.
     */
    public boolean updateOrder(FoodChainRepository.OrderData order) {
        try {
            repository.updateOrder(order);
            System.out.println("Synchronized successfully: Order updated in PostgreSQL database.");
            return true;
        } catch (SQLException e) {
            System.err.println("Database Synchronization Warning: Failed to update order in PostgreSQL.");
            System.err.println("Error details: " + e.getMessage());
            return false;
        }
    }

    /**
     * Deletes (cancels) an order in PostgreSQL by ID.
     */
    public boolean cancelOrder(int orderId) {
        try {
            repository.deleteOrder(orderId);
            System.out.println("Synchronized successfully: Order deleted from PostgreSQL database.");
            return true;
        } catch (SQLException e) {
            System.err.println("Database Synchronization Warning: Failed to delete order from PostgreSQL.");
            System.err.println("Error details: " + e.getMessage());
            return false;
        }
    }

    /**
     * Generates a reports summary from PostgreSQL.
     */
    public void printReports() {
        try {
            int totalOrders = repository.getTotalOrders();
            double totalRevenue = repository.getTotalRevenue();
            int deliveredCount = repository.getDeliveredCount();
            int pendingCount = repository.getPendingCount();
            String bestRestaurant = repository.getHighestRatedRestaurant();

            System.out.println("\n=============================================");
            System.out.println("          FOODCHAIN LOGISTICS REPORT          ");
            System.out.println("=============================================");
            System.out.printf("Total Orders placed   : %d\n", totalOrders);
            System.out.printf("Total Revenue generated: $%.2f\n", totalRevenue);
            System.out.printf("Delivered Orders      : %d\n", deliveredCount);
            System.out.printf("Pending Orders        : %d\n", pendingCount);
            System.out.printf("Highest Rated Outlet  : %s\n", bestRestaurant);
            System.out.println("=============================================");
        } catch (SQLException e) {
            System.err.println("Database Error: Failed to generate report metrics from PostgreSQL.");
            System.err.println("Error details: " + e.getMessage());
        }
    }
}
