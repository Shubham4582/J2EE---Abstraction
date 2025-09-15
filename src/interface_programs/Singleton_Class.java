
// Q. Design a class where only one employee object will be created

package interface_programs;

// Singleton Employee class
public class Singleton_Class {
	// Step 1: Create a private static instance of the class
	private static Singleton_Class instance;

	// Step 2: Make the constructor private so that no one can create an object
	// directly
	private Singleton_Class() {
		System.out.println("Employee object created.");
	}

	// Step 3: Provide a public method to return the single instance
	public static Singleton_Class getInstance() {
		if (instance == null) {
			instance = new Singleton_Class();
		}
		return instance;
	}

	// Example method
	public void showDetails() {
		System.out.println("I am the only Employee object!");
	}

	// Test class
	public static void main(String[] args) {
		Singleton_Class e1 = Singleton_Class.getInstance();
		Singleton_Class e2 = Singleton_Class.getInstance();

		e1.showDetails();

		// Check if both references point to the same object
		System.out.println("e1 hashcode: " + e1.hashCode());
		System.out.println("e2 hashcode: " + e2.hashCode());

		if (e1 == e2) {
			System.out.println("Both are the same instance.");
		} else {
			System.out.println("Different instances exist.");
		}
	}
}
