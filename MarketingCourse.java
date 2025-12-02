//Authors:Dolapo Ekundayo 25259003, Assia de Sousa 20361001

public class MarketingCourse extends Course implements Discountable {
    private int adCredits;
    private boolean alumni;

    //constructor
   public MarketingCourse(String title,int duration,double fee,int adCredits) 
   {
    super(title,duration,fee,CourseType.MARKETING);
    this.adCredits = adCredits;
   }

   //two override methods
   @Override
   public double calculatefinalPrice()
    {
         return getFee() + (adCredits * 2);
    }
   
   @Override
   public double applyDiscount(double fee)
    {
        return fee * 0.95;//5%
    }
   
}