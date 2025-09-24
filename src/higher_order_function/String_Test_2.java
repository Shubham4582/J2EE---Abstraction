package higher_order_function;

import java.util.ArrayList;

public class String_Test_2 {
	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		al.add("Shivaram");
		al.add("Ram");
		al.add("Shankar");
		al.add("Akshya");
		al.add("sam");
		String_Operation<String> s1 = s -> System.out.println(s.toUpperCase());
		String_Test_1.String_Operation(al, s1);

		String_Operation<String> s2 = s -> System.out.println(s.charAt(0));
		String_Test_1.String_Operation(al, s2);
	}
}