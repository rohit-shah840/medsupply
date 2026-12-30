import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Order {
    private final List<OrderItem> items = new ArrayList<>();
    private boolean placed;

    public void addItem(Product product, int quantity) {
        if (placed) {
            throw new IllegalStateException("Order is already placed");
        }
        items.add(new OrderItem(product, quantity));
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem item : items) {
            total = total.add(item.getLineTotal());
        }
        return total;
    }

    public void place() {
        if (placed) {
            throw new IllegalStateException("Order is already placed");
        }
        if (items.isEmpty()) {
            throw new IllegalStateException("Order is empty");
        }

        // 1. Add up the quantity needed for each product
        Map<Product, Integer> required = new HashMap<>();
        for (OrderItem item : items) {
            required.merge(item.getProduct(), item.getQuantity(), Integer::sum);
        }

        // 2. Check everything before changing anything
        for (Map.Entry<Product, Integer> entry : required.entrySet()) {
            if (entry.getValue() > entry.getKey().getStock()) {
                throw new IllegalStateException(
                        "Not enough stock for " + entry.getKey().getName());
            }
        }

        // 3. Reduce stock
        required.forEach(Product::reduceStock);
        placed = true;
    }
}