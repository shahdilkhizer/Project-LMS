package lms.models.student;

import lms.models.course.Course;
import lms.models.course.CourseList;
import lms.models.student.Student;
import java.lang.IndexOutOfBoundsException;
import java.lang.NullPointerException;
import java.lang.Cloneable;
import java.lang.CloneNotSupportedException;
import java.lang.NullPointerException;

public class StudentList implements Cloneable{
    private Student[] students;
    private int size;
    
    public StudentList(){
        students = new Student[1];
    }
    
    public StudentList(int initialCapacity){
        students = new Student[initialCapacity];
    }
    
    public StudentList(Student... students) throws CloneNotSupportedException{
        this.size = students.length;
        Student[] resultStudents = new Student[this.size];
        for(int i = 0; i < this.size; i++)
            // resultStudents[i] = (Student) students[i].clone();
            resultStudents[i] = (Student) students[i];
        
        
        
        this.students = resultStudents;
    }
    
    public StudentList(StudentList other) throws CloneNotSupportedException{
        this.size = other.size;
        Student[] resultStudents = new Student[other.size];
        for(int i = 0; i < other.size; i++)
            resultStudents[i] = (Student) other.students[i].clone();
        
        
        this.students = resultStudents;
    }
    
    public void addItem(Student student){
        if(this.size == this.students.length)
            this.grow();
            
        students[size++] = student;
    }
    
    private void grow(){
        Student[] resultStudent = new Student[this.students.length + 1];
        
        for(int i = 0; i < this.students.length; i++)
            resultStudent[i] = this.students[i];
        
        this.students = resultStudent;
    }
    
    public void removeItem(Student student)
    { 
        boolean found = false;
        size--;
        int i = 0;
        for(; i < students.length; i++)
        {
            if(this.students[i] == student)
            {
                found = true; 
                break;
            }
                
        }
        if(found)
            this.shrink(i);
        else
        System.out.println("Student Not Found");
    }
    
    private void shrink(int index)
    {
        Student[] resultStudent = new Student[this.students.length - 1];
        
        for(int i = 0; i < resultStudent.length; i++)
        {
            if(i < index)
                resultStudent[i] = this.students[i];
            else
                resultStudent[i] = this.students[i + 1];
        }    
        
        this.students = resultStudent;
        
    }
    
    public void setItem(int index, Student student){
        if(index >= this.size || index < 0)
            throw new IllegalArgumentException("Index must be within length of student array");

        this.students[index] = student; 
    }
    
    public Student getItem(int index){
        if(index >= this.size || index < 0)
            throw new IllegalArgumentException("Index must be within length of student array");

        return this.students[index];
    }
    
    public int size(){
        return this.size;
    }
    
    @Override
    public String toString(){
        String format = "";
        // try{ // if (s != null) 
            for(Student s : this.students)
                {
                    if(s != null)
                    format += s.toString() + '\n';
                }
        // }catch(NullPointerException e){
        //     // format += "Null"
        // }
        return format;
    }
    
    @Override
    public Object clone() throws CloneNotSupportedException
    {
        StudentList tempStudentList = (StudentList) super.clone();
        tempStudentList.students = this.students.clone();
        for(int i = 0; i < this.size(); i++)
        {
           try 
            { 
            tempStudentList.setItem(i, (Student) this.students[i].clone());
            } 
            catch(NullPointerException e) {
                
            }
        }
        
        
        return tempStudentList;
    }
    
    public void sortByName(){
        Student[] students =  this.students;
        Student tempStudent; 
        for(int i = 0; i < students.length; i++)
        {
            for(int j = 0; j < students.length - 1; j++)
            {
                String name1 = students[j].getName();
                String name2 = students[j + 1].getName();
                if(name1.compareTo(name2) > 0)
                {
                    tempStudent = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = tempStudent;
                }
            }    
        }
        
    }
    public void sortBySeatNumber(){
        Student[] students = this.students;
        Student tempStudent; 
        for(int i = 0; i < students.length; i++)
        {
            for(int j = 0; j < students.length - 1; j++)
            {
                String name1 = students[j].getSeatNo();
                String name2 = students[j + 1].getSeatNo();
                if(name1.compareTo(name2) > 0)
                {
                    tempStudent = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = tempStudent;
                }
            }    
        }
        
    }
    
}
















