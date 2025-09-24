package lambda_expression;

@FunctionalInterface
public interface Predicate<T> {

	public boolean apply(T a);
}
