package com.threads;

public class runnableinterface {
	public static void main(String[] args) {
		Runnable r= ()->System.out.println("helloo");
	
		Thread s=new Thread(r);
		s.start();
		

}
}
