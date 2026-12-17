package org.problemsInMultithreading;

public class VisibilityProblem_Demo {
    static volatile boolean flag = false;
    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            flag=true;
        });
        Thread t2 = new Thread( () -> {
            while (!flag){
//                System.out.println("Thread 2 Running.....");
//                 do nothing
            }
            System.out.println("Thread 2 finished");
        });

        t1.start();
        t2.start();

    }
}
