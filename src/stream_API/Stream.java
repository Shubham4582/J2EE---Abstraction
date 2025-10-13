package stream_API;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Stream<T> {

	private ArrayList<T> al;

	private Stream(ArrayList<T> al) {
		this.al = al;
	}

	public static <T> Stream<T> of(ArrayList<T> al) {
		return new Stream<T>(al);
	}

	// forEach method
	public void forEach(Consumer<T> c) {
		for (T i : al) {
			c.accept(i);
		}
	}

	// filter method
	public Stream<T> filter(Predicate<T> p) {
		ArrayList<T> temp = new ArrayList<>();
		for (T i : al) {
			if (p.test(i)) {
				temp.add(i);
			}
		}
		return new Stream<T>(temp);
	}

	// map method
	public <R> Stream<R> map(Function<T, R> f) {
		ArrayList<R> temp = new ArrayList<>();
		for (T i : al) {
			temp.add(f.apply(i));
		}
		return new Stream<R>(temp);
	}
}
