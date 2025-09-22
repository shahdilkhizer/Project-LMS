 package lms.models.student;

import lms.models.course.Course;
import lms.models.course.CourseList;
import lms.models.student.Student;
import java.lang.Cloneable;
import java.lang.CloneNotSupportedException;
import java.lang.IndexOutOfBoundsException;
import java.lang.NullPointerException;
import java.lang.NullPointerException;
import java.util.ArrayList;
import java.util.Arrays;

public class StudentList implements Cloneable {
	private ArrayList<Student> students;


	public StudentList() {
		students = new ArrayList<>();
	}

	public StudentList(int initialCapacity) {
		students = new ArrayList<>(initialCapacity);
	}

	public StudentList(Student... students)  {

		this.students = new ArrayList<>(Arrays.asList(students));

	}

	public StudentList(StudentList other) throws CloneNotSupportedException {

		int len = other.students.size();

		ArrayList<Student> resultstudents = new ArrayList<>(len);

		for(int i = 0; i < len; i++)
			resultstudents.add((Student) other.students.get(i).clone());

		this.students = resultstudents;

	}

	public void addItem(Student student)  {

		this.students.add(student);

	}

	public void removeItem(Student student) {

		this.students.remove(student);

	}


	public void setItem(int index, Student student) {

		this.students.set(index, student);
	}

	public Student getItem(int index) {

		return this.students.get(index);
	}

	public int size() {
		return this.students.size();
	}

	@Override
	public String toString() {

// 		return this.students.toString();
		String format = "";
		for(Student s : this.students){
		    format += "Student Name: "+ s.getName();
		    format += ", Seat Number: "+ s.getSeatNo() + "\n";
		    format += "Courses: ";
		    format += s.getCourseList().toString();
		}
		
		return format;

	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		StudentList resultStudentList = (StudentList) super.clone();

		resultStudentList.students = (ArrayList<Student>) this.students.clone();

		for(int i = 0; i < this.students.size(); i++) {

			Student c = (Student) this.students.get(i).clone();
			resultStudentList.students.set(i, c);

		}

		return resultStudentList;
	}

	public void sortByName() {
		ArrayList<Student> tempStudents = this.students;

		int len = this.students.size();
        Student temp;
		for(int i = 0; i < len; i++){
			for(int j = 0; j < len - 1; j++){
		        String name1 = this.students.get(j).getName();
		        String name2 = this.students.get(j + 1).getName();
		        
		        if(name1.compareTo(name2) > 0){
		            temp = this.students.get(j);
		            this.students.set(j, this.students.get(j + 1));
		            this.students.set(j + 1, temp);
		        }

			}
		}
		
		this.students = tempStudents;
	}
	
	public void sortBySeatNo() {
		ArrayList<Student> tempStudents = this.students;

		int len = this.students.size();
        Student temp;
		for(int i = 0; i < len; i++){
			for(int j = 0; j < len - 1; j++){
		        String seatNo1 = this.students.get(j).getSeatNo();
		        String seatNo2 = this.students.get(j + 1).getSeatNo();
		        
		        if(seatNo1.compareTo(seatNo2) > 0){
		            temp = this.students.get(j);
		            this.students.set(j, this.students.get(j + 1));
		            this.students.set(j + 1, temp);
		        }

			}
		}
		
		this.students = tempStudents;
	}
}
















