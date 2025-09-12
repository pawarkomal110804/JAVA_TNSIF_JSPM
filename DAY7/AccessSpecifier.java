class Access
{
    int varDefault=10;
    private int varPrivate=20;
    protected int varProtected=30;
    public int varPublic=40;

    void methodDeafult()
    {
        System.out.println("Default access  : "+varDefault);
        
    }
    private void methodPrivate()
    {
        System.out.println("Private access  : "+varPrivate);
        
    }
    protected void methodProtected()
    {
        System.out.println("Protected access : "+varProtected);
        
    }
    public void methodPublic()
    {
        System.out.println(" Public access  : "+ varPublic);
        
    }
}
public class AccessSpecifier
{
    public static void main(String args[])
    {
        Access A1=new Access();
        A1.methodDeafult();
      //  A1.methodPrivate();    //cannot be accesssed outside that class
        A1.methodProtected();
        A1.methodPublic();

        A1.varDefault=15;
       // A1.varPrivate=19;       //cannot be modified outside that class
        A1.varProtected=90;
        A1.varPublic=100;

         A1.methodDeafult();
        A1.methodProtected();
        A1.methodPublic();


    }
}
