package org.example;

public class Worker implements Runnable {

    // volataile daje nam gwarancje ze kazdy odczyt i zapis idzie do pamieci glownej, ale nie daje atomowosci i nie chroni przed przeplotem
    private volatile boolean running = true;
    @Override
    public void run() {
        while (running) {
            System.out.println("work");
        }
    }

    void stop() {
        running = false;
    }
}
