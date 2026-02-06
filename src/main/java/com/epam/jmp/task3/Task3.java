package com.epam.jmp.task3;

public class Task3 {
    public static void main(String[] args) {
        SimpleMessageBus bus = new SimpleMessageBus(5);

        new Thread(() -> {
            String[] topics = {"News", "Weather", "Sports"};
            try {
                for (int i = 0; i < 20; i++) {
                    String topic = topics[i % 3];
                    bus.post(new Message(topic, "Payload #" + i));
                    System.out.println("Produced: " + topic);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }).start();

        new Thread(() -> {
            try {
                while (true) {
                    Message msg = bus.consume("News");
                    System.out.println("[Consumer NEWS] Logged: " + msg.getPayload());
                }
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }).start();

        new Thread(() -> {
            try {
                while (true) {
                    Message msg = bus.consume("Weather");
                    System.out.println("[Consumer WEATHER] Logged: " + msg.getPayload());
                }
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }).start();

        new Thread(() -> {
            try {
                while (true) {
                    Message msg = bus.consume("Sports");
                    System.out.println("[Consumer SPORTS] Logged: " + msg.getPayload());
                }
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }).start();
    }
}
