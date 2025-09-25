package method_reference;

import java.util.function.Supplier;

public class User_4 {

	public static void main(String[] args) {
		Supplier<Student_2> s = Student_2::new;
		s.get();
	}
}
