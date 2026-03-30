package employeeDatabase;

import java.util.function.Function;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {
		//mock list of employees for test
		List<Employee> employeeList = new ArrayList<>();
		//5 dummy employees
		employeeList.add(new Employee("Alice Smith", 28, "Engineering", 85000.0, false));
		employeeList.add(new Employee("John Doe", 34, "Engineering", 120000.0, true));
		employeeList.add(new Employee("Adam Fernandez", 29, "Implementation", 65000.0, false));
		employeeList.add(new Employee("Frank Castle", 42, "Sales", 50000.0, true));
		employeeList.add(new Employee("Matthew Murdock", 30, "Support", 43000.0, false));
		
		//function interface, takes in and employee (emp) and returns out a String
		Function<Employee, String> nameAndDeptFormatter = (emp) -> {
			return "Employee: " + emp.getName().toUpperCase() + "\nDepartment: " + emp.getDepartment().toUpperCase() + "\n";
		};
		
		//turn employeeList into a List<String> using formatter
		List<String> formattedEmployees = employeeList.stream().map(nameAndDeptFormatter).toList();
		//verify results
		System.out.println("--- Formatted Employee List ---");
		
		formattedEmployees.forEach(empString -> System.out.println(empString));
		
		//Calculate average salary
		double averageSalary = employeeList.stream().mapToDouble(emp -> emp.getSalary()).average().orElse(0.0);
		System.out.println("\n--- Company Analytics ---");
		System.out.println("Average Salary: $" + averageSalary);
		
		//age filter
		List<Employee> olderEmployees = employeeList.stream().filter(emp -> emp.getAge() > 30).toList();
		System.out.println("\n--- Employees over 30 ---");
		olderEmployees.forEach(emp -> System.out.println(emp.getName().toUpperCase() + " (Age: " + emp.getAge() + ")"));
		
		//Department analytics
		Map<String, Double> avgSalaryByDept = employeeList.stream().collect(Collectors.groupingBy(emp -> emp.getDepartment(), Collectors.averagingDouble(emp -> emp.getSalary())));
		System.out.println("\n--- Average Salary By Department ---");
		avgSalaryByDept.forEach((dept, avg) -> System.out.println(dept + ": $" + avg));
		
		//parallel stream performance test
		System.out.println("\n--- Performance Test (1 Million Employees) ---");
		//generate a massive data set
		List<Employee> massiveList = new ArrayList<>();
		for (int i = 0; i < 1000000; i++) {
			massiveList.add(new Employee("Clone " + i, 30, "Tech", 50000.0, false));
		}
		//timing the standard stream
		long startTimeStandard = System.currentTimeMillis();
		massiveList.stream().mapToDouble(emp -> emp.getSalary()).average().orElse(0.0);
		long endTimeStandard = System.currentTimeMillis();
		System.out.println("Standard Stream Time: " + (endTimeStandard - startTimeStandard) + " ms");
		
		//timing the parallel stream
		long startTimeParallel = System.currentTimeMillis();
		massiveList.parallelStream().mapToDouble(emp -> emp.getSalary()).average().orElse(0.0);
		long endTimeParallel = System.currentTimeMillis();
		System.out.println("Parallel Stream Time: " + (endTimeParallel - startTimeParallel) + " ms");

	}

}
