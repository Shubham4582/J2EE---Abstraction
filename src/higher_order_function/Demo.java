package higher_order_function;

public class Demo {

	public static void forEach(int[] a, Consumer c) {
		for (int i : a) {
			c.accept(i);
		}
	}
}
