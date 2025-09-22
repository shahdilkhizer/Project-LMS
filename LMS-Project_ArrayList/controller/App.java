package lms.controller;


import lms.models.course.Course;
import lms.models.course.CourseList;
import lms.models.student.Student;
import lms.models.student.StudentList;

public class App{
    public void run() throws CloneNotSupportedException{
        
        Course c1 = new Course("OOPS", "001");
        Course c2 = new Course("DS", "002");
        Course c3 = new Course("Linear Algebra", "003");
        
        CourseList cList = new CourseList();
        cList.addItem(c1);
        cList.addItem(c2);
        cList.addItem(c3);
        
        Student s1 = new Student("Shahdil", " B24110006102", cList);
        
        StudentList list = new StudentList();
        list.addItem(s1);
        
        StudentList cloneList = (StudentList) list.clone();
        
        Student s = list.getItem(0);
        s.setName("Ali");
        s.setSeatNo(" B24110006xxx");
        cloneList.getItem(0).getCourseList().getItem(0).setName("DLD");
        
        System.out.println(list);
        System.out.println(list.size());
        
        System.out.println(cloneList);
        System.out.println(cloneList.size());
        
        System.out.println("________________________");
        
        CourseList testCourseList = new CourseList( new Course("MySub A", "001"),
                                                    new Course("MySub c", "002"),
                                                    new Course("MySub B", "003"),
                                                    new Course("MySub D", "004"),
                                                    new Course("MySub E", "005")
                                                  );
                                                  
                                                  
        StudentList testStudentList = new StudentList(  new Student("Ali", "001", testCourseList),
                                                        new Student("Muhib Farooq", "002", testCourseList),
                                                        new Student("Hussnain Saboor", "003", testCourseList),
                                                        new Student("Waji Bhai", "004", testCourseList),
                                                        new Student("Ahsan", "005", testCourseList)
                                                     );
                             
        System.out.println("Course List Size: " +testCourseList.size());
        System.out.println("Student List Size: " +testStudentList.size());
        
        
        Course cTest = new Course("Test Course", "---");
        testCourseList.addItem(cTest);
                                
        Student billGates = new Student("Bill Gates", "006", testCourseList);
        testStudentList.addItem(billGates);
        
          testStudentList.sortByName();
          
        System.out.print(testStudentList);
        System.out.println("Course List Size: " +testCourseList.size());
        System.out.println("Student List Size: " +testStudentList.size());
        
        System.out.println("________________________");
        
        testCourseList.removeItem(cTest);
        testStudentList.removeItem(billGates);
        System.out.println("Course List Size: " +testCourseList.size());
        System.out.println("Student List Size: " +testStudentList.size());
        
        System.out.print(testStudentList);
                                    
        
        
        System.out.println("________________________");
        
        
        
        // 
    }
    
} 










