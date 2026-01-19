package ArrayTask;

public class FindingIndexOfSpecificElement {
    public static void main(String[] args) {
        int []arr={10,20,30,40,50};
        int element=10;
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(element==arr[i]){
                index=i;
            }
        }
        System.out.println("Index of "+element +" is "+index);
    }
}
