package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) {
        DaySales daySales = new DaySales();

        String[] dineInItems = {"Pizza", "Soup", "Sushi", "Pasta"};
        String[] onlineItems = {"Soup", "Pasta", "Burger", "Pizza"};

        Counter[] counters = {
            new DineInCounter(dineInItems, daySales),
            new OnlineCounter(onlineItems, daySales)
        };
        Thread[] threads = new Thread[counters.length];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("---- Day summary ----");
        int totalRejected = 0;
        for (Counter c : counters) {
            System.out.println(c.getName() + ": " + c.getBills() + " bill(s), "
                    + c.getRejected() + " rejected, Rs. " + c.getAmount());
            totalRejected += c.getRejected();
        }
        System.out.println("Total bills: " + daySales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + daySales.getTotal());
    }
}