package Thrad;

public class MThread1 implements Runnable {
	
	public void run() {
		for(int i=1;i<4;i++) {
			System.out.println(i+"is"+Thread.currentThread().getName());
		}
	}
	

	public static void main(String[] args) {
		MThread1 m1=new MThread1();
		Thread t=new Thread(m1);
		Thread t1=new Thread(m1);
		t.start();
		t1.start();
		t1.setName("Threadd");

	}

}
