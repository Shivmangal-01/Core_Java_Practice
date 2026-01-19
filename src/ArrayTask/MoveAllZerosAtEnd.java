package ArrayTask;

public class MoveAllZerosAtEnd {
    public static void main(String[] args) {
        int []arr={12,0,2,0,0,23,45};
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){      //moving non-zero elements at front
                arr[index]=arr[i];
                index++;
            }
        }

        while(index<arr.length){
            arr[index]=0;//filling 0 at remaining posisions
            index++;
        }
        //printing array elements
        for(int x:arr){
            System.out.print(x+" ");
        }
    }
}
