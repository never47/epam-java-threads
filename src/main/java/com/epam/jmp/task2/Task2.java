package com.epam.jmp.task2;

import java.util.ArrayList;
import java.util.Random;
import java.util.List;

public class Task2 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        Object lock = new Object();

        new Thread(() -> {
            Random r = new Random();
            while (true) {
                synchronized (lock) {
                    list.add(r.nextInt(100));
                }
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                }
            }
        }).start();

        new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    long sum = list.stream().mapToLong(i -> i).sum();
                    System.out.println("Sum: " + sum);
                }
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                }
            }
        }).start();

        new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    double sqrt = Math.sqrt(list.stream().mapToDouble(i -> i * i).sum());
                    System.out.println("Sqrt of squares: " + sqrt);
                }
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                }
            }
        }).start();
    }
}
