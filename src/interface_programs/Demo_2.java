package interface_programs;

import java.util.ArrayList;
import java.util.Iterator;

public class Demo_2 {

	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(1);
		al.add(30);
		al.add(-1);

		Iterator<Integer> i = al.iterator();

		while (i.hasNext()) {
			al.remove(al.get(0));
			System.out.println(i.next());
		}
	}
}
