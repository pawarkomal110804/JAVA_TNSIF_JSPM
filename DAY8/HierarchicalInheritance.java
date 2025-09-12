class Person {

	private String name;
	private String city;
	
	//default constructor
	public Person() {
		
		System.out.println("Person  class default constructor ");
		name="Amit";
		city="pune";
	}

	//
	public Person(String name, String city) {
		
		this.name = name;
		this.city = city;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", city=" + city + "]";
	}
	
}
class Student extends Person{

	private String clas;
	private float percent;
	
	//default dconstructor
	public Student() {
		System.out.println("Student class default constructor ");
		clas="FY";
		percent=75f;
		
	}

	public Student(String name, String city,String clas, float percent) {
		super( name,  city);
		this.clas = clas;
		this.percent = percent;
	}

	public String getClas() {
		return clas;
	}

	public void setClas(String clas) {
		this.clas = clas;
	}

	public float getPercent() {
		return percent;
	}

	public void setPercent(float percent) {
		this.percent = percent;
	}

	@Override
	public String toString() {
		return "Student [clas=" + clas + ", percent=" + percent + ", getName()=" + getName() + ", getCity()="
				+ getCity() + "]";
	}
	
}
class Employee extends Person{

	
	private int empid;
	private float salary;
	private String dept;
	
	
	public Employee() {
	System.out.println("Employee class default constructor ");
	empid=101;
	salary=50000f;
	dept="IT";
	}


	public Employee(String name, String city,int empid, float salary, String dept) {
		super( name,  city);
		this.empid = empid;
		this.salary = salary;
		this.dept = dept;
	}


	public int getEmpid() {
		return empid;
	}


	public void setEmpid(int empid) {
		this.empid = empid;
	}


	public float getSalary() {
		return salary;
	}


	public void setSalary(float salary) {
		this.salary = salary;
	}


	public String getDept() {
		return dept;
	}


	public void setDept(String dept) {
		this.dept = dept;
	}
}



	
public class HierarchicalInheritance
{

	public static void main(String[] args) {
		
		Person p1=new Person();
		System.out.println(p1);
		
//		Student s1=new Student("Komal", "Pune", "BE", 23.78f);
//
//		Employee e1=new Employee("Shubham", "Pune", 1001, 123456, "CS");
		
		Person p;
		p=new Person("Shubham","Pune");
		System.out.println(p);
		
		p=new Employee("Nikita", "nashik", 1002, 23456, "QA");
		System.out.println(p);
		
		p=new Student("Aditya", "Mumbai", "TY", 12345f);
		System.out.println(p);
				
		

	}

}