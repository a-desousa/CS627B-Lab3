//Authors:Dolapo Ekundayo 25259003, Assia de Sousa 20361001

public interface GlobalRules 
{
    //if students havve a completion rate of 60 or above, they are eligible for certification
    static boolean eligibleforCertificate(double completionRate)
    {
        if (completionRate >=60)
            {
                return true;
            }

        else 
        {
            return false;
        }
    }
}
