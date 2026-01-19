package Programas;

public class HighestSumPair {
    public static void main(String[] args) {
        int[]arr={7,4,2,1,6,3};
        int max=0;
        int first=arr[0];
        int second=arr[0];
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                int sum=arr[i]+arr[j];
                if(sum>max){
                    max=sum;
                    first=arr[i];
                    second=arr[j];

                }
            }
        }
        System.out.println("Highest sum pair is :"+first+" , "+second);
    }
}
