package higher_order_function;

public class User {

	public static void main(String[] args) {
		int[] arr = { 10, 30, 60, -1, 4 };

		Consumer<Integer> c = (i) -> {
			System.out.println(i * i);
		};
		Demo.forEach(arr, c);
	}
}
