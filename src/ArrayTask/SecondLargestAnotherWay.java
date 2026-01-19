package ArrayTask;

public class SecondLargestAnotherWay {
    public static void main(String[] args) {
        int []arr={10,46,86,28,94,69};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]<arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println("Second largest element : "+arr[1]);
    }
}
