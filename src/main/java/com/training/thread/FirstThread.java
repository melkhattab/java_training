package com.training.thread;

import java.util.List;
public class FirstThread extends Thread {

    private final List<String> fruits ;
    public FirstThread(List<String> fruits) {
        this.fruits = fruits;
    }
    @Override
    public void run() {
        try {
            System.out.println("I'm a sub thread. start execution");
            dispaly(fruits);
            System.out.println("I'm a sub thread. finish execution");
        }
        catch (InterruptedException e) {
            System.out.println("I was interrupted");
        }
    }

    private void dispaly( List<String> listToDisplay) throws InterruptedException {
        for( String entry : listToDisplay) {
            System.out.println(entry);
            sleep(1000);
        }
    }
}
