class Static_Demo
{
    private int section;   //non static /instance variable
    private static int SrNo;

    static{
        System.out.println("-----------Static Block!------");
        SrNo=1000;
        //section=2000; //non static cannot be accessed in static 
    }

    Static_Demo()
    {
        System.out.println("--------------Default Constructor!----------");
        SrNo++;
        section++;
    }
    public String toString()    //toString() to gt values inside the object
    {
        return "Static_Demo[SrNo ="+SrNo+" , Section ="+section+"]";
    }
    static void display()
    {
        System.out.println("SrNo ="+SrNo);
    }
}

public class Demo_Static
{
    public static void main(String args[])
    {
        Static_Demo.display();   /*-----------Static Block!------
                                   SrNo =1000   */
        System.out.println();

        Static_Demo s1=new Static_Demo();  
        System.out.println(s1);
        s1.display();                         /* -----------Static Block!------
                                                SrNo =1000

                                                --------------Default Constructor!----------
                                                Static_Demo[SrNo =1001 , Section =1]
                                                SrNo =1001        */          /* static block is initialized only once and its value keeps updating but non static variables are always initialized when object of a class is created*/
        

        Static_Demo s2=new Static_Demo();
        System.out.println(s2);
        s2.display();                      /*  -----------Static Block!------
                                               SrNo =1000

                                              --------------Default Constructor!----------
                                              Static_Demo[SrNo =1001 , Section =1]
                                               SrNo =1001
                                               --------------Default Constructor!----------
                                              Static_Demo[SrNo =1002 , Section =1]
                                              SrNo =1002       */
   }
}