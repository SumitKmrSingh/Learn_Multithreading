package org.multithreading;

public class Demo3Lamda {
    public static void main(String[] args) {
        MyRunnable r1 = new MyRunnable();
        Thread t1 = new Thread(() -> System.out.println("Thread is running"));
        t1.start();
    }
}
