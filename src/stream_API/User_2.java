package stream_API;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class User_2 {

	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList();

		for (int i = 0; i > 100; i++) {
			al.add(i + 2);
		}
		System.out.println(al);

		al.stream().filter(i -> i > 30).forEach(System.out::println);

		long c = al.stream().filter(i -> i > 30).count();
		System.out.println(c);

//		----------------------------------------------------------------------------------------------

		ArrayList<String> al_2 = new ArrayList();

		for (int i = 0; i < 10; i++) {
			al_2.add(i + 2 + "");
		}
		al_2.add("");
		al_2.add("");

		System.out.println(al_2);

		List<String> res_2 = al_2.stream().filter(i -> i != "").collect(Collectors.toList());
		System.out.println(res_2);

//		----------------------------------------------------------------------------------------------

		ArrayList<Integer> al_3 = new ArrayList<>();
		al_3.add(10);
		al_3.add(2);
		al_3.add(-1);
		al_3.add(15);
		al_3.add(-4);

		System.out.println(al_3);

		Optional<Integer> res_3 = al_3.stream().max((a, b) -> a - b);
		System.out.println(res_3.isPresent());
		System.out.println(res_3.get());
	}
}
