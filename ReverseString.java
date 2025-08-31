public class ReverseString{
    public static void main(String[] args){
        String a="abcdefghi";
        StringBuilder strReverse=new StringBuilder(a).reverse();
        System.out.println(strReverse);
    }
}