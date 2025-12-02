//Authors:Dolapo Ekundayo 25259003, Assia de Sousa 20361001

import java.util.ArrayList;

public class Main {
  public static void main(String args [])
  {
    //creating courses
    ProgramingCourse p1 = new ProgramingCourse("Java Basics", 40, 200, "PC", true);
    DesignCourse d1 = new DesignCourse("Graphic Design", 80, 300, "Adobe");
    MarketingCourse m1 = new MarketingCourse("International Marketing", 120, 400, 10);

    // creating an array of courses
    ArrayList<Course> courseList = new ArrayList<>();
    courseList.add(p1);
    courseList.add(d1);
    courseList.add(m1);


    //enrollment of students
    Enrollment e1 = new Enrollment("Alice", p1, 75);
    Enrollment e2 = new Enrollment("Bob", d1, 55);
    Enrollment e3 = new Enrollment("Kate", m1, 20);
    
  

    //printing details and certificate eligibility
    e1.printEnrollmentDetails();
    System.out.println("Certificate Eligible:" + e1.hasCertification());
    System.out.println("----------------------");

    e2.printEnrollmentDetails();
    System.out.println("Certificate Eligible:" + e2.hasCertification());
    System.out.println("----------------------");

    e3.printEnrollmentDetails();
    System.out.println("Certificate Eligible:" + e3.hasCertification());


    //printing course summary through utils
    System.out.println("\n-----Course Summary-------");
    CourseUtils.printCourseSummary(courseList);

    //filtering courses through utils
    System.out.println("\n------Using enum to filter--------");
    CourseUtils.filterByType(courseList, CourseType.PROGRAMMING);

    // calculating total revenue generated from courses through utils
    System.out.println("\n-----Calculating total revenue generated from courses---------");
    System.out.println("Total Estimated Revenue: $" + CourseUtils.calculateTotalRevenue(courseList));


    // printing total courses created and total student enrollment
    System.out.println("\nTotal Courses: " + Course.totalCoursesCreated);
    System.out.println("\nTotal Enrollments: " + Enrollment.getTotalEnrollments() );
  } 
}
