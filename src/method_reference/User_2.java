package method_reference;

public class User_2 {

	public static void main(String[] args) {
		Demo obj = String::toUpperCase;
		System.out.println(obj.m1("Hello"));
	}
}
