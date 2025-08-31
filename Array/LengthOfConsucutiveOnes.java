package Array;

public class LengthOfConsucutiveOnes {
    public static void main(String[] args) {
        int[] a={0,1,0,1,1,1,1,0};
        int cnt=0;
        int ans=0;
        for(int i=0;i<a.length;i++){
            if(a[i]==1){
                cnt++;
            }
            else{
                cnt=0;
            }
            ans=Math.max(cnt,ans);
        }
        System.out.println(ans);
    }
    
}
