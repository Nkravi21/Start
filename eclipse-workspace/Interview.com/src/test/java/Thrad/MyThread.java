package Thrad;

public class MyThread extends Thread {
	
	public  void run() {
		for(int i=1;i<4;i++) {
			System.out.println("child Thread is:"+i);
		}
	}

	public static void main(String[] args) {
		MyThread t1=new MyThread();
		t1.start();
		for(int i=1;i<4;i++) {
			System.out.println("Mian thread is:"+i);
		}

	}

}
