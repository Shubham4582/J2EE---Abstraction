package interface_programs;

public class Runtime_Class {

	public static void main(String[] args) {
		Runtime obj = Runtime.getRuntime();
		try {
			obj.exec("notepad");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
