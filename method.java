package com.threads;

class ThreadMethods extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName() + " " + i);
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {}
        }
    }

public class method {

public static void main(String[] args) {
	ThreadMethods t1 = new ThreadMethods();
    ThreadMethods t2 = new ThreadMethods();
    t1.setName("Thread-1");
    t2.setName("Thread-2");
    t1.start();
    t2.start();
}
	
}
}