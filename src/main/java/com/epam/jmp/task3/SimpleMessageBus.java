package com.epam.jmp.task3;

import java.util.LinkedList;
import java.util.Queue;

public class SimpleMessageBus {
    private final Queue<Message> queue = new LinkedList<>();
    private final int capacity;

    public SimpleMessageBus(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void post(Message message) throws InterruptedException {
        while (queue.size() == capacity) {
            System.out.println("Bus is full. Producer is waiting...");
            wait();
        }
        queue.add(message);
        notifyAll();
    }

    public synchronized Message consume(String topic) throws InterruptedException {
        while (true) {
            while (queue.isEmpty()) {
                wait();
            }

            Message msg = queue.peek();
            if (msg.getTopic().equals(topic)) {
                queue.poll();
                notifyAll();
                return msg;
            } else {
                wait(10);
            }
        }
    }
}