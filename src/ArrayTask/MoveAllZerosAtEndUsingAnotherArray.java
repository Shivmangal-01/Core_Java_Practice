package ArrayTask;

public class MoveAllZerosAtEndUsingAnotherArray {
    public static void main(String[] args) {
        int []arr={12,0,2,0,0,23,45};
        int[]arr2=new int[arr.length];
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr2[index]=arr[i];
                index++;
            }
        }
        for(int x:arr2){
            System.out.print(x+" ");
        }

    }
}
