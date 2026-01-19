package ArrayTask;

public class SecondMinElement {
    public static void main(String[] args) {
        int []arr={100,46,86,28,94,69};
        int min=arr[0];
        int secondMin=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        //System.out.println("Minimum element :"+min);
        for(int i=1;i<arr.length;i++){
            if(arr[i]<secondMin && arr[i]!=min){
                secondMin=arr[i];
            }
        }
        System.out.println("Second minimum element : "+secondMin);
    }
}
