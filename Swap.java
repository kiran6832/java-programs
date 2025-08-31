/*swaping with out using third variable*/
public class Swap{
public static void main(String[] args){
int a=9;
int b=25;
System.out.println("Before swap a="+a+"\tb="+b);
a=a+b;
b=a-b;
a=a-b;
System.out.println("After swap a="+a+"\tb="+b);

}
}