import java.util.*;

interface IPayment {
    void processPayment(double amount);
}

class CreditCardPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Credit Card payment processed: " + amount);
    }
}

class PayPalPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("PayPal payment processed: " + amount);
    }
}

class BankTransferPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Bank transfer payment processed: " + amount);
    }
}


interface IDelivery {
    void deliverOrder(Order order);
}

class CourierDelivery implements IDelivery {
    public void deliverOrder(Order order) {
        System.out.println("Order delivered by courier");
    }
}

class PostDelivery implements IDelivery {
    public void deliverOrder(Order order) {
        System.out.println("Order delivered by post");
    }
}

class PickUpPointDelivery implements IDelivery {
    public void deliverOrder(Order order) {
        System.out.println("Order ready at pickup point");
    }
}


interface INotification {
    void sendNotification(String message);
}

class EmailNotification implements INotification {
    public void sendNotification(String message) {
        System.out.println("Email sent: " + message);
    }
}

class SmsNotification implements INotification {
    public void sendNotification(String message) {
        System.out.println("SMS sent: " + message);
    }
}


interface DiscountRule {
    double apply(double total);
}

class PercentageDiscount implements DiscountRule {
    public double apply(double total) {
        return total * 0.9;
    }
}

class FixedDiscount implements DiscountRule {
    public double apply(double total) {
        return total - 500;
    }
}

class DiscountCalculator {
    private List<DiscountRule> rules = new ArrayList<>();

    public void addRule(DiscountRule rule) {
        rules.add(rule);
    }

    public double calculate(double total) {
        for (DiscountRule rule : rules) {
            total = rule.apply(total);
        }
        return total;
    }
}


class OrderItem {
    String name;
    int quantity;
    double price;

    OrderItem(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    double getTotal() {
        return quantity * price;
    }
}

class Order {
    private List<OrderItem> items = new ArrayList<>();
    private IPayment payment;
    private IDelivery delivery;
    private INotification notification;
    private DiscountCalculator discountCalculator;

    Order(IPayment payment, IDelivery delivery,
          INotification notification, DiscountCalculator discountCalculator) {
        this.payment = payment;
        this.delivery = delivery;
        this.notification = notification;
        this.discountCalculator = discountCalculator;
    }

    public void addItem(String name, int qty, double price) {
        items.add(new OrderItem(name, qty, price));
    }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getTotal();
        }
        return discountCalculator.calculate(total);
    }

    public void checkout() {
        double total = calculateTotal();
        payment.processPayment(total);
        delivery.deliverOrder(this);
        notification.sendNotification("Order completed. Total: " + total);
    }
}


public class OrderApplication {
    public static void main(String[] args) {

        IPayment payment = new CreditCardPayment();
        IDelivery delivery = new CourierDelivery();
        INotification notification = new EmailNotification();

        DiscountCalculator discountCalculator = new DiscountCalculator();
        discountCalculator.addRule(new PercentageDiscount());
        discountCalculator.addRule(new FixedDiscount());

        Order order = new Order(payment, delivery, notification, discountCalculator);

        order.addItem("Ticket A", 2, 5000);
        order.addItem("Ticket B", 1, 3000);

        order.checkout();
    }
}
