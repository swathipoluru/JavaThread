package com.threads;

class Calculate{
	static int count=0;
public static void counter() {
	count++;
}
}

class thread extends Thread{
	public void run() {
		for(int i=0;i<10;i++) {
			Calculate.counter();
			System.out.println( "thread" + " " +Calculate.count);
		}
	}
}


public class join1 {
	public static void main(String[] args) throws InterruptedException {
		System.err.println("main start");
		thread t=new thread();
		t.start();
		t.join();
		System.err.println("main end");
	
		
	}

}
