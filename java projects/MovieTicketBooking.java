import java.util.*;
public class MovieTicketBooking
{
  public static void main(String args[])
  {
    Demo d=new Demo();
    d.getname();
   }
  public static class Demo
  {
    static Scanner sc=new Scanner(System.in);
    static String [] movielist={"1.skanda","2.japan","3.jawan","4.tiger nageswarrao"};
    public static void getname()
    {
      String name;
      System.out.println("enter your name:");
      name =sc.nextLine();
      System.out.println("welcome\t"+name);
      getmovie();
     }
    public static void getmovie()
    {
      System.out.println("present movie's:");
      for(int i=0;i<movielist.length;i++)
      {
       System.out.println(movielist[i]);
      }
      System.out.println("choose the movie you want to watch:"); 
      int choice=sc.nextInt();
      System.out.println("please select to watch:");
      System.out.println(movielist[choice-1]);
      getseat();
    }
     public static void getseat()
    { 
      int n;
      System.out.println("how many seats you want have please select:");
      n=sc.nextInt();
      int [] arr=new int[n];
      System.out.println("seats available are:");
      for(int i=1;i<100;i++)
      {
       System.out.print(i+"  ");
      }
      System.out.println("which  seat you want to  have choice it:");
      for(int i=0;i<n;i++)
      {
       arr[i]=sc.nextInt();
      }
      int amount=n*150;
      System.out.println("Total amount to pay:"+amount);
      System.out.println("please select your bank to pay");
      int bank=0;
      while(bank==0)
      {
        System.out.println("1.Axis Bank");
        System.out.println("2.ICIC Bank");
        System.out.println("3.Indian Bank");
        System.out.println("4.state Bank");
        int bak=sc.nextInt();
        switch(bak)
        {
          case 1:
             System.out.println("welcome to Axis Bank");
             break;
          case 2:
             System.out.println("welcome to ICIC Bank");
             break;
          case 3:
             System.out.println("welcome to Indian Bank");
             break;
          case 4:
             System.out.println("welcome to state Bank");
             break;
      }
      break;
      }
       System.out.println("enter the amount:");
       int amountpay=sc.nextInt();
       if(amountpay==amount)
       {
         System.out.println("Your payment is successful");
         System.out.println("Your seat has successfully booked");
         System.out.println("Thank you");
       }
       else
       {
         System.out.println("Your payment is failure please try again ");
       }
   }
  }
}
            
      
      
     

     
    
