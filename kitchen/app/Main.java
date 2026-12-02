package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) {
        DaySales sales = new DaySales();

        Counter[] counters = {
            new DineInCounter(
                    new String[] {"Pizza", "Soup", "Sushi", "Pasta"}, sales),
            new OnlineCounter(
                    new String[] {"Soup", "Pasta", "Burger", "Pizza"}, sales)
        };

        Thread[] threads = new Thread[counters.length];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }

        int totalRejected = 0;
        System.out.println("---- Day summary ----");
        for (Counter counter : counters) {
            totalRejected += counter.getRejected();
            System.out.println(counter.getName() + ": "
                    + counter.getBills() + " bill(s), "
                    + counter.getRejected() + " rejected, Rs. "
                    + counter.getAmount());
        }

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
