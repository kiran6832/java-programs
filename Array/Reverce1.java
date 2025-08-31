package Array;
import java.util.Arrays;
public class Reverce1 {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5};
        int[] rea=new int[a.length];
        int index=0;
        for(int i=a.length-1;i>=0;i--,index++){
            rea[index]=a[i];
        }
        System.out.println(Arrays.toString(rea));
    }
}
