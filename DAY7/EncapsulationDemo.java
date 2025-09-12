class Encapsulation
{
      private int SrNo;
      private String name;
      

      //setter //parameterized constructor---to set values 
      //getter //toString ---get values of private variables
       public void setSrNo(int Sr)
      {
        this.SrNo=Sr;
      }
       public int getSrNo()
      {
        return this.SrNo;
      }
      public void setName(String name)
      {
        this.name=name;
      }
       public String getName()
      {
        return this.name;
      }
      
}  
public class EncapsulationDemo
{
   public static void main(String args[])
   {
      Encapsulation e=new Encapsulation();
      e.setSrNo(5);
      e.setName("KAJAL");
      System.out.println("Serial Number using get method:"+e.getSrNo());
      System.out.println("Name using get method:"+e.getName());
   }
}   