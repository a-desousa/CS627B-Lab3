//Authors:Dolapo Ekundayo 25259003, Assia de Sousa 20361001

public interface Discountable 
{
    double applyDiscount(double fee); //abstract method which must be overrode

    
    default void printDiscountPolicy() // subclasses can optionally override this
    {
        System.out.println("A standard 10% discount is applied for special offers.");
    }
    
}

