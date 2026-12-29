package Multithreading;

public class Counter {
    public static int count =0;

    synchronized void increment(){
        count++;
    }

}
