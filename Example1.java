public class Example1 {
   /* public void reverseString(char[] s) {
        char[] s1=new char[s.length];
        int j=0;
        for(int i=s.length-1;i>=0;i--){
            s1[j]=s[i];
            j++;
        }
        System.out.println(s1);
    }*/
    public static void main(String[] args){
       String s="1.1.1.1";
       String s1=s.replaceAll("[.]","[.]");
       System.out.println(s1);
    }
}
