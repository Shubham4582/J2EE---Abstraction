package interface_programs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class User_1 {
	public static void main(String[] args) {
		Student s1 = new Student(101, "King", "President");
		Student s2 = new Student(103, "Allen", "Worker");
		Student s3 = new Student(102, "Miller", "Teacher");

		ArrayList<Student> al = new ArrayList<Student>();
		al.add(s1);
		al.add(s2);
		al.add(s3);

//		System.out.println(al);
//		Collections.sort(al);
//		System.out.println(al);
//		Collections.sort(al, new SortByName());
//		System.out.println(al);
//		Collections.sort(al, new SortById());
//		System.out.println(al);

		Comparator<Student> SortById = new Comparator<Student>() {

			@Override
			public int compare(Student s1, Student s2) {
				return s1.getId() - s2.getId();
			}

		};
		System.out.println(al);
		Collections.sort(al, SortById);
		System.out.println(al);

		Comparator<Student> SortByName = new Comparator<Student>() {

			@Override
			public int compare(Student s1, Student s2) {
				return s1.getName().compareTo(s2.getName());
			}

		};
		System.out.println(al);
		Collections.sort(al, SortByName);
		System.out.println(al);

	}
}
