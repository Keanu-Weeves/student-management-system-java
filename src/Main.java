import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
	
	private ObservableList<Student> studentList = FXCollections.observableArrayList();
	private ObservableList<Course> courseList = FXCollections.observableArrayList();
	private TextField nameInput;
	private TextField idInput;
	private TextField ageInput;
	private Button addBtn;
	private Button updateBtn;
	private TextField courseName;
	private TextField courseId;
	private TextField courseProfessor;
	private Button addCourseBtn;
	private Button updateCourseBtn;
	private ComboBox<Student> gradesStudentDropdown;
	private ComboBox<String> gradesCourseDropdown;
	private TextField gradeInput;
	private Button assignGradeBtn;
	private Label gpaLabel;

    @Override
    public void start(Stage primaryStage) {
        
        //Main Container
        TabPane tabPane = new TabPane();
        //prevents the user from accidentally clicking an "X" and closing a tab
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE); 

        //Three Tabs
        Tab studentTab = new Tab("Students");
        Tab courseTab = new Tab("Enrollment");
        Tab addCourseTab = new Tab("Courses");
        
        VBox enrollmentLayout = createEnrollmentLayout();
        courseTab.setContent(enrollmentLayout);
        Tab gradeTab = new Tab("Grades");
        
        VBox gradesLayout = createGradesLayout();
        gradeTab.setContent(gradesLayout);

        //layout container for the inside of the Student Tab
        //VBox stacks vertically
        VBox studentLayout = new VBox(10); // 10 pixels of spacing between items
        
        HBox formRow = createStudentFormRow();
        studentLayout.getChildren().add(formRow);
        
        
        TableView<Student> studentTable = createStudentTable();
        studentLayout.getChildren().add(studentTable);

        //layout inside the tab
        studentTab.setContent(studentLayout);
        
        VBox addCourseLayout = createCourseLayout();
        addCourseTab.setContent(addCourseLayout);

        //Add all the tabs to the main TabPane
        tabPane.getTabs().addAll(studentTab, addCourseTab, courseTab, gradeTab);

        //Set the Scene and Show the Window
        Scene scene = new Scene(tabPane, 800, 600);
        
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
        
        primaryStage.setTitle("Student Management System");
        primaryStage.setScene(scene);
        Student s1 = new Student("Gandalf", 101, 250);
        Student s2 = new Student("Alan Turing", 102, 26);
        studentList.addAll(s1, s2);
        
        Course c1 = new Course("Programming", 1102, "Jabareen");
        Course c2 = new Course("English 2", 1103, "King");
        Course c3 = new Course("Algebra", 1201, "Victor");
        Course c4 = new Course("Ethics", 1401, "Cooley");
        courseList.addAll(c1, c2, c3, c4);
        primaryStage.show();
    }
    
    private HBox createStudentFormRow() {
    	//inputs
    	nameInput = new TextField();
    	nameInput.setPromptText("Student Name");
    	
    	idInput = new TextField();
    	idInput.setPromptText("Student ID");
    	
    	ageInput = new TextField();
    	ageInput.setPromptText("Age");
    	
    	addBtn = new Button("Add Student");
    	addBtn.getStyleClass().add("primary-btn");
    	
    	updateBtn = new Button("Update");
    	updateBtn.getStyleClass().add("secondary-btn");
    	updateBtn.setDisable(true);
    	updateBtn.setOnAction(event -> {
    		try {
    			int targetId = Integer.parseInt(idInput.getText());
    			//find student in master list
    			for (Student student : studentList) {
    				if (student.getStudentId() == targetId) {
    					//update
    					student.setStudentName(nameInput.getText());
    					student.setStudentAge(Integer.parseInt(ageInput.getText()));
    					//redraw table
    					studentList.set(studentList.indexOf(student),  student);
    					break;
    				}
    			}
    			//reset UI
    			nameInput.clear();
    			idInput.clear();
    			ageInput.clear();
    			updateBtn.setDisable(true);
    			addBtn.setDisable(false);
    			
    		} catch (NumberFormatException e) {
    			Alert errorAlert = new Alert(Alert.AlertType.ERROR);
    			errorAlert.setHeaderText("Invalid Input");
    			errorAlert.setContentText("Please ensure Age is a valid number.");
    			errorAlert.showAndWait();
    		}
    	});
    	
    	addBtn.setOnAction(event -> {
    		try {
    			String name = nameInput.getText();
    			//check if name is blank
    			if (name.trim().isEmpty()) {
    				Alert alert = new Alert(Alert.AlertType.WARNING);
    				alert.setHeaderText("Missing information");
    				alert.setContentText("Student name is required.");
    				alert.showAndWait();
    			}
    			//looks like java text fields return strings, so parsing numbers
    			int id = Integer.parseInt(idInput.getText());
    			int age = Integer.parseInt(ageInput.getText());
    			
    			//creating new student object
    			Student newStudent = new Student(name, id, age);
    			
    			//add to master list for auto-update
    			studentList.add(newStudent);
    			
    			Alert success = new Alert(Alert.AlertType.INFORMATION);
    			success.setHeaderText("Success");
    			success.setContentText("Student '" + name + "'added successfully.");
    			success.showAndWait();
    			
    			//clear the fields for next input
    			nameInput.clear();
    			idInput.clear();
    			ageInput.clear();
    					
    		} catch (NumberFormatException e) {
    			Alert errorAlert = new Alert(Alert.AlertType.ERROR);
    			errorAlert.setHeaderText("Invalid Input");
    			errorAlert.setContentText("Please ensure ID and Age are valid numbers.");
    			errorAlert.showAndWait();
    		}
    	});
    	
    	HBox row = new HBox(10);
    	row.getChildren().addAll(nameInput, idInput, ageInput, addBtn, updateBtn);
    	
    	return row;
    }
    
    private VBox createCourseLayout() {
    	//inputs
    	courseName = new TextField();
    	courseName.setPromptText("Course Name");
    	
    	courseId = new TextField();
    	courseId.setPromptText("Course ID");
    	
    	courseProfessor = new TextField();
    	courseProfessor.setPromptText("Course Professor");
    	
    	addCourseBtn = new Button("Add Course");
    	addCourseBtn.getStyleClass().add("primary-btn");
    	
    	updateCourseBtn = new Button("Update");
    	updateCourseBtn.getStyleClass().add("secondary-btn");
    	updateCourseBtn.setDisable(true);
    	updateCourseBtn.setOnAction(event -> {
    		try {
    			int targetId = Integer.parseInt(courseId.getText());
    			//find course in master list
    			for (Course course : courseList) {
    				if (course.getCourseId() == targetId) {
    					//update
    					course.setCourseName(courseName.getText());
    					course.setCourseId(Integer.parseInt(courseId.getText()));
    					course.setCourseProfessor(courseProfessor.getText());
    					//redraw table
    					courseList.set(courseList.indexOf(course),  course);
    					break;
    				}
    			}
    			//reset UI
    			courseName.clear();
    			courseId.clear();
    			courseProfessor.clear();
    			updateCourseBtn.setDisable(true);
    			addCourseBtn.setDisable(false);
    			
    		} catch (NumberFormatException e) {
    			Alert errorAlert = new Alert(Alert.AlertType.ERROR);
    			errorAlert.setHeaderText("Invalid Input");
    			errorAlert.setContentText("Please ensure Course ID is a valid number.");
    			errorAlert.showAndWait();
    		}
    	});
    	
    	addCourseBtn.setOnAction(event -> {
    		try {
    			String name = courseName.getText();
    			String professor = courseProfessor.getText();
    			
    			if (name.trim().isEmpty() || professor.trim().isEmpty()) {
    				Alert alert = new Alert(Alert.AlertType.WARNING);
    				alert.setHeaderText("Missing Information");
    				alert.setContentText("Please fill in all fields");
    				alert.showAndWait();
    			}
    			//looks like java text fields return strings, so parsing numbers
    			int id = Integer.parseInt(courseId.getText());
    			
    			//creating new course object
    			Course newCourse = new Course(name, id, professor);
    			
    			//add to master list for auto-update
    			courseList.add(newCourse);
    			
    			Alert success = new Alert(Alert.AlertType.INFORMATION);
    			success.setHeaderText("Success");
    			success.setContentText("Course: '" + name + "',\nID: " + id + "',\nProfessor: " + professor + "'\n added successfully.");
    			
    			//clear the fields for next input
    			courseName.clear();
    			courseId.clear();
    			courseProfessor.clear();
    					
    		} catch (NumberFormatException e) {
    			Alert errorAlert = new Alert(Alert.AlertType.WARNING);
    			errorAlert.setHeaderText("Invalid Input");
    			errorAlert.setContentText("Please ensure ID is a valid number.");
    			errorAlert.showAndWait();
    		}
    	});
    	
    	HBox row = new HBox(10);
    	row.getChildren().addAll(courseName, courseId, courseProfessor, 
    			addCourseBtn, updateCourseBtn);
    	
    	TableView<Course> courseTable = createCourseTable();
    	
    	//VBox to stack
    	VBox layout = new VBox(10);
    	layout.getChildren().addAll(row, courseTable);
    	
    	return layout;
    }

    private TableView<Student> createStudentTable() {
    	//empty table to hold student objects
    	TableView<Student> table = new TableView<>();
    	
    	//name column
    	TableColumn<Student, String> nameCol = new TableColumn<>("Name");
    	//look for getter in student class
    	nameCol.setCellValueFactory(new PropertyValueFactory<>("studentName"));
    	nameCol.setMinWidth(200);
    	//id column
    	TableColumn<Student, Integer> idCol = new TableColumn<>("Student ID");
    	idCol.setCellValueFactory(new PropertyValueFactory<>("studentId"));
    	idCol.setMinWidth(150);
    	//age column
    	TableColumn<Student, Integer> ageCol = new TableColumn<>("Age");
    	ageCol.setCellValueFactory(new PropertyValueFactory<>("studentAge"));
    	ageCol.setMinWidth(100);
    	//course column
    	TableColumn<Student, String> coursesCol = new TableColumn<>("Enrolled Courses");
    	coursesCol.setCellValueFactory(new PropertyValueFactory<>("enrolledCourseNames"));
    	coursesCol.setMinWidth(250);
    	//add to table
    	table.getColumns().add(nameCol);
    	table.getColumns().add(idCol);
    	table.getColumns().add(ageCol);
    	table.getColumns().add(coursesCol);
    	
    	table.setItems(studentList);
    	
    	table.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
    		//if row is clicked newValue is not null
    		if (newValue != null) {
    			//throw data into text fields
    			nameInput.setText(newValue.getStudentName());
    			//text fields only take strings
    			idInput.setText(String.valueOf(newValue.getStudentId()));
    			ageInput.setText(String.valueOf(newValue.getStudentAge()));
    			//flip the buttons
    			updateBtn.setDisable(false);
    			addBtn.setDisable(true);
    		}
    	});
    	
    	return table;
    }
    
    private TableView<Course> createCourseTable() {
    	TableView<Course> table = new TableView<>();
    	//course ID column
    	TableColumn<Course, Integer> idCol = new TableColumn<>("Course ID");
    	idCol.setCellValueFactory(new PropertyValueFactory<>("courseId"));
    	idCol.setMinWidth(100);
    	
    	//course name column
    	TableColumn<Course, String> nameCol = new TableColumn<>("Course Name");
    	nameCol.setCellValueFactory(new PropertyValueFactory<>("courseName"));
    	nameCol.setMinWidth(200);
    	
    	//professor column
    	TableColumn<Course, String> profCol = new TableColumn<>("Professor");
    	profCol.setCellValueFactory(new PropertyValueFactory<>("courseProfessor"));
    	profCol.setMinWidth(150);
    	
    	table.getColumns().add(idCol);
    	table.getColumns().add(nameCol);
    	table.getColumns().add(profCol);
    	
    	//bind it to the list
    	table.setItems(courseList);
    	
    	//click listener
    	table.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
    		if (newVal != null) {
    			courseId.setText(String.valueOf(newVal.getCourseId()));
    			courseName.setText(newVal.getCourseName());
    			courseProfessor.setText(newVal.getCourseProfessor());
    			
    			updateCourseBtn.setDisable(false);
    			addCourseBtn.setDisable(true);
    		}
    	});
    	
    	return table;
    }
    
    //tab2
    private VBox createEnrollmentLayout() {
    	VBox layout = new VBox(15);  //space 15px
    	layout.setAlignment(Pos.CENTER);
    	layout.setSpacing(20);
    	layout.setPadding(new Insets(40));
    	//drop down
    	Label studentLabel = new Label("Select Student:");
    	//feed it the same list TableView uses
    	ComboBox<Student> studentDropdown = new ComboBox<>(studentList);
    	studentDropdown.setPromptText("Choose a student...");
    	studentDropdown.setPrefWidth(250);
    	
    	//course check boxes
    	Label courseLabel = new Label("Select Courses to Enroll:");
    	VBox checkboxContainer = new VBox(10);
    	checkboxContainer.setAlignment(Pos.CENTER);
    	checkboxContainer.setSpacing(20);
    	checkboxContainer.setPadding(new Insets(40));
    	
    	courseList.addListener((javafx.collections.ListChangeListener<Course>) change -> {
    		//wipe the container
    		checkboxContainer.getChildren().clear();
    		//loop through master list and rebuild check boxes
    		for (Course course : courseList) {
    			String displayName = course.getCourseId() + " - " + course.getCourseName();
    			CheckBox cb = new CheckBox(displayName);
    			//hide course object in check box
    			cb.setUserData(course);
    			//add to screen
    			checkboxContainer.getChildren().add(cb);
    		}
    	});
    	
    	
    	//action button
    	Button enrollBtn = new Button("Enroll in Selected Courses");
    	enrollBtn.getStyleClass().add("primary-btn");
    	
    	enrollBtn.setOnAction(event -> {
    		Student selectedStudent = studentDropdown.getValue();
    		//safety check
    		if (selectedStudent == null) {
    			Alert error = new Alert(Alert.AlertType.WARNING);
    			error.setHeaderText("No Student Selected");
    			error.setContentText("Please select a student from the dropdown before enrolling.");
    			error.showAndWait();
    			return;
    		}
    		int coursesAdded = 0;
    		//loop through all items in check box container
    		for (Node node : checkboxContainer.getChildren()) {
    			CheckBox cb = (CheckBox) node;
    			
    			if (cb.isSelected()) {
    				//grab the hidden course in cb
    				Course selectedCourse = (Course) cb.getUserData();
    				//add the course to the student
    				selectedStudent.addCourseGrade(selectedCourse.getCourseName(), 0.0);
    				//add student to course roster
    				selectedCourse.enrollStudent(selectedStudent);
    				
    				coursesAdded++;
    				// un-check for next user
    				cb.setSelected(false);
    			}
    		}
    		if (coursesAdded > 0) {
    			//redraw the row
    			studentList.set(studentList.indexOf(selectedStudent), selectedStudent);
    			Alert success = new Alert(Alert.AlertType.INFORMATION);
    			success.setHeaderText("Enrollment Successful");
    			success.setContentText(selectedStudent.getStudentName() + " has been enrolled in " + coursesAdded + " course(s).");
    			success.showAndWait();
    			studentDropdown.getSelectionModel().clearSelection();
    		} else {
    				//clicking enroll without checking boxes
    				Alert warning = new Alert(Alert.AlertType.WARNING);
    				warning.setHeaderText("No Courses Selected");
    				warning.setContentText("Please select at least one course.");
    				warning.showAndWait();
    			}
    	});
    	
    	//pack it into layout
    	layout.getChildren().addAll(studentLabel, studentDropdown, courseLabel, checkboxContainer, enrollBtn);
    	
    	return layout;
    }
    
    private VBox createGradesLayout() {
    	VBox layout = new VBox(15);
    	layout.setAlignment(Pos.CENTER);
    	layout.setSpacing(20);
    	layout.setPadding(new Insets(40));
    	//student drop down
    	Label studentLabel = new Label("Select Student:");
    	gradesStudentDropdown = new ComboBox<>(studentList);
    	gradesStudentDropdown.setPromptText("Choose a student...");
    	
    	//course drop down
    	Label courseLabel = new Label("Select Course:");
    	gradesCourseDropdown = new ComboBox<>();
    	gradesCourseDropdown.setPromptText("Waiting for student...");
    	gradesCourseDropdown.setPrefWidth(250);
    	
    	//listener watches student drop down, when a student is picked,
    	// it grabs their specific courses and adds them into course drop down
    	gradesStudentDropdown.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
    		if (newVal != null) {
    			//clear old courses from previous selected student
    			gradesCourseDropdown.getItems().clear();
    			//add new students courses
    			gradesCourseDropdown.getItems().addAll(newVal.getCourseList());
    			
    			gradesCourseDropdown.setPromptText("Choose a course...");
    			
    			gpaLabel.setText("Current GPA: " + newVal.getFormattedGPA());
    		}
    	});
    	//grade input
    	Label gradeLabel = new Label("Enter Grade (0-100):");
    	gradeInput = new TextField();
    	gradeInput.setPromptText("e.g. 95.5");
    	gradeInput.setMaxWidth(250);
    	
    	assignGradeBtn = new Button("Assign Grade");
    	assignGradeBtn.getStyleClass().add("primary-btn");
    	
    	//listener to check if user picked a student and course, grab the grade from the text field and save it to the hash map, then trigger UI refresh
    	assignGradeBtn.setOnAction(event -> {
    		Student selectedStudent = gradesStudentDropdown.getValue();
    		String selectedCourse = gradesCourseDropdown.getValue();
    		//error handle
    		if (selectedStudent == null || selectedCourse == null) {
    			Alert warning = new Alert(Alert.AlertType.WARNING);
    			warning.setHeaderText("Missing Selection");
    			warning.setContentText("Please select both a student and a course.");
    			warning.showAndWait();
    			return;
    		}
    		
    		try {
    			//grab grade and parse to decimal
    			double grade = Double.parseDouble(gradeInput.getText());
    			//prevent impossible grades
    			if (grade < 0 || grade > 100) {
    				throw new NumberFormatException();//goes to catch
    				}
    			//update student hash map
    			selectedStudent.addCourseGrade(selectedCourse, grade);
    			//update GPA label
    			gpaLabel.setText("Current GPA: " + selectedStudent.getFormattedGPA());
    			//success pop up and reset
    			Alert success = new Alert(Alert.AlertType.INFORMATION);
    			success.setHeaderText("Grade Saved");
    			success.setContentText("Successfully assigned a " + grade + " to " + selectedStudent.getStudentName() + 
    					" for " + selectedCourse);
    			success.showAndWait();
    			
    			gradeInput.clear();
    			gradesCourseDropdown.getSelectionModel().clearSelection();
    		} catch (NumberFormatException e) {
    			Alert error = new Alert(Alert.AlertType.ERROR);
    			error.setHeaderText("Invalid Grade");
    			error.setContentText("Please enter a valid number between 0 and 100.");
    			error.showAndWait();
    		}
    	});
    	gpaLabel = new Label("Current GPA: N/A");
    	gpaLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #00F0FF;");
    	
    	layout.getChildren().addAll(studentLabel, gradesStudentDropdown, courseLabel,
    			gradesCourseDropdown, gradeLabel, gradeInput, assignGradeBtn, gpaLabel);
    	
    	return layout;
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}