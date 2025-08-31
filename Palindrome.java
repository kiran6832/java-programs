public class Palindrome {
    public static void main(String[] args) {
        String str1="madam";
        StringBuilder str2= new StringBuilder(str1).reverse();
        if(str1.equals(str2.toString())){
            System.out.println("given string is palindrome");
        }
        else{
            System.out.println("given string is not  palindrome");
        }
    }
}
