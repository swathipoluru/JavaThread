package com.threads;

import java.io.InterruptedIOException;

class S extends Thread{
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("thread running" + getName());
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
	}
	
}
class Counter{
	static int count=0;
	static void count() {
		count++;
	}
}
class M extends Thread {
	public void run() {
		
	for(int i=0;i<10;i++) {
		Counter.count();
		System.out.println("thread running" + getName());
		System.out.println(Counter.count);
	}
}
}
public class Join {
	public static void main(String[] args) throws InterruptedException{
		System.out.println("start");
		S s=new S();
		s.start();
		s.join();
		M s1=new M();
		s1.start();
		System.out.println(Counter.count);
		System.out.println("ends");
		
	} 
	

}
