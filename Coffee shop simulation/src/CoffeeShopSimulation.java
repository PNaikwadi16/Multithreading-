import java.util.LinkedList;
import java.util.Queue;

class CoffeeShop {
    private Queue<String> orders = new LinkedList<>();
    private int orderCount = 0;

    public synchronized String takeOrder() throws InterruptedException {
        while (orders.isEmpty()) {
            wait();
        }
        return orders.poll();
    }

    public synchronized void addOrder(String order) {
        orders.add(order);
        notifyAll();
    }
}

class Barista extends Thread {
    private CoffeeShop shop;
    private String name;

    public Barista(String name, CoffeeShop shop) {
        this.name = name;
        this.shop = shop;
    }

    @Override
    public void run() {
        try {
            while (true) {
                String order = shop.takeOrder();
                if (order.equals("STOP")) break;

                System.out.println(name + " is preparing " + order);
                Thread.sleep(2000);
                System.out.println(name + " completed " + order);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class CoffeeShopSimulation {
    public static void main(String[] args) throws InterruptedException {
        CoffeeShop shop = new CoffeeShop();

        // Create 3 baristas
        Barista b1 = new Barista("Barista-1", shop);
        Barista b2 = new Barista("Barista-2", shop);
        Barista b3 = new Barista("Barista-3", shop);

        b1.start();
        b2.start();
        b3.start();

        // Add orders
        String[] orders = {"Espresso", "Latte", "Cappuccino", "Mocha",
                "Americano", "Macchiato"};
        for (String order : orders) {
            shop.addOrder(order);
            Thread.sleep(100);
        }

        // Stop signal
        shop.addOrder("STOP");
        shop.addOrder("STOP");
        shop.addOrder("STOP");

        b1.join();
        b2.join();
        b3.join();

        System.out.println("\nAll orders completed!");
    }
}