package Programas;

public class SwapingEvenOddIndexValues {
    public static void main(String[] args) {
        int[]arr={7,4,2,1,6,3};
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                int temp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
            }
        }
        for(int x:arr){
            System.out.print(x+" ");
        }
    }
}
