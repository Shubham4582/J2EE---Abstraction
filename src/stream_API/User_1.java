package stream_API;

import java.util.ArrayList;
import java.util.Arrays;

public class User_1 {

	public static void main(String[] args) {

		ArrayList<String> al = new ArrayList();
		al.add("Allen");
//		al.add(null);
		al.add("Miller");
//		al.add(null);
		al.add("King");
		
		Stream.of(al).forEach(System.out::println);

//		WAJP to print arraylist in uppercase
		Stream.of(al).forEach(i -> System.out.println(i.toUpperCase()));

//		WAJP to print only elements which contains "e"
		Stream.of(al).filter(i -> i.contains("e")).forEach(System.out::println);

//		WAJP to find length of all the streams in an arraylist
		Stream.of(al).map(String::length).forEach(System.out::println);

//		WAJP to remove null values from the list
//		Stream.of(al).filter(s -> s != null).forEach(System.out::println);

//		WAJP to print only the string data from an arraylist those have characters more than 4
		Stream.of(al).filter(s -> s.length() > 4).forEach(System.out::println);

//		----------------------------------------------------------------------------------------------

		ArrayList<Integer> numbers = new ArrayList<>();
		numbers.add(2);
		numbers.add(3);
		numbers.add(4);

		Stream.of(numbers).forEach(System.out::println);

//		WAJP to get list of cube of a number from an arraylist
		Stream.of(numbers).map(n -> n * n * n).forEach(System.out::println);

//		----------------------------------------------------------------------------------------------

		Integer[] numbersArray = { 2, 3, 4 };

		Arrays.stream(numbersArray).forEach(System.out::println);

//		WAJP to print only even number from the array
		Arrays.stream(numbersArray).filter(n -> n % 2 == 0).forEach(System.out::println);

//		WAJP to filter odd numbers and square them
		Arrays.stream(numbersArray).filter(n -> n % 2 != 0).map(n -> n * n).forEach(System.out::println);
	}
}