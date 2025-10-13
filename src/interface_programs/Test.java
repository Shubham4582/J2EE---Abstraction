package interface_programs;

public class Test {

	private int a;

	private Test() {
	}

	private Test(int a) {
		this.a = a;
	}

	static Test obj;

	public static Test getTest() {
		if (obj == null) {
			return new Test();
		}
		return obj;
	}

	public int getA() {
		return a;
	}
}
