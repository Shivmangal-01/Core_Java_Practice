package ArrayTask;

public class ArrangePositiveNegativeOneByOne {
    public static void main(String[] args) {
        int[] arr={1,-2,-5,4,6,-7};
        int []arr2=new int[arr.length];
        int index=0;
        for(int i=0;i< arr.length;i++){
            if(arr[i]>0){
                arr2[index]=arr[i];
                index++;
            }
            else{
                arr[index--]=arr[i];
                index+=2;
            }
        }
        for(int x:arr){
            System.out.print(x+" ");
        }

    }
}
