package com.threads;
class B implements Runnable{
public void run() {
	System.out.println(Thread.currentThread().getName()+Thread.currentThread().getPriority());
}

}

public class problem2 {
	public static void main(String[] args) {
		B b=new B();
		Thread t=new Thread(b); 
		t.start();
		t.setName("hii");
	}

}

