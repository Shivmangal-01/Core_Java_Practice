package Array;

public class PrintingAndSumOFOddNumbers {
    public static void main(String[] args) {
        int []arr={12,35,78,3,56,7,90,86,87};
        int oddSum=0;
        for(int i=0;i<arr.length;i++){
            if((arr[i]%2)!=0){
                System.out.println("Odd number at index "+ i +" is "+arr[i]);
                oddSum+=arr[i];
            }
        }
        System.out.println("Odd numbers sum is : "+ oddSum);
    }
}
