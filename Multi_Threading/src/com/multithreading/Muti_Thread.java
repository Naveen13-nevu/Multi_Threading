package com.multithreading;

class Book implements Runnable{
	
	public void run() {
		
		for(int i=1;i<=5;i++) {
			System.out.println("Updating DB");
			try {
				
				Thread.sleep(1000);
			}
			catch(Exception e){
				e.printStackTrace();
			}
		}
	} 
}

class Num{
	void print() {
		for(int i=1;i<=5;i++) {
			System.out.println(i);
		}
	}
}

public class Muti_Thread {

	public static void main(String[] args) throws InterruptedException {
		
		Runnable book = new Book();
		Num num = new Num();
		
		Thread t1 = new Thread(book);
		
		t1.start();
		num.print();
		t1.join();
		System.out.println("Program Ends....");

	}

}
