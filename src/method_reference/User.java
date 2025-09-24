package method_reference;

import java.util.ArrayList;

public class User {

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
		al.add(40);
		al.add(50);

		al.forEach(null);
	}
}
