public class LargestEleArray {
    public static void main(String[] args) {
        int[] array={2,6,9,1,67,45,23};
        int largest=array[0];
        for(int num:array){
            if(num>largest){
                largest=num;
            }
        }
        System.out.println("largest element in given Array:"+largest);
    }
    
}
