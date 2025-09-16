package interface_programs;

public class Demo_1 {
	public static void main(String[] args) {

		A obj = new A() {

			@Override
			public void show() {
				System.out.println("Test show()");
			}

			@Override
			public void test() {
				System.out.println("Test test()");
			}

			@Override
			public void demo() {
				System.out.println("Test demo()");
			}
		};
		obj.show();
		obj.test();
		obj.demo();
	}
}
