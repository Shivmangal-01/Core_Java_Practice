package Array;

public class SortArrayAscending {
    public static void main(String[] args) {
        int []arr={34,19,89,40,33};
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]<arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        for(int val:arr){
            System.out.println(val);
        }
    }
}
