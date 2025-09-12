import java.util.*;
class Customer
{
    private String name;
    private int id;
    private String city;
    
    Customer()
    {
        System.out.println("Default Constructor!");
    }
     
    Customer(int id,String name,String city)
    {
        this.name=name;
        this.id=id;
        this.city=city;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public String getName()
    {
        return this.name;
    }
    public void setId(int id)
    {
        this.id=id;
    }
    public int getId()
    {
        return this.id;
    }
    public void setCity(String city)
    {
        this.city=city;
    }
    public String getCity()
    {
        return this.city;
    }
    
    public String toString()
    {
        return "Customer [ID ="+this.id+",Name ="+this.name+",City ="+this.city+"]";
    }

}
public class Constructor
{
     public static void main(String args[])
     {
        Customer c2=new Customer(15,"Kajal","Pune");
        System.out.println(c2);

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Name:");
        String name=sc.nextLine();
        System.out.println("Enter ID:");
        int id=sc.nextInt();
        System.out.println("Enter City:");
        sc.nextLine();
        String city=sc.nextLine();

        System.out.println("  ");
        
        Customer c1=new Customer();
        c1.setCity(city);
        c1.setName(name);
        c1.setId(id);

        System.out.println(c1.getId());
        System.out.println(c1.getName());
        System.out.println(c1.getCity());

     }
     

}