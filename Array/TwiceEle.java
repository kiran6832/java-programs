package Array;
import java.util.Set;
import java.util.HashSet;
public class TwiceEle {
    Set<Integer> hs=new HashSet<Integer>();
    boolean Twice(int[] a){
         for(int i=0;i<a.length;i++){
            if(hs.contains(a[i])){
               return true;
            }
            else{
                hs.add(a[i]);
            }
        }
        return false;
    }
    public static void main(String[] args) {
        TwiceEle m=new TwiceEle();
        int[] a={1,2,3,1};
        System.out.println(m.Twice(a));
    }
}
