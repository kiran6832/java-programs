import java.util.Arrays;
public class ArrayMerge {
    public static void main(String[] args) {
        int[] array1={1,2,3,4,5};
        int[] array2={6,7,8,9};
        int[] mergeArray=new int[array1.length + array2.length];
        System.arraycopy(array1, 0, mergeArray, 0, array1.length);
        System.arraycopy(array2, 0, mergeArray, array1.length, array2.length);
        System.out.println(Arrays.toString(mergeArray));
    }
}
