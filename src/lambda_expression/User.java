package lambda_expression;

public class User {

	public static void main(String[] args) {

		Employee e = new Employee(1, "Allen");
		Predicate<Employee> obj = (a) -> {
			return a.getName().startsWith("A");
		};
		System.out.println(obj.apply(e));

		Predicate<String> s = (x) -> {
			return x.contains("a");
		};
		System.out.println(s.apply("cda"));

		Predicate<Integer> i = (x) -> {
			return x % 2 == 0;
		};
		System.out.println(i.apply(10));
	}
}
