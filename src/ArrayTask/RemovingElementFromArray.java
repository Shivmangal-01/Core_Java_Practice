package ArrayTask;

public class RemovingElementFromArray {
    public static void main(String[] args) {
        int []arr={29,0,3,89,90};
//        int[]arr2= new int[arr.length-1];
        int element=0;
        for(int i=0;i<arr.length;i++){
            if(element==arr[i]){
                for(int j=i;j<arr.length-1;j++){
                    arr[j]=arr[j+1];
                }

            }
        }
        for(int j=0;j<arr.length-1;j++){
            System.out.print(arr[j]+" ");
        }
    }
}
