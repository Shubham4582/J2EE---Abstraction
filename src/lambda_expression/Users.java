package lambda_expression;

public class Users {

	public static void main(String[] args) {
		Demo obj = (int a) -> {
			System.out.println("Hello");
			return 10;
		};
		System.out.println(obj);
		obj.m1(10);
	}
}
