package method_reference;

import java.util.ArrayList;

public class User_2 {

	public static void main(String[] args) {

		Demo_2 obj = String::toUpperCase;
		System.out.println(obj.m1("Hello"));

		ArrayList<String> al = new ArrayList();
		al.add("a");
		al.add("b");
		al.add("c");
		al.add("d");

		al.replaceAll(String::toUpperCase);
		System.out.println(al);

		al.forEach(System.out::println);
	}
}
