import java.util.ArrayList;



public class Course {

	private String courseName;
	private int courseId;
	private String courseProfessor;
	private ArrayList<Student> enrolledStudents;


	public Course(String courseName, int courseId, String courseProfessor) {

		this.courseName= courseName;
		this.courseId = courseId;
		this.courseProfessor = courseProfessor;
		this.enrolledStudents = new ArrayList<>();
	}


	public void setCourseName(String courseName) {

		this.courseName = courseName;
	}


	public void setCourseId(int courseId) {

		this.courseId = courseId;
	}


	public void setCourseProfessor(String courseProfessor) {

		this.courseProfessor = courseProfessor;
	}


	public void enrollStudent(Student newStudent) {
		
	    this.enrolledStudents.add(newStudent);
	}


	public String getCourseName() {

		return this.courseName;
	}


	public int getCourseId() {

		return this.courseId;
	}


	public String getCourseProfessor() {

		return this.courseProfessor;
	}


	public ArrayList<Student> getEnrolledStudents() {

		return this.enrolledStudents;
	}

}

