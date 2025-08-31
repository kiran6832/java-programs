
    public class PalindromeOfNum{
        public boolean isPalindrome(int x) {
            boolean res=true;
            if(x<0){
                res=false;
            }
            else{
                int reverse=0;
                int num=x;
                while(x>0){
                    reverse=(reverse*10)+(x%10);
                    x=x/10;
                }
                if(reverse!=num){
                    res=false;
                }
            }
            return res;
        }
        public static void main(String[] args){
            PalindromeOfNum s=new PalindromeOfNum();
            int x=121;
            System.out.println(s.isPalindrome(x));
        }
    }
