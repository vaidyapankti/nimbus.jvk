import java.util.*;

// Encapsulated Product class
class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public double getTotalPrice() {
        return price * quantity;
    }
}

// Discount base class (Polymorphism)
abstract class Discount {
    public abstract double applyDiscount(List<Product> products);
}

class FestiveDiscount extends Discount {
    public double applyDiscount(List<Product> products) {
        double total = 0;
        for (Product p : products) {
            total += p.getTotalPrice();
        }
        return total * 0.90; // 10% off
    }
}

class BulkDiscount extends Discount {
    public double applyDiscount(List<Product> products) {
        double total = 0;
        for (Product p : products) {
            double subtotal = p.getTotalPrice();
            if (p.getQuantity() > 5) {
                subtotal *= 0.80; // 20% off
            }
            total += subtotal;
        }
        return total;
    }
}

// Payment Interface
interface Payment {
    void pay(double amount);
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.printf("Total Amount Payable: %.2f\n", amount);
    }
}

// Main class
public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        List<Product> cart = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().split(" ");
            String name = parts[0];
            double price = Double.parseDouble(parts[1]);
            int quantity = Integer.parseInt(parts[2]);
            cart.add(new Product(name, price, quantity));
        }

        String discountType = sc.nextLine().trim().toLowerCase();
        Discount discount;
        if (discountType.equals("festive")) {
            discount = new FestiveDiscount();
        } else {
            discount = new BulkDiscount();
        }

        for (Product p : cart) {
            System.out.printf("Product: %s, Price: %.2f, Quantity: %d\n",
                              p.getName(), p.getPrice(), p.getQuantity());
        }

        double finalAmount = discount.applyDiscount(cart);
        Payment payment = new CardPayment();
        payment.pay(finalAmount);
    }
}
