package multithreading;

public class Thread_1 extends Thread {
	private Table t;
	private int num;

	public Thread_1(Table t, int num) {
		this.t = t;
		this.num = num;
	}

	@Override
	public void run() {
		t.print(num);
	}
}
