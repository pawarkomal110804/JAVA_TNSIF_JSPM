import  java.util.*;
class Tax_Calcy
{
    private String name;
    private int age;
    private int income;
    private String g;
    private int tax;
    

    //getter setter methods to access,modify values of private variables
    public void setAge(int age)
    {
        this.age=age;
    }
    public int getAge()
    {
        return age;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public String getName()
    {
        return name;
    }
    public void setIncome(int income)
    {
        this.income=income;
    }
    public int getIncome()
    {
        return income;
    }
    public void setG(String g)
    {
        this.g=g;
    }
    public String getG()
    {
        return g;
    }
    public void setTax(int tax)
    {
        this.tax=tax;
    }
    public int getTax()
    {
        return tax;
    }
    
}
class Calculate
{
    public void CalculateTax(Tax_Calcy p)
    {
        if(p.getAge()<18||p.getAge()>=65||p.getG().equalsIgnoreCase("female"))
        {
              p.setTax(0);
              System.out.println("Tax not applicable!");
        }
        else
        {
            if(p.getIncome()<=160000)
            {
                p.setTax(0);
                System.out.println("Tax not applicable!");
            }
            else if(p.getIncome()>160000 && p.getIncome()<=500000)
            {
                p.setTax((p.getIncome()-160000)*10/100);     
            }
            else if(p.getIncome()>500000 && p.getIncome()<=800000)
            {
                p.setTax((p.getIncome()-500000)*20/100+34000);     
            }
            else{
                p.setTax((p.getIncome()-800000)*30/100+94000);
            }
        }
    }
}
public class Tax_Calculation_Sys
{
public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        Tax_Calcy t1=new Tax_Calcy();
        System.out.println("Enter Name:");
        String Name=sc.nextLine();
        System.out.println("Enter Age:");
        int Age=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Gender:");
        String Gender=sc.nextLine();
        System.out.println("Enter Income:");
        int Income=sc.nextInt();
        t1.setName(Name);
        t1.setAge(Age);
        t1.setG(Gender);
        t1.setIncome(Income);
        Calculate c=new Calculate();
        c.CalculateTax(t1);
        System.out.println("Tax:"+t1.getTax());
        // we can access variables outside the class using getter() or toString() method
        /* System.out.println(t1);    or
        System.out.println(t1.getAge());

        obj.toString() is the super class of all classes that has all variables data stored in it */

    }
}