package Array;

public class ArraySwapping {
    public static void main(String[] args) {
        int []arr={100,200};
        int temp=arr[0]; //temp=100
        arr[0]=arr[1];   //arr[0]=200
        arr[1]=temp;     //arr[1]=100
        for(int i=0;i<arr.length;i++){
            System.out.println("array element at index "+i+" is "+arr[i]);
        }
    }
}
