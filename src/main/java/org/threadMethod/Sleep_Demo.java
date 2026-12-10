package org.threadMethod;

public class Sleep_Demo {
    public static void main(String[] args) {
        System.out.println("Main thread starts");

        try {
            Thread.sleep(2000);
        }
        catch (InterruptedException e){

        }

        System.out.println("Main thread ends");
    }
}

// Thread Important methods
/*
  Thread.sleep(milliseconds) -> TIMED_WAITING
  RUNNABLE --> TIMED_WAITING --> RUNNABLE
* */
