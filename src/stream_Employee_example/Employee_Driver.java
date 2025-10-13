package stream_Employee_example;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Employee_Driver {
	public static void main(String[] args) {
		List<Employee> emp = generateSampleEmployees();

		// print all distinct employees
		emp.stream().distinct().forEach(System.out::println);

		// count employees with salary > 50000
		System.out.println(emp.stream().filter(e -> e.getSalary() > 50000).count());

		// Sort employees by their ID in ascending order
		emp.stream().sorted((e1, e2) -> e1.getId() - e2.getId()).forEach(System.out::println);

		// count employees in each department
		Map<Object, Long> res = emp.stream()
				.collect(Collectors.groupingBy(e -> e.getDepartment(), Collectors.counting()));
		System.out.println(res);

		Map<Object, List<Employee>> res_2 = emp.stream().collect(Collectors.groupingBy(e -> e.getDepartment()));
		System.out.println(res_2);
	}

	public static List<Employee> generateSampleEmployees() {
		List<Employee> employees = new ArrayList<>();

		employees.add(new Employee(5, "Ethan", "Delhi", 40, "Male", "Admin", 2010, 75000));
		employees.add(new Employee(6, "Fiona", "Mumbai", 32, "Female", "HR", 2013, 57000));
		employees.add(new Employee(7, "George", "Chennai", 29, "Male", "Sales", 2019, 50000));
		employees.add(new Employee(1, "Alice", "Chennai", 28, "Female", "IT", 2018, 60000));
		employees.add(new Employee(2, "Bob", "Bangalore", 35, "Male", "HR", 2015, 55000));
		employees.add(new Employee(8, "Hannah", "Bangalore", 31, "Female", "IT", 2017, 68000));
		employees.add(new Employee(9, "Ian", "Pune", 34, "Male", "Finance", 2012, 72000));
		employees.add(new Employee(10, "Julia", "Hyderabad", 27, "Female", "IT", 2021, 61000));
		employees.add(new Employee(3, "Charlie", "Hyderabad", 30, "Male", "Finance", 2016, 58000));
		employees.add(new Employee(4, "Diana", "Pune", 26, "Female", "IT", 2020, 62000));
		employees.add(new Employee(5, "Ethan", "Delhi", 40, "Male", "Admin", 2010, 75000));

		return employees;
	}
}
