package higher_order_function;

@FunctionalInterface
public interface Consumer<T> {

	public void accept(T a);
}
