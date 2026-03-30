package employeeDatabase;

public class Employee {
	private String name;
	private int age;
	private String department;
	private double salary;
	private boolean isSupervisor;
	
	public Employee(String name, int age, String department, double salary, boolean isSupervisor) {
		this.name = name;
		this.age = age;
		this.department = department;
		this.salary = salary;
		this.setSupervisor(isSupervisor);
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	public void setDepartment(String department) {
		this.department = department;
	}
	
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public void setSupervisor(boolean isSupervisor) {
		this.isSupervisor = isSupervisor;
	}

	public boolean getIsSupervisor() {
		return isSupervisor;
	}
	
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	
	public String getDepartment() {
		return department;
	}
	
	public double getSalary() {
		return salary;
	}



}
