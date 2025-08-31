package Array;

public class MostNoOfOnesRow {
    public static void main(String[] args) {
        int[][] a={
            {1,0,0,1,1,1},
            {0,0,0,1,1,1},
            {1,1,1,1,1,1},
            {1,1,1,1,1,1}};
           int maxcnt=0;
           int ans=1;
            for(int i=0;i<a.length;i++){
                int cnt=0;
                for(int j=0;j<a[0].length;j++){
                    if(a[i][j]==1){
                        cnt++;
                    }
                }
                if(maxcnt<cnt){
                    maxcnt=cnt;
                    ans=i+1;
                }
            }
            System.out.println(ans);
    }
}
