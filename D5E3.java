import java.util.*;

class Product implements Cloneable {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return price * quantity;
    }

    public Product clone() {
        try {
            return (Product) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Ошибка клонирования товара");
        }
    }

    public String toString() {
        return name + " x" + quantity + " = " + getTotalPrice();
    }
}

class Discount implements Cloneable {
    private String name;
    private double percent;

    public Discount(String name, double percent) {
        this.name = name;
        this.percent = percent;
    }

    public double apply(double amount) {
        return amount - amount * percent / 100;
    }

    public Discount clone() {
        try {
            return (Discount) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Ошибка клонирования скидки");
        }
    }

    public String toString() {
        return name + " (" + percent + "%)";
    }
}

class Order implements Cloneable {

    private List<Product> products = new ArrayList<>();
    private List<Discount> discounts = new ArrayList<>();
    private double deliveryCost;
    private String paymentMethod;

    public void addProduct(Product p) {
        products.add(p);
    }

    public void addDiscount(Discount d) {
        discounts.add(d);
    }

    public void setDeliveryCost(double cost) {
        deliveryCost = cost;
    }

    public void setPaymentMethod(String method) {
        paymentMethod = method;
    }

    public double calculateTotal() {
        double total = 0;

        for (Product p : products)
            total += p.getTotalPrice();

        for (Discount d : discounts)
            total = d.apply(total);

        return total + deliveryCost;
    }

    public Order clone() {
        try {
            Order cloned = (Order) super.clone();

            cloned.products = new ArrayList<>();
            for (Product p : products)
                cloned.products.add(p.clone());

            cloned.discounts = new ArrayList<>();
            for (Discount d : discounts)
                cloned.discounts.add(d.clone());

            return cloned;

        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Ошибка клонирования заказа");
        }
    }

    public void showOrder() {
        System.out.println("------ ORDER ------");

        for (Product p : products)
            System.out.println(p);

        for (Discount d : discounts)
            System.out.println("Discount: " + d);

        System.out.println("Delivery: " + deliveryCost);
        System.out.println("Payment: " + paymentMethod);
        System.out.println("TOTAL: " + calculateTotal());
        System.out.println("-------------------\n");
    }
}

public class Main {

    public static void main(String[] args) {

        Order templateOrder = new Order();

        templateOrder.addProduct(new Product("Laptop", 1000, 1));
        templateOrder.addProduct(new Product("Mouse", 50, 2));

        templateOrder.addDiscount(new Discount("Black Friday", 10));
        templateOrder.setDeliveryCost(20);
        templateOrder.setPaymentMethod("Card");

        System.out.println("TEMPLATE ORDER:");
        templateOrder.showOrder();

        Order clonedOrder = templateOrder.clone();

        clonedOrder.addProduct(new Product("Keyboard", 150, 1));
        clonedOrder.setPaymentMethod("Cash");

        System.out.println("CLONED ORDER:");
        clonedOrder.showOrder();

        System.out.println("ORIGINAL AFTER CLONE:");
        templateOrder.showOrder();
    }
}