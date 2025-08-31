/* factorial of a number with out using function */ 
import java.util.Scanner;
public class Fact{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int fact=1;
System.out.println("Enter a positive number: ");
int n=sc.nextInt();
if(n==0 || n==1){
System.out.println("factorial of a given number is 1");
 }
else{
for(int i=1;i<n+1;i++){
fact*=i;
}
System.out.println("Factorial of a given number "+n+" is: "+fact);
}
sc.close();
}
}