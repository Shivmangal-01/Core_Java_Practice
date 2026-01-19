package ArrayTask;

public class DifferenceBetweenMaxAndMinValue {
    public static void main(String[] args) {
        int []arr={19,68,30,10,60,15};
        int max=arr[0];
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                max=arr[i];
            }
            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println("Difference between max and min value : "+(max-min));
    }
}
