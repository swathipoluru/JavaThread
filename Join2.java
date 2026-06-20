package com.threads;
class Join2 extends Thread {

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Child Thread: " + i);
            try {
            	
                Thread.sleep(2000);
                System.out.println("this is normal thread");
                
            } catch (InterruptedException e) {}
        }
    }

    public static void main(String[] args) {

        Join2 t1 = new Join2();
        t1.start();

        try {
            t1.join(); 
        } catch (InterruptedException e) {}

        System.out.println("Main Thread finished");
    }
}
