package org.threadMethod;

public class ThreadPriority_Demo {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println("Custom thread running");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Custom-2 thread running");
        });

        t1.start();
        t2.start();

        t1.setPriority(10);
        System.out.println(t1.getPriority());
    }
}

/*
* Thread Priority
* --> In Java all thread has three priority
*       -> MAX_PRIORITY = 10
*       -> MIN_PRIORITY = 1
*       -> NORM_PRIORITY = 5
*
* --> In Java all thread has by default NORM_PRIORITY
*
* --> Depends on OS
*       -> may respect Priority
*       -> may partially respect
*       -> may not at all
* */
