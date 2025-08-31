 /* factorial of a given number byusing function*/
import java.util.Scanner;
public class Fact2{
public int factorial(int n){
int fact;
if(n==0 || n==1){
System.out.println("factorial of a given number is 1");
}
else{
fact=factorial(n-1)*n;
return fact;
}
return 0;
}
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter a positive number: ");
int n=sc.nextInt();
Fact2 f=new Fact2();
System.out.println("Factorial of a given number "+n+" is: "+f.factorial(n));
sc.close();
}
}