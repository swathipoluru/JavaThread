package com.threads;

class V extends Thread{
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("thread running" + getName());
		}
	}
}
public class RunAndMain {
	public static void main(String[] args) {
		System.out.println("main ends");
		V v=new V();
		v.start();                   //here the main main thread is running first after that thread -0 running.
		V v1=new V();                 // if we use run()  the code will execute line by line
		v1.start();
		System.out.println("main start");
	}

}