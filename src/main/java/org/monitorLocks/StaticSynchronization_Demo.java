package org.monitorLocks;

public class StaticSynchronization_Demo {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> Counter2.increment());
        Thread t2 = new Thread(() -> Counter2.increment());

        Thread t3 = new Thread(() -> Counter2.increment());
        Thread t4 = new Thread(() -> Counter2.increment());

        t1.start();
        t2.start();

        t3.start();
        t4.start();
    }
}

// eg. Below is the example of class level
class Counter2{
    static int count=0;
    synchronized static void increment(){
        try {
            Thread.sleep(2000);
        }catch (Exception e){}
        count++;
        System.out.println(count);
    }
}

// eg. Below is the example of class level
class Counter3{
    static int count=0;
     static void increment(){
       synchronized (Counter3.class){
           try {
               Thread.sleep(2000);
           }catch (Exception e){}
           count++;
           System.out.println(count);
       }
    }
}