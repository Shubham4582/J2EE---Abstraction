package thread;

public class Music_App implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub

	}

	public void play() {
		synchronized (Music_App.class) {
			for (int i = 1; i <= 5; i++) {
				System.out.println("Play " + i);
			}
		}
	}

	public void stop() {
		synchronized (Music_App.class) {
			for (int i = 1; i <= 5; i++) {
				System.out.println("Stop " + i);
			}
		}
	}
}
