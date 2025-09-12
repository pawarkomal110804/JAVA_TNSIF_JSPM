class FinalVariables
{
    // final int x;   cannot be used as final variable must be initialized as its value cannot be modified later
    final int x=100;

    final static int y;

    final static int z=10;

    void change()
    {
        // x=200;  a final variable cannot be reassigned 
        // z=100;  cannot be modified
        // y=10;   cannot be changed
    } 
    static{
        // z=90; cannot be assigned
        y=19; //can be assigned only once as memory has been initialized for it already but not again
    }

    public String toString()
    {
        
    }
}

public class Final_Demo
{
    public static void main(String args[])
    {
         FinalVariables f= new FinalVariables();
         System.out.println(f);
    }
}