package ArrayTask;

public class CountOFEvenAndOddNumbers {
    public static void main(String[] args) {
        int []arr={10,27,48,39,40,10,36,23,25,88};
        int evenCount=0;
        int oddCount=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                evenCount+=1;
            }else {
                oddCount+=1;
            }
        }
        System.out.println("Even numbers count : "+evenCount);
        System.out.println("Odd numbers count : "+oddCount);
    }
}
