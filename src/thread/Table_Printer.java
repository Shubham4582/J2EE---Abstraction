package thread;

class Table_Printer extends Thread {
	private int num;

	public Table_Printer(int num) {
		this.num = num;
	}

	public void run() {
		for (int i = 1; i <= 10; i++) {
			System.out.println(num + " x " + i + " = " + (num * i));
		}
	}

	public static void main(String[] args) {
		Table_Printer table_3 = new Table_Printer(3);
		Table_Printer table_5 = new Table_Printer(5);
		table_3.start();
		table_5.start();
	}
}
