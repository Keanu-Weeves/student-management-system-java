import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

public class Student {
	private String studentName;
	private int studentId;
	private int studentAge;
	private HashMap<String, Double> courseGrades;
	
	public Student(String studentName, int studentId, int studentAge) {
		this.studentName = studentName;
		this.studentId = studentId;
		this.studentAge = studentAge;
		this.courseGrades = new HashMap<>();
	}
	
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	
	public void setStudentAge(int studentAge) {
		this.studentAge = studentAge;
	}
	
	public void addCourseGrade(String courseName, Double grade) {
		this.courseGrades.put(courseName, grade);
	}
	
	public String getEnrolledCourseNames() {
		if (this.courseGrades.isEmpty()) {
			return "None";
		}
		return String.join(", ", this.courseGrades.keySet());
	}
	
	public String getStudentName() {
		return this.studentName;
	}
	
	public int getStudentId() {
		return this.studentId;
	}
	
	public int getStudentAge() {
		return this.studentAge;
	}
	
	public List<String> getCourseList() {
		return new ArrayList<>(this.courseGrades.keySet());
	}
	
	public HashMap<String, Double> getCourseGrades() {
		return this.courseGrades;
	}
	
	public String getFormattedGPA() {
		if (this.courseGrades.isEmpty()) {
			return "N/A";
		}
		
		double total = 0;
		for (Double grade : this.courseGrades.values()) {
			total += grade;
		}
		
		double average = total / this.courseGrades.size();
		//formatting for clean grade
		return String.format("%.2f", average);
	}
	
	@Override
	public String toString() {
		return this.getStudentName();
	}
}
