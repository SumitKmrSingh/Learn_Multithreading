package org.multithreading;

public class Demo6ThreadLifeCycle {
    public static void main(String[] args) {
        // Thread new stage

        Thread mainThread = Thread.currentThread();
        Thread t1 = new Thread(() -> {
            System.out.println("Name of current thread is "+Thread.currentThread().getName());
            System.out.println("Main thread state "+mainThread.getState());
        });

        // Runnable stage
        System.out.println(t1.getState());

        t1.start();
        System.out.println(t1.getState());

        try {
            Thread.sleep(2000);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        System.out.println(t1.getState());
    }
}
