package com.multithreading.executorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CachedThreadPool {

    public static void main(String[] args) {
        try(ExecutorService executorService = Executors.newCachedThreadPool()){
            for(int i=0;i<10;i++){
                executorService.execute(new Task(i));
            }
        }
    }

}

 class Tasks implements Runnable{

    private final int taskId;

    public Tasks(int taskId){
        this.taskId=taskId;
    }

    @Override
    public void run() {
        System.out.println("Task : " + taskId + " " +  Thread.currentThread().getName());
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}