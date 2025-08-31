//finding the last word length
public class Problem1 {
    public static void main(String[] args){
        String s="A man, a plan, a canal: Panama";
        //String s1=s.replaceAll(",","").replaceAll(" ","");
        String s2=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        System.out.println(s2);
         StringBuilder s3=new StringBuilder(s2).reverse();
        if(s2.equals(s3.toString())){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
    
    
}
