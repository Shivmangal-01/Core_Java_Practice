package ArrayTask;

public class FindingIndexOfElement {
    public static void main(String[] args) {
        int []arr={29,0,3,89,90};
        int element=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==element){
                System.out.println("index of "+element+" is : "+i);
            }
        }
    }
}
