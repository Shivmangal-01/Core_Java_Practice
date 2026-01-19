package Array;

public class PrintingAndSumOfEvenNumbers {
    public static void main(String[] args) {
        int []arr={12,35,78,3,56,7,90,86,87};
        int evenSum=0;
        for(int i=0;i<arr.length;i++){
            if((arr[i]%2)==0){
                System.out.println("Even number at index "+i+" is "+arr[i]);
                evenSum+=arr[i];
            }
        }
        System.out.println("Sum Of all even numbers is : "+evenSum);

    }
}
