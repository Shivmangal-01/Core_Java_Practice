package Array;

public class SumOfEvenOddElements {
    public static void main(String[] args) {
        int []array={3,2,5,8,9,1,4,7,6};
        int evenSum=0;
        int oddSum=0;
        for(int i=0;i< array.length;i++){
            if(i%2==0){
                evenSum+=array[i];
            }else {
                oddSum+=array[i];
            }
        }
        System.out.println("Odd index sum : "+oddSum);
        System.out.println("even index sum : "+evenSum);
    }
}
