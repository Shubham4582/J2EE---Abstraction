package stream_API;

import java.util.ArrayList;

public class User {

	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(30);

		Stream.of(al).forEach(i -> {
			System.out.println(i);
		});
		
		Stream.of(al).forEach(i -> {
			System.out.print(i * 2 + " ");
		});
	}
}
