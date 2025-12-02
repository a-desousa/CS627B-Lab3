//Authors:Dolapo Ekundayo 25259003, Assia de Sousa 20361001

public class DesignCourse extends Course implements Discountable {
    private String tool;
    
    //constructor
    public DesignCourse(String title,int duration,double fee,String tool) 
    {
        super(title,duration,fee,CourseType.DESIGN);
        this.tool = tool;
    }

    //two override methods
    @Override
    public double calculatefinalPrice()
    {
        return getFee()+20.0;//tool fee
    }

   @Override
   public double applyDiscount(double fee)
    {
        return fee * 0.85;
    }
   
}
