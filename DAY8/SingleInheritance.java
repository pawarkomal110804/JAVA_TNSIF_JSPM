class Citizen
{
    private String name;
    private String adharno;
    private String address;
    private long phone;

    public Citizen()
    {
        System.out.println("Citizen Object Created!");
    }

    public Citizen(String name,String adharno,String address,long phone)
    {
        this.name=name;
        this.adharno=adharno;
        this.address=address;
        this.phone=phone;
    }
    public void setName(String Name)
    {
        this.name=name;
    }
    public String getName()
    {
        return this.name;
    }
    public void setAdharno(String adharno)
    {
        this.adharno=adharno;
    }
    public String getAdharno()
    {
        return this.adharno;
    }
    public void setAddress(String address)
    {
        this.address=address;
    }
    public String getAddress()
    {
        return this.address;
    }
    public void setPhone(long phone)
    {
        this.phone=phone;
    }
    public long getPhone()
    {
        return this.phone;
    }
}

//child class
class Student extends Citizen
{
    private int rollno;
    private String clgname;
    public Student()
    {
        super();
    }
    public Student(String name,String adharno,String address,long phone,int rollno,String clgname)
    {
        super(name,adharno,address,phone);
        this.rollno=rollno;
        this.clgname=clgname;
    }
    public String toString() {
		return "Student [Name=" + getName() + ", Adharno=" + getAdharno() + ", Address=" + getAddress()
				+ ", Phone=" + getPhone() + ", RollNo=" + rollno + ", Clg Name="
				+ clgname + "]";
	}	
}
public class SingleInheritance
{
    public static void main(String args[])
    {
        Citizen c=new Citizen();
        
        System.out.println();
        Student s=new Student("Komal","393247024152","Pune",12345,15,"JSPM");
        System.out.println(s);
    }
}