package org.threadMethod;

public class DaemonThreads_Demo {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            while (true){
                System.out.println("Running...");
            }
        });

        t1.setDaemon(true);
        t1.start();

        try {
            Thread.sleep(2000);
        } catch (Exception e){}
    }
}

/*
* Daemon Threads --> Background running threads
*   --> Stop immediately once main thread is completed
*
* Threads --> User threads, Daemon threads
*
* Garbage collection --> Daemon thread
*       --> Garbage collection is based on Daemon thread
* */
