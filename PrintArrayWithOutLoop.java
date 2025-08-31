public class PrintArrayWithOutLoop {
    void PrintArray(int i,int[] a){
        if(i==a.length){
            return;
        }
        else{
            System.out.println(a[i]);
            PrintArray(i+1, a);
        } 
    }
    public static void main(String[] args) {
        PrintArrayWithOutLoop p =new PrintArrayWithOutLoop();
        int[] array={2,3,4,5,6,7};
        p.PrintArray(0, array);

    }
    
}
