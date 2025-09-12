package interface_programs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Program_1 {
	public static void main(String[] args) {
		List<String> al = new ArrayList<String>();
		al.add("C");
		al.add("A");
		al.add("B");
		System.out.println(al);
		Collections.sort(al);
		System.out.println(al);
	}
}
