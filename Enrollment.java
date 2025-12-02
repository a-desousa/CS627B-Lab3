//Authors:Dolapo Ekundayo 25259003, Assia de Sousa 20361001
public class Enrollment 

{
    private String studentName;
    private Course course;
    private double completionRate;
    private static int totalEnrollments = 0;
    
    //provides information about students
    public Enrollment(String studentName,Course course,double completionRate)
    {
        this.studentName = studentName;
        this.course  = course;
        this.completionRate = completionRate;
        totalEnrollments++;
    }
    
    public boolean hasCertification()
    {
        return GlobalRules.eligibleforCertificate(this.completionRate);
    }
    
    public Course getCourse()
    {
        return course;
    }
    
    public void printEnrollmentDetails()
    {
        System.out.println(this.studentName + " Enrolled in " + course.getTitle()+ "(" + course.getType() + ")" +"\nCompletion:" + this.completionRate +"%" + "\nFee paid: " + course.calculatefinalPrice());

    }
    
    public static int getTotalEnrollments()
    {
        return totalEnrollments;
    }
    
}
