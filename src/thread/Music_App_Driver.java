package thread;

public class Music_App_Driver {
	public static void main(String[] args) {

		Music_App musicApp = new Music_App();

		Thread t1 = new Thread(() -> musicApp.play());
		Thread t2 = new Thread(() -> musicApp.stop());

		t1.start();
		t2.start();
	}
}
