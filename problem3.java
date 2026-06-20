package com.threads;

class X implements Runnable{
	public void run(){
		System.out.println(Thread.currentThread().getName() + Thread.currentThread().getPriority());
	}

	
}

public class problem3{
	public static void main(String[] args) {
		X x=new X();
		Thread t=new Thread(x);
		t.start();
	
		Thread t1=new Thread(x);
		t1.start();
	

}
}
