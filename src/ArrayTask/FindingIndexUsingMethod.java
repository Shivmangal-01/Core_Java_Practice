package ArrayTask;

public class FindingIndexUsingMethod {
    int findingIndex(int []arr,int element){
        for(int i=0;i<arr.length;i++){
            if(element==arr[i]){
                return i;
            }
        }
        return -1; //return -1 if element is not found
    }
    public static void main(String[] args) {
        FindingIndexUsingMethod obj=new FindingIndexUsingMethod();
        int []arr={10,20,30,40,50};
        int result =obj.findingIndex(arr,100);
        System.out.println("Index is : "+result);

    }
}
