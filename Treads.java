package com.threads;

public class Treads {
	public static void main(String[] args) {
//		System.out.println(Thread.currentThread().getName());
//		
//		System.out.println(Thread.activeCount());//to know the how many threas are in java
//		
//		System.out.println(Thread.currentThread().getId());
//		System.out.println(Thread.currentThread().getId());
//		System.out.println(Thread.currentThread().getPriority());
//		
		
//		
		employee th=new employee();
		th.start();
//		th.run();
		System.out.println(Thread.activeCount());
		 Customer cu=new  Customer();
		 cu.start();
		 
		
//		Thread th1=new Thread();
//		th1.start();
//		Thread th2=new Thread();
//		th2.start();
//		Thread th3=new Thread();
//		th3.start();
//		System.out.println(th.activeCount());
//		
//		
	}

}
class employee extends Thread{
	@Override
	public void run() {
		System.out.println("helloo"+ "  " +  Thread.currentThread().getName() +  "  :  " + Thread.currentThread().getId());
		
	}
	
}

class Customer extends Thread{
	@Override
	public void run() {
		System.out.println("hii" + "  " + Thread.currentThread().getName() +  "  :  " + Thread.currentThread().getId()) ;
		
	}
	
}


