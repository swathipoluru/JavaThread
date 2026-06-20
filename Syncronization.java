package com.threads;

class counter {
	static int count=0;
	public synchronized void counter() {
		count++;
		System.out.println(count);
	}
}

public class Syncronization extends Thread 
{
	public void run() {
		counter c=new counter();
		for(int i=0;i<10;i++) {
			c.counter();
		}
	}
	
	
	public static void main(String[] args) {
		System.out.println(counter.count);
		Syncronization  s=new Syncronization();
		s.start();
		Syncronization  s1=new Syncronization();
		s1.start();
		System.out.println(counter.count);
	}

}
