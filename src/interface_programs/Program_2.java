package interface_programs;

import java.util.ArrayList;
import java.util.HashMap;

public class Program_2 {

	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<Integer>();
		for (int i = 0; i < 1000; i++) {
			al.add(i);
		}

		long start_list = System.nanoTime();
		al.contains(900);
		long end_list = System.nanoTime();
		System.out.println(end_list - start_list);

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		for (int i = 0; i < 1000; i++) {
			al.add(i, i);
		}

		long start_map = System.nanoTime();
		map.get(900);
		long end_map = System.nanoTime();
		System.out.println(end_map - start_map);

		if (((end_list - start_list) > (end_map - start_map))) {
			System.out.println("Map");
		} else {
			System.out.println("List");
		}
	}
}
