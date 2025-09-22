package lms.models.course;

import lms.models.course.Course;
import java.lang.Cloneable;
import java.lang.CloneNotSupportedException;
import java.lang.IndexOutOfBoundsException;
import java.lang.NullPointerException;
import java.lang.NullPointerException;
import java.util.ArrayList;
import java.util.Arrays;

public class CourseList implements Cloneable {
	private ArrayList<Course> courses;


	public CourseList() {
		courses = new ArrayList<>();
	}

	public CourseList(int initialCapacity) {
		courses = new ArrayList<>(initialCapacity);
	}

	public CourseList(Course... courses)  {

		this.courses = new ArrayList<>(Arrays.asList(courses));

	}

	public CourseList(CourseList other) throws CloneNotSupportedException {

		int len = other.courses.size();

		ArrayList<Course> resultCourses = new ArrayList<>(len);

		for(int i = 0; i < len; i++)
			resultCourses.add((Course) other.courses.get(i).clone());

		this.courses = resultCourses;

	}

	public void addItem(Course course)  {

		this.courses.add(course);

	}

	public void removeItem(Course course) {

		this.courses.remove(course);

	}


	public void setItem(int index, Course course) {

		this.courses.set(index, course);
	}

	public Course getItem(int index) {

		return this.courses.get(index);
	}

	public int size() {
		return this.courses.size();
	}

	@Override
	public String toString() {

	String format = "";
		for(Course c : this.courses){
		    format += "* Course Name: "+ c.getName();
		    format += ", Course Code: "+ c.getCode() + "\n";
		}
		
		return format;

	}

	@Override
	public Object clone() throws CloneNotSupportedException {
		CourseList resultCourseList = (CourseList) super.clone();

		resultCourseList.courses = (ArrayList<Course>) this.courses.clone();

		for(int i = 0; i < this.courses.size(); i++) {

			Course c = (Course) this.courses.get(i).clone();
			resultCourseList.courses.set(i, c);

		}

		return resultCourseList;
	}

}
















