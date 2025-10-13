package stream_Employee_example;

class Employee {
	private int id;
	private String name;
	private String city;
	private int age;
	private String gender;
	private String department;
	private int yearOfJoining;
	private double salary;

	public Employee(int id, String name, String city, int age, String gender, String department, int yearOfJoining,
			double salary) {
		this.id = id;
		this.name = name;
		this.city = city;
		this.age = age;
		this.gender = gender;
		this.department = department;
		this.yearOfJoining = yearOfJoining;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getCity() {
		return city;
	}

	public int getAge() {
		return age;
	}

	public String getGender() {
		return gender;
	}

	public String getDepartment() {
		return department;
	}

	public int getYearOfJoining() {
		return yearOfJoining;
	}

	public double getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return String.format(
				"Employee{id=%d, name='%s', city='%s', age=%d, gender='%s', dept='%s', year=%d, salary=%.2f}", id, name,
				city, age, gender, department, yearOfJoining, salary);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof Employee))
			return false;

		Employee emp = (Employee) o;
		return id == emp.id && age == emp.age && yearOfJoining == emp.yearOfJoining
				&& Double.compare(emp.salary, salary) == 0 && name.equals(emp.name) && city.equals(emp.city)
				&& gender.equals(emp.gender) && department.equals(emp.department);
	}

	@Override
	public int hashCode() {
		return java.util.Objects.hash(id, name, city, age, gender, department, yearOfJoining, salary);
	}
}
