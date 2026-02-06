package com.epam.jmp.task1;

import java.util.HashMap;
import java.util.Map;

public class App 
{
    public static void main( String[] args )
    {
        Map<Integer, Integer> map = new HashMap<>();

        Thread writer = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                map.put(i, i);
            }
        });

        Thread reader = new Thread(() -> {
            while (true) {
                long sum = 0;
                for (Integer value : map.values()) {
                    sum += value;
                }
                System.out.println("Sum: " + sum);
            }
        });

        reader.start();
        writer.start();
    }
}
