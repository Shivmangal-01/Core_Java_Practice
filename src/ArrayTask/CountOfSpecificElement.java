package ArrayTask;

public class CountOfSpecificElement {
    public static void main(String[] args) {
        int []arr={10,20,30,10,40,10,20,40,10};
        int element=20;
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(element==arr[i]){
                count++;
            }
        }
        System.out.println("Count of "+element+" is "+count);
    }
}
