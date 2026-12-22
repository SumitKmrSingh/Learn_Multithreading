package org.monitorLocks;

public class Lock_Demo {
    public static void main(String[] args) {
        Test4 test4 = new Test4();
        Thread t1 = new Thread(() -> Test4.m1());
        Thread t2 = new Thread(() -> test4.m2());

        t1.start();
        t2.start();
    }
}

class Test4{
     static void m1(){
       synchronized (Test4.class){
           System.out.println("m1 entered");
           try {
               Thread.sleep(2000);
           }
           catch (Exception e){}
           System.out.println("m1 exit");
       }
    }

     void m2(){
         synchronized (this){
             System.out.println("m2 entered");
             try {
                 Thread.sleep(2000);
             }
             catch (Exception e){}
             System.out.println("m1 exit");
         }
    }
}

