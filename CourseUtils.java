//Authors:Dolapo Ekundayo 25259003, Assia de Sousa 20361001

import java.util.ArrayList;
public class CourseUtils {
    public static void printCourseSummary(ArrayList<Course> courses)
    {
        //using casting 
        for(Course c : courses)
        {
            System.out.println("         ");
            System.out.println(c.getTitle()+"| Type: " + c.getType() + "| Fee: $" + c.getFee()); // Prints title, type, and fee of course

           
            if (c instanceof ProgramingCourse)
            {
                ProgramingCourse p =(ProgramingCourse) c; //downcasting
                System.out.println("Discounted price: $" + p.applyDiscount(p.getFee()));
            }

            if (c instanceof MarketingCourse)
            {
                MarketingCourse m =(MarketingCourse) c; //downcasting
                System.out.println("Discounted price: $" + m.applyDiscount(m.getFee()));
            }

            if (c instanceof DesignCourse)
            {
                DesignCourse d =(DesignCourse) c; //downcasting
                System.out.println("Discounted price: $" + d.applyDiscount(d.getFee()));
                
            }
        }
    }

    public static void filterByType(ArrayList<Course> courses, CourseType type){ // Prints the title of every filtered course
        System.out.println("\ncourses of type: " + type + ":");
        for(Course c: courses)
        {
            if(c.getType() == type)
            {
                System.out.println("-" + c.getTitle());
            }
        }
    }

    public static double calculateTotalRevenue(ArrayList<Course> courses){
        double total = 0;
        for(Course c : courses){
                total += c.calculatefinalPrice();
            }
        return total;
    }
}
