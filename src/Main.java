import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        test("Valid order", 2, "Masks", 5);
        test("Too many masks", 2, "Masks", 500);
        test("Gloves twice", 6, "Gloves", 6);
    }

    private static void test(String title, int gloveQty, String second, int secondQty) {
        Product gloves = new Product("P1", "Gloves", new BigDecimal("250.00"), 10);
        Product masks = new Product("P2", "Masks", new BigDecimal("100.00"), 50);

        Order order = new Order();
        order.addItem(gloves, gloveQty);
        order.addItem(second.equals("Gloves") ? gloves : masks, secondQty);

        System.out.println("--- " + title + " ---");
        try {
            order.place();
            System.out.println("Placed, total " + order.getTotal());
            order.place(); // placing again must fail
        } catch (IllegalStateException e) {
            System.out.println("Failed: " + e.getMessage());
        }
        System.out.println("Gloves " + gloves.getStock() + ", masks " + masks.getStock());
    }
}