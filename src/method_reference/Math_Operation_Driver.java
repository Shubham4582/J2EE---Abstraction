package method_reference;

public class Math_Operation_Driver {

	public static void main(String[] args) {
		Number n1 = Math_Operation::add_5;
		System.out.println(n1.num(10));

		Number n2 = Math_Operation::subtract_5;
		System.out.println(n2.num(10));

		Number n3 = Math_Operation::multiply_5;
		System.out.println(n3.num(10));

		Number n4 = Math_Operation::divide_5;
		System.out.println(n4.num(10));
	}
}
