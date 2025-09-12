package interface_programs;

import java.util.PriorityQueue;

public class Program_3 {
	public static void main(String[] args) {
		PriorityQueue<Integer> q = new PriorityQueue();
		q.add(10);
		q.add(30);
		q.add(1);
		q.add(20);
		q.add(3);
		System.out.println(q);
		// peek - used to get nth minimum value
		System.out.println(q.peek());
		// poll - used to get nth maximum value
		int min = 0;
		int n = 4;
		for (int i = 0; i < n; i++) {
			min = q.poll();
		}
		System.out.println(min);
	}
}
