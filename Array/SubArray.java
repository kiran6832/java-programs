package Array;

public class SubArray {
    public static void main(String[] args) {
        int[] a={2,3,4,5};
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
                for(int k=i;k<=j;k++){
                    System.out.print(a[k]+" ");
                    
                }
                System.out.println();
            }
        }
    }
}
