package org.interThreadCommunication;

public class BusyWaiting {
    public static void main(String[] args) {
        Box1  box1 = new Box1();

        Thread t1 = new Thread(() -> {
            for (int i=1; i<=20; i++){
                try {
                    Thread.sleep(100);
                }catch (Exception e){}
                box1.producer(i);
            }
        });

        Thread t2 = new Thread(() -> {
           for (int i=1; i<=20; i++){
               try {
                   Thread.sleep(70);
               }
               catch (Exception e){}
               box1.consumer();
           }
        });

        t1.start();
        t2.start();
    }
}

class Box1{
    volatile Integer item;
    volatile Boolean flag=false;

     void producer(int value){
        while (flag == true){
            // do nothing
        }
        item = value;
        flag=true;
        System.out.println("Producer produces "+ item);
    }

      void consumer(){
        while (flag == false){
            // do nothing
        }
        System.out.println("Consumer consumes " + item);
        item = null;
        flag = false;
    }
}