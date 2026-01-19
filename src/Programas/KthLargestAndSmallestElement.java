package Programas;
import java.util.Scanner;
public class KthLargestAndSmallestElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the k : ");
        int k=sc.nextInt();
        int[]arr={7,4,2,1,6,3};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]<arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println(k+" th highest element is : "+arr[k-1]);
        System.out.println(k+" th smallest element is : "+arr[arr.length-k]);
    }
}
