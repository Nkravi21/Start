
class Mythread extends Thread{
	public void run() {
		for(int i=1;i<=3;i++) {
			System.out.println("child thread is:"+i);
		}
	}
}




public class Main {

	public static void main(String[] args) {
		Mythread t=new Mythread();
		t.start();
		for(int i=1;i<=3;i++) {
			System.out.println("Main thread is:"+i);
		}

	}

}
