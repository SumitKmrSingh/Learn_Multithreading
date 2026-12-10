package org.multithreading;

public class Demo {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}

// Thread class EXtend
class MyThread extends Thread{
    @Override
    public void run() {
        System.out.println("Thread is running");
    }
}

/*
* t.start() -> JVM asks OS to create a new thread --> Thread gets Stack/PC Space
* Thread execute run()
* */
