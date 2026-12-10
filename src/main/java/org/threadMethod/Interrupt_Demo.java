package org.threadMethod;

public class Interrupt_Demo {
    public static void main(String[] args) throws InterruptedException{
        Thread t1 = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()){
                System.out.println("Running");
            }
        });
        t1.start();
        Thread.sleep(2000);
        t1.interrupt();
    }
}

// interrupt()
/*
Thread --> interrupt flag (default true)
t.interrupt()   --> Sends a signal to t1 thread that it should stop doing what its doing.

We can gracefully handle
    --> You can make a thread run until a condition
    --> Cancelling a long running task
    --> Used to stop Thread pool

    isInterrupt() --> return interrupt flag value (T/F)
    interrupt() --> return interrupt flae value (T/F) but also set it back false

    -> sleep(), join(), wait() : TIMED_WAITING, WAITING --> when thread is any of that stage and you call interrupt() method -> we get InterruptedException

* */
