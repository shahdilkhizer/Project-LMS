package lms.models.course;

import java.lang.Cloneable;
import java.lang.CloneNotSupportedException;

public class Course implements Cloneable{
    private String name, code;
    
    public Course(){
        this.name = "Anonymous Course";
        this.code = "XXXX";
    }
    
    public Course(String name, String code){
        this.name = name;
        this.code = code;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public void setcode(String code){
        this.code = code;
    }
    
    public String getName(){
        return this.name;
    }
    
    public String getcode(){
        return this.code;
    }
    
    @Override
    public String toString(){
        return "Course Name: " + this.name + " Code:" + this.code;  
    }
    
    @Override
    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }
}



