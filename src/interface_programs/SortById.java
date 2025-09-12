package interface_programs;

import java.util.Comparator;

public class SortById implements Comparator {

	@Override
	public int compare(Object o1, Object o2) {
		Student s1 = (Student) o1;
		Student s2 = (Student) o2;
		// TODO Auto-generated method stub
		return s1.getId() - s2.getId();
	}

}
