package com.multithreading;


class Table{
	synchronized void printTable(int n ) {
		
		for(int i=1;i<=5;i++) {
			System.out.println(n * i);
			try {
				Thread.sleep(1000);
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
		
	}
}

public class Multi_Threading_Sync {

	public static void main(String[] args) {
		
		Table t = new Table();
		
		Thread t1 = new Thread() {
			public void run() {
				t.printTable(5);
			}
		};
		
		Thread t2 = new Thread() {
			public void run() {
				t.printTable(5);
			}
		};
		
		t1.start();
		
		t2.start();
		
	}

}
