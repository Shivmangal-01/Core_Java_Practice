package ArrayTask;

public class EvenElementAtEvenIndex {
    public static void main(String[] args) {
        int []arr={1,2,8,69,50,49,38};
        for(int i=0;i<arr.length-1;i++){
            if(i%2==0){
                if(arr[i]%2!=0){
                    int temp=arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=temp;
                }
            }
        }
        for(int x:arr){
            System.out.print(x+" ");
        }

    }
}
