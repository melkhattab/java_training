package com.training.thread;

import java.util.List;

public class ThreadMainApp {
    public static void main(String[] args) throws InterruptedException {
        List<String> fruits = List.of("Banana","Orange","Kiwi","Pineapple","Melon");
        System.out.println("Main thread start");
        FirstThread firstThread = new FirstThread(fruits);
        firstThread.start();
        System.out.println("Main thread end");
    }
}
