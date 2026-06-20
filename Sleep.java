package com.threads;

public class Sleep extends Thread{
	public static void main(String[] args) {
		System.out.println("this is 3rd thread");
		Sleep s=new Sleep();
		s.thread();
		
	}
	public static void thread() {
		System.out.println("1st thread");
		try {
			Thread.sleep(2000);
			System.out.println("2nd thread");
			
		}catch(InterruptedException e){
			e.getMessage();			
		}
		System.out.println("this is 4th thread");
	}

}
