public class Problem3 {

    public int func3(String s){
        int sum=0;
        for(int i=1;i<s.length();i++){
             sum+= Math.abs(s.charAt(i)-s.charAt(i-1));
        }
        return sum;
    }
    public static void main(String[] args) {
        Problem3 p=new Problem3();
        String s="hello";
        System.out.println(p.func3(s));
    }
    
}
