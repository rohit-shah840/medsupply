import java.math.BigDecimal;

public class Product {
    private final String id;
    private final String name;
    private final BigDecimal price;
    private int stock;

    public Product(String id, String name, BigDecimal price, int stock) {
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Price must be zero or more");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void reduceStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (quantity > stock) {
            throw new IllegalStateException("Not enough stock");
        }
        stock -= quantity;
    }

    private static void tryOrder(Product product, int quantity) {
        try {
            product.reduceStock(quantity);
            System.out.println(product.getName() + ": ordered " + quantity
                    + ", remaining " + product.getStock());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(product.getName() + ": order of " + quantity
                    + " failed - " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Product gloves = new Product("P1", "Gloves", new BigDecimal("250.00"), 10);
        Product masks = new Product("P2", "Masks", new BigDecimal("100.00"), 50);
        Product syringes = new Product("P3", "Syringes", new BigDecimal("15.00"), 200);

        tryOrder(gloves, 2);    // succeeds, 8 left
        tryOrder(gloves, 0);    // fails
        tryOrder(masks, 100);   // fails
        tryOrder(syringes, -1); // fails
    }
}