package lms.models.course;

import lms.models.course.Course;
import java.lang.Cloneable;
import java.lang.CloneNotSupportedException;
import java.lang.IndexOutOfBoundsException;
import java.lang.NullPointerException;
import java.lang.NullPointerException;

public class CourseList implements Cloneable{
    private Course[] courses;
    private int size;
    
    public CourseList(){
        courses = new Course[1];
    }
    
    public CourseList(int initialCapacity){
        courses = new Course[initialCapacity];
    }
    
    public CourseList(Course... courses) throws CloneNotSupportedException{
        this.size = courses.length;
        Course[] resultCourses = new Course[this.size];
        for(int i = 0; i < this.size; i++)
            // resultCourses[i] = (Course) courses[i].clone();
            resultCourses[i] = (Course) courses[i];
        
        
        
        this.courses = resultCourses;
    }
    
    public CourseList(CourseList other) throws CloneNotSupportedException{
        this.size = other.size;
        Course[] resultCourses = new Course[other.size];
        for(int i = 0; i < other.size; i++)
            resultCourses[i] = (Course) other.courses[i].clone();
        
        
        this.courses = resultCourses;
    }
    
    public void addItem(Course course) throws CloneNotSupportedException{
        if (size == this.courses.length) {  
            this.grow();
    }
    this.courses[size++] = course; 
    }
    
    private void grow() throws CloneNotSupportedException{
        Course[] resultCourse = new Course[this.courses.length + 1];
        
    for (int i = 0; i < this.courses.length; i++) {
        if (this.courses[i] != null)
            // resultCourse[i] = (Course) this.courses[i].clone();
            resultCourse[i] = (Course) this.courses[i];
    }
    this.courses = resultCourse;
    }
    
    public void removeItem(Course course)
    { 
        boolean found = false;
        size--;
        int i = 0;
        for(; i < this.courses.length; i++)
        {
            if(this.courses[i] == course)
            {
                found = true; 
                break;
            } 
        }
        if(found)
            this.shrink(i);
        else
        System.out.println("Course Not Found");
    }
    
    private void shrink(int index)
    {
        Course[] resultCourse = new Course[this.courses.length - 1];
        
        for(int i = 0; i < resultCourse.length; i++)
        {
            if(i < index)
                resultCourse[i] = this.courses[i];
            else
                resultCourse[i] = this.courses[i + 1];
        }    
        
        this.courses = resultCourse;
        
    }
    
    public void setItem(int index, Course course){
        if(index >= this.size || index < 0)
            throw new IllegalArgumentException("Index must be within length of course array");
        this.courses[index] = course; 
    }
    
    public Course getItem(int index){
        if(index >= this.size || index < 0)
            throw new IllegalArgumentException("Index must be within length of course array");
        return this.courses[index];
    }
    
    public int size(){
        return this.size;
    }
    
    @Override
    public String toString(){
        String format = "";
         
            for(Course s : this.courses)
            {
                try{ // if (s != null)
                        format += s.toString() + '\n';
                }catch(NullPointerException e){
                    // format += "Null"
                }
            }
        return format;
    }
    
    @Override
    public Object clone() throws CloneNotSupportedException{
        CourseList resultCourseList = (CourseList) super.clone();
            resultCourseList.courses = this.courses.clone(); 
        for(int i = 0; i < this.size(); i++)
        {   
            try {
            resultCourseList.setItem(i, (Course) this.courses[i].clone());
            } catch(NullPointerException e) {
                System.out.println(e.getMessage());
            }
        }
        
        return resultCourseList;
    }
    
}
















