//Authors:Dolapo Ekundayo 25259003, Assia de Sousa 20361001

public class ProgramingCourse extends Course implements Discountable {

   private String tool;
   private boolean projectsupport;

   //constructor
   public ProgramingCourse(String title, int duration, double fee, String tool, Boolean projectsupport) 
      {
         super(title, duration, fee, CourseType.PROGRAMMING);
         this.tool = tool;
         this.projectsupport = projectsupport;
      }

   //two override methods
   @Override
   public double calculatefinalPrice()
      {
         double price = getFee();
         if(projectsupport==true) 
         {
            price += 50.0;
         }
         return price;
      }

   @Override
   public double applyDiscount(double fee)
      {
         return fee * 0.9;
      }
}