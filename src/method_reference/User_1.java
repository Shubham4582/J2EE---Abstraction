package method_reference;

import java.util.ArrayList;
import java.util.function.Consumer;

public class User_1 {

	public static void main(String[] args) {

//		Demo obj = Test::print;
//		obj.m1();

//		Test obj = new Test();
//		Demo obj1 = obj::print;
//		obj1.m1();

		ArrayList al = new ArrayList();
		al.add(10);
		al.add(20);
		al.add(30);

		Consumer c = System.out::println;
		al.forEach(c);

		Consumer c1 = (i) -> {
			System.out.println(i);
		};
		al.forEach(c1);
	}
}
