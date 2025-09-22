package lms.models.student;

import lms.models.course.Course;
import lms.models.course.CourseList;
import java.lang.Cloneable;
import java.lang.CloneNotSupportedException;

public class Student implements Cloneable{
    private String name, seatNo;
    private CourseList courseList;
    
    public Student(){
        this.name = "Anonymous Student";
        this.seatNo = "B2411000XXXX";
        this.courseList = null;
    }
    
    public Student(String name, String seatNo, CourseList courseList){
        this.name = name;
        this.seatNo = seatNo;
        this.courseList = courseList;
    }
    
    public Student(Student other) throws CloneNotSupportedException{
        this(other.name, other.seatNo, (CourseList) other.courseList.clone());
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public void setSeatNo(String seatNo){
        this.seatNo = seatNo;
    }
    
    public void setCourseList(CourseList courseList){
        this.courseList = courseList;
    }
    
    public String getName(){
        return this.name;
    }
    
    public String getSeatNo(){
        return this.seatNo;
    }
    
    public CourseList getCourseList(){
        return this.courseList;
    }
    
    @Override
    public String toString(){
        String format =  "Student Name: " + this.name + " SeatNo: " + this.seatNo + "\n Courses: \n";
        for(int i = 0 ; i < this.courseList.size(); i++)
        {
            if (this.courseList.getItem(i) != null) 
            format += "* "+ this.courseList.getItem(i) + '\n'; 
        }
        return format;
    }
    
    @Override
    public Object clone() throws CloneNotSupportedException{ 
        Student tempStudent = (Student) super.clone();
        tempStudent.setCourseList((CourseList) this.courseList.clone());
        
        return tempStudent;
    }
}











