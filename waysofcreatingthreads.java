package com.threads;

// by using extends of thread class

class Dog extends Thread{
	public void run() {
		System.out.println("hello world");
		
	}
	
}
public class waysofcreatingthreads {
	public static void main(String[] args) {
	   Dog d=new Dog();
	   Thread t=new Thread();
	   d.start();
	   Dog d1=new Dog();
	   d1.start();
	
	}
	
		
	}
