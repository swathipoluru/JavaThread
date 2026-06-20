package com.threads;

class A extends Thread{
	@Override
	public void run() {
//		Thread.currentThread().setPriority(3);
//		System.out.println( getName()+" "+getPriority() + " "+getPriority());
		System.out.println( Thread.currentThread().getName());
	}
}



public class Problem1 {
	public static void main(String[] args) {
	   A a=new A();
	   a.run();
	   A a1=new A();
	   a1.setName("swathi");
	   a.setPriority(6);
	   a1.start();
	}

}
