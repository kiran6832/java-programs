
import java.util.HashSet;
public class RemoveDuplicateinArray {
    public static void main(String[] args) {
        int[] array={6,7,2,4,9,2,7,9};
        HashSet<Integer> set=new HashSet<Integer>();
        for(int num:array){
            set.add(num);
        }
        System.out.println(set);
    }
}
