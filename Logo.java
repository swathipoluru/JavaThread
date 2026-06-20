package com.threads;

public class Logo extends Thread{
	public static void main(String[] args) {
		Logo l=new Logo();
		l.start();
		System.out.println("thread 1 started");
		l.setName("thdead-1");
		
		Logo l2=new Logo();
		l2.start();
		
	}
	public void run() {
		System.out.println("this is 2nd thread");
		System.out.println(getName() + " "+ getPriority() );
		System.out.println(currentThread());
	}

}
