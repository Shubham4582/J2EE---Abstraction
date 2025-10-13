package multithreading;

public class User {

	public static void main(String[] args) {
		Table t = new Table();
		Thread_1 t1 = new Thread_1(t,3);
		Thread_1 t2 = new Thread_1(t,5);
		
		t1.start();
		t2.start();
	}
}
