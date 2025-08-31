package Array;

public class MaxSuArraySum {
    public static void main(String[] args) {
        int[] a={2,-3,4,-5};
        int maxSum=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
                int curSum=0;
                for(int k=i;k<=j;k++){
                    curSum+=a[k];
                }
                if(curSum>maxSum){
                    maxSum=curSum;
                }
            }
        }
        System.out.println(maxSum);
    }
}
