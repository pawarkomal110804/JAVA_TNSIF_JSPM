class FinalMethodClass
{
    public FinalMethodClass()
    {
        System.out.println("Default Constructor!");
    }
    final int a=50;

    final void display()
    {
        System.out.println("A:"+a);
    }
}

class FinalMethodChild extends FinalMethodClass
{
    public void display()                              
    {
        System.out.println("Child class method");      // a final method cannot be overriden
    }
}

public class Final_Method_Demo
{
    public static void main(String args[])
    {
        FinalMethodChild f=new FinalMethodChild();
        f.display();
    }
}