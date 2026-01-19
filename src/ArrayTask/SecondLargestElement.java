package ArrayTask;

public class SecondLargestElement {
    public static void main(String[] args) {
        int []arr={10,46,86,28,94,69};
        int max=arr[0];
        int secondMax=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        //System.out.println("Max element : "+max);
        for(int i=0;i<arr.length;i++){
            if(arr[i]>secondMax && arr[i]!=max){
                secondMax=arr[i];
            }
        }
        System.out.println("Second max element : "+secondMax);

    }
}
